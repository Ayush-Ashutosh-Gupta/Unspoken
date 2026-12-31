package com.example

import com.example.data.ai.CardValidator
import com.example.model.TabooCard
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CardValidatorTest {

    private val validator = CardValidator()

    @Test
    fun `validate valid card passes all checks`() {
        // A valid card: word not in banned list, 5 banned words, lengths ok, no profanity
        val card = TabooCard(1, "apple", "Food", listOf("fruit", "red", "sweet", "juicy", "pie"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result != null)
    }

    @Test
    fun `target word in banned list fails validation`() {
        // Target word "apple" appears in banned words -> fail
        val card = TabooCard(1, "apple", "Food", listOf("apple", "fruit", "red", "sweet", "juicy"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `banned count less than 3 fails`() {
        // Only 2 banned words -> fail (minimum is 3)
        val card = TabooCard(1, "test", "Test", listOf("banned1", "banned2"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `banned count more than 8 fails`() {
        // 9 banned words -> fail (maximum is 8)
        val card = TabooCard(1, "test", "Test", listOf("banned1", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8", "banned9"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `word too short fails`() {
        // Word length 1 -> fail (minimum is 2)
        val card = TabooCard(1, "a", "Test", listOf<String>("banned1", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `word too long fails`() {
        // Word length 31 -> fail (maximum is 30)
        val longWord31 = "abcdefghijklmnopqrstuvwxyz" + "a"
        // 26 chars from abcdefghijklmnopqrstuvwxyz + 1 = 27, need 31 so add more
        val longWordExtended = longWord31 + "abcde"
        val card = TabooCard(1, longWordExtended, "Test", listOf<String>("banned1", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `banned word too short fails`() {
        // Banned word length 1 -> fail (minimum is 2)
        val card = TabooCard(1, "test", "Test", listOf("a", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `banned word too long fails`() {
        // Banned word length 21 -> fail (maximum is 20)
        val longBanned = "abcdefghijklmnopqrstuvwxy"
        val card = TabooCard(1, "test", "Test", listOf("banned1", longBanned, "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `profanity in word fails`() {
        // Word with profanity -> fail
        // Using 'shit' which is definitely in the profanity pattern
        val card = TabooCard(1, "shit", "Test", listOf<String>("banned1", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `profanity in banned word fails`() {
        // Banned word with profanity -> fail
        // Using 'shit' which is definitely in the profanity pattern
        val card = TabooCard(1, "test", "Test", listOf("banned1", "shit", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `empty word fails`() {
        val card = TabooCard(1, "", "Test", listOf<String>("banned1", "banned2", "banned3", "banned4", "banned5", "banned6", "banned7", "banned8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `empty banned list fails`() {
        val card = TabooCard(1, "test", "Test", emptyList<String>())
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result == null)
    }

    @Test
    fun `valid card with exactly 3 banned passes`() {
        val card = TabooCard(1, "test", "Test", listOf("b1", "b2", "b3"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result != null)
    }

    @Test
    fun `valid card with exactly 8 banned passes`() {
        val card = TabooCard(1, "test", "Test", listOf("b1", "b2", "b3", "b4", "b5", "b6", "b7", "b8"))
        val result = validator.validateCard(
            card.word, card.bannedWords, card.category, emptyList<TabooCard>())
        assertTrue(result != null)
    }
}
