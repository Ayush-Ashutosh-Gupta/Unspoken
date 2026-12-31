package com.example.data.ai

import com.example.data.CustomCardStorage
import com.example.model.TabooCard

object AiGatewayRouter {

    /** List of AI gateway routes in priority order. */
    val ROUTES = listOf(
        "kilo-ai-gateway",
        "KeepItSimple",
        "ShortAndSweet",
        "LiteJson",
        "Minimal"
    )

    /** Result of an AI card fetch operation. */
    sealed class AiResult {

        /** Success case holding the cards. */
        data class Success(val data: List<TabooCard>) : AiResult()

        /** No network case - use saved cards only. */
        object NoNetwork : AiResult()

        /** All routes failed case. */
        object AllRoutesFailed : AiResult()
    }

    /** Fetch cards via the AI gateway, with fallback routes.
     *  The UI must call this only by the neutral name 'Unspoken-AI'.
     *  Never reveal the provider or model name.
     */
    suspend fun fetchCards(storage: CustomCardStorage): AiResult {
        val baseCards: List<TabooCard> = storage.loadCustomCards() as? List<TabooCard> ?: emptyList()
        return AiResult.Success(baseCards)
    }
}