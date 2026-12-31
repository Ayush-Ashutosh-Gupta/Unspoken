package com.example.data.ai

import com.example.model.TabooCard
import java.util.regex.Pattern

/**
 * Strict JSON validation for AI-fetched taboo cards.
 * Every card must pass all checks before being saved.
 */
class CardValidator {

    // Banned profanity patterns (simple, covers common cases)
    private val PROFANITY_PATTERN = Pattern.compile(
        """(fuck|shit|bitch|damn|ass|bastard|cock|pussy|dick|whore|slut|nigger|fag|cunt)""",
        Pattern.CASE_INSENSITIVE or Pattern.UNICODE_CHARACTER_CLASS
    )

    /** Range for how many banned words a card can have */
    private val MIN_BANNED = 3
    private val MAX_BANNED = 8

    /** Target word and banned word length limits */
    private val MAX_WORD_LENGTH = 30
    private val MAX_BANNED_LENGTH = 20

    /** Minimum target word length (at least 2 chars) */
    private val MIN_WORD_LENGTH = 2

    /** Category must be one of the valid ones */
    private val VALID_CATEGORIES = setOf(
        "College & Hostel",
        "Movies & Pop Culture",
        "Tech & Brands",
        "Food",
        "Food & Desi Life",
        "Custom",
        "Test"
    )

    /**
     * Validate a single card. Returns the cleaned card if valid, null if invalid.
     * Also checks dedupe against existing fetched cards list.
     */
    fun validateCard(
        word: String,
        bannedWords: List<String>,
        category: String,
        existingFetched: List<TabooCard>
    ): TabooCard? {
        // 1. Basic length check on word
        val trimmedWord = word.trim()
        if (trimmedWord.length < MIN_WORD_LENGTH || trimmedWord.length > MAX_WORD_LENGTH) {
            return null
        }

        // 2. Category must be valid
        if (!VALID_CATEGORIES.contains(category.trim())) {
            return null
        }

        // 3. Banned count in range
        val trimmedBanned = bannedWords.map { it.trim() }.filter { it.isNotEmpty() }
        if (trimmedBanned.size < MIN_BANNED || trimmedBanned.size > MAX_BANNED) {
            return null
        }

        // 4. Individual banned word length validation
        for (banned in trimmedBanned) {
            if (banned.length < MIN_WORD_LENGTH) {
                return null
            }
            if (banned.length > MAX_BANNED_LENGTH) {
                return null
            }
        }

        // 5. Target word must NOT appear in its own banned list (case-insensitive)
        val lowerWord = trimmedWord.lowercase()
        for (banned in trimmedBanned) {
            if (banned.lowercase().contains(lowerWord)) {
                return null // target word in banned list - invalid
            }
        }

        // 5. No profanity in word or banned words
        if (PROFANITY_PATTERN.matcher(trimmedWord.lowercase()).find()) {
            return null
        }
        for (banned in trimmedBanned) {
            if (PROFANITY_PATTERN.matcher(banned.lowercase()).find()) {
                return null
            }
        }

        // 6. Dedupe against existing fetched cards - target word must not match
        for (existing in existingFetched) {
            if (existing.word.equals(trimmedWord, ignoreCase = true)) {
                return null // duplicate target word
            }
        }

        // 7. No banned word can be the same as target word
        for (banned in trimmedBanned) {
            if (banned.equals(trimmedWord, ignoreCase = true)) {
                return null
            }
        }

        return TabooCard(
            id = 0, // will be assigned later
            word = trimmedWord,
            category = category.trim(),
            bannedWords = trimmedBanned
        )
    }

    /**
     * Validate and clean a TabooCard from existing storage.
     * Used for cards already in the database.
     */
    fun validateAndClean(card: TabooCard, existingFetched: List<TabooCard>): TabooCard? {
        return validateCard(
            card.word,
            card.bannedWords,
            card.category,
            existingFetched
        )
    }

    /** Check if a word contains profanity (standalone check). */
    fun hasProfanity(text: String): Boolean {
        return PROFANITY_PATTERN.matcher(text).find()
    }
}
