package com.example

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.CustomCardStorage
import com.example.model.TabooCard
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue

@RunWith(AndroidJUnit4::class)
class CustomCardStorageTest {

    private lateinit var storage: CustomCardStorage

    @Before
    fun setUp() {
        val appContext: Context = ApplicationProvider.getApplicationContext()
        storage = CustomCardStorage(appContext)
    }

    @Test
    fun testLoadEmptyReturnsEmptyWhenNoJson() {
        val loaded = storage.loadCustomCards()
        assertTrue(loaded.isEmpty())
    }

    @Test
    fun testSaveAndLoadRoundtrip() {
        val card1 = TabooCard(1, "apple", "Food", listOf<String>("fruit", "red", "sweet", "juicy", "pie"))
        val card2 = TabooCard(2, "car", "Tech", listOf<String>("vehicle", "fast", "auto", "drive", "motor"))

        storage.saveCustomCards(listOf(card1, card2))

        val loaded = storage.loadCustomCards()

        assertEquals(2, loaded.size)
        assertEquals("apple", loaded[0].word)
        assertEquals("Food", loaded[0].category)
        assertEquals("car", loaded[1].word)
        assertEquals("Tech", loaded[1].category)
    }

    @Test
    fun testAddCustomCardDedupe() {
        val card1 = TabooCard(1, "apple", "Food", listOf<String>("fruit", "red", "sweet", "juicy", "pie"))
        val card2 = TabooCard(2, "apple", "Food", listOf<String>("fruit", "red", "sweet", "juicy", "pie"))

        storage.saveCustomCards(listOf(card1))
        val afterAdd = storage.addCustomCard(card2)

        assertEquals(1, afterAdd.size)
        assertEquals("apple", afterAdd[0].word)
    }

    @Test
    fun testDeleteCustomCardRemoves() {
        val card1 = TabooCard(1, "apple", "Food", listOf<String>("fruit", "red", "sweet", "juicy", "pie"))
        val card2 = TabooCard(2, "car", "Tech", listOf<String>("vehicle", "fast", "auto", "drive", "motor"))

        storage.saveCustomCards(listOf(card1, card2))
        val afterDelete = storage.deleteCustomCard(1)

        assertEquals(1, afterDelete.size)
        assertEquals("car", afterDelete[0].word)
    }

    @Test
    fun testClearCustomCardsRemovesAll() {
        val card1 = TabooCard(1, "apple", "Food", listOf<String>("fruit", "red", "sweet", "juicy", "pie"))
        val card2 = TabooCard(2, "car", "Tech", listOf<String>("vehicle", "fast", "auto", "drive", "motor"))

        storage.saveCustomCards(listOf(card1, card2))
        storage.clearCustomCards()

        val afterClear = storage.loadCustomCards()
        assertEquals(0, afterClear.size)
    }
}
