package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.TabooCard
import org.json.JSONArray
import org.json.JSONObject

class CustomCardStorage(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("unspoken_custom_cards", Context.MODE_PRIVATE)

    fun loadCustomCards(): List<TabooCard> {
        val jsonString = prefs.getString("cards_json", null) ?: return emptyList()
        val cards = mutableListOf<TabooCard>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val id = obj.getInt("id")
                val word = obj.getString("word")
                val category = obj.optString("category", "Custom")
                val bannedArray = obj.getJSONArray("bannedWords")
                val bannedList = mutableListOf<String>()
                for (j in 0 until bannedArray.length()) {
                    bannedList.add(bannedArray.getString(j))
                }
                cards.add(TabooCard(id, word, category, bannedList))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return cards
    }

    fun saveCustomCards(cards: List<TabooCard>) {
        try {
            val jsonArray = JSONArray()
            for (card in cards) {
                val obj = JSONObject()
                obj.put("id", card.id)
                obj.put("word", card.word)
                obj.put("category", card.category)
                val bannedArray = JSONArray()
                for (banned in card.bannedWords) {
                    bannedArray.put(banned)
                }
                obj.put("bannedWords", bannedArray)
                jsonArray.put(obj)
            }
            prefs.edit().putString("cards_json", jsonArray.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun addCustomCard(card: TabooCard): List<TabooCard> {
        val current = loadCustomCards().toMutableList()
        current.removeAll { it.id == card.id || it.word.equals(card.word, ignoreCase = true) }
        current.add(card)
        saveCustomCards(current)
        return current
    }

    fun deleteCustomCard(cardId: Int): List<TabooCard> {
        val current = loadCustomCards().toMutableList()
        current.removeAll { it.id == cardId }
        saveCustomCards(current)
        return current
    }

    fun clearCustomCards() {
        prefs.edit().remove("cards_json").apply()
    }
}
