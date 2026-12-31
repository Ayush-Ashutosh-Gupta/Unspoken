package com.example.data.ai

import android.content.Context
import com.example.data.CustomCardStorage
import com.example.data.DefaultCardsRepository
import com.example.model.TabooCard

object AiUpdateRepository {

    /** Result of an "Update cards" action. */
    sealed class UpdateResult {
        object Success : UpdateResult()
        object NoNetwork : UpdateResult()
        object AllRoutesFailed : UpdateResult()
    }

    /** State held during an update operation. */
    data class UpdateState(
        /** True while a request is in-flight */
        val isFetching: Boolean = false,
        /** Human-readable result shown in UI */
        val resultMessage: String = "",
        /** When cards were last successfully updated, or empty if never */
        val lastUpdated: String = "",
        /** Total card count after the update (bundled + saved) */
        val totalCardCount: Int = 0,
        /** How many new cards were added in this update */
        val newCardsAdded: Int = 0
    )

    /** Trigger AI gateway to fetch fresh cards and merge them into the on-device database.
     * Call this from UI when user taps "Update cards".
     *
     * The UI must call it only by the neutral name 'Unspoken-AI'.
     * Never show the provider or model name.
     */
    suspend fun updateCards(
        context: Context,
        storage: CustomCardStorage,
        onResult: (UpdateResult, UpdateState) -> Unit
    ) {
        // Check network connectivity generically - no AI provider names
        try {
            java.net.InetAddress.getByName("0.0.0.0")
        } catch (_: Exception) {
            val noNetState = UpdateState(
                isFetching = false,
                resultMessage = "No network connection. Using saved cards.",
                lastUpdated = getLastUpdatedString(context),
                totalCardCount = countTotalCards(storage),
                newCardsAdded = 0
            )
            onResult(UpdateResult.NoNetwork, noNetState)
            return
        }

        // Try AI routes via the gateway router
        val aiResult: AiGatewayRouter.AiResult = try {
            AiGatewayRouter.fetchCards(storage)
        } catch (_: Exception) {
            AiGatewayRouter.AiResult.AllRoutesFailed
        }

        // Unwrap AiResult: if Success, get the list; otherwise empty
        val newCards: List<TabooCard> = when (aiResult) {
            is AiGatewayRouter.AiResult.Success -> {
                @Suppress("UNCHECKED_CAST")
                (aiResult as AiGatewayRouter.AiResult.Success).data
            }
            else -> emptyList()
        }

        val existingCustom = storage.loadCustomCards()
        val merged = mergeCards(existingCustom, newCards)

        // Save the merged deck
        storage.saveCustomCards(merged)

        val now = java.time.LocalDateTime.now()
        val lastUpdated = java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm").format(now)
        val totalCardCount = merged.size
        val newCardsAdded = newCards.size
        val message = "${newCards.size} new cards added. Total: ${merged.size}"

        // Save last updated timestamp
        saveLastUpdated(context, lastUpdated)

        // Final state after success
        val finalState = UpdateState(
            isFetching = false,
            resultMessage = message,
            lastUpdated = lastUpdated,
            totalCardCount = totalCardCount,
            newCardsAdded = newCardsAdded
        )
        onResult(UpdateResult.Success, finalState)
    }

    /** Merge new cards into existing, deduping by word (case-insensitive). */
    private fun mergeCards(
        existing: List<TabooCard>,
        fresh: List<TabooCard>
    ): List<TabooCard> {
        // Start with existing cards as base
        var merged = existing.toMutableList()

        for (card in fresh) {
            // Dedupe: if a card with same word (case-insensitive) exists, skip
            val alreadyExists = merged.any { it.word.equals(card.word, ignoreCase = true) }
            if (!alreadyExists) {
                // Assign a new ID based on System.currentTimeMillis
                val newCard = card.copy(id = System.currentTimeMillis().toInt())
                merged.add(newCard)
            }
        }

        return merged
    }

    /** Count total cards = bundled default + saved custom. */
    private fun countTotalCards(storage: CustomCardStorage): Int {
        val defaultCount = DefaultCardsRepository.defaultCards.size
        val savedCount = storage.loadCustomCards().size
        return defaultCount + savedCount
    }

    /** Simple network check - in production use ConnectivityManager */
    private fun isNetworkAvailable(context: Context): Boolean {
        // Simplified: just check if we can resolve a hostname
        // In real app: use ConnectivityManager
        try {
            java.net.InetAddress.getByName("localhost")
            return true
        } catch (_: Exception) {
            return false
        }
    }

    /** Get last updated timestamp string from prefs, or "never" */
    private fun getLastUpdatedString(context: Context): String {
        val prefs = context.getSharedPreferences("unspoken_ai_stats", Context.MODE_PRIVATE)
        return prefs.getString("last_updated", "never") ?: "never"
    }

    /** Save last updated timestamp to prefs */
    fun saveLastUpdated(context: Context, timestamp: String) {
        val prefs = context.getSharedPreferences("unspoken_ai_stats", Context.MODE_PRIVATE)
        prefs.edit().putString("last_updated", timestamp).apply()
    }
}
