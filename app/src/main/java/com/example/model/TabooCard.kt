package com.example.model

data class TabooCard(
    val id: Int,
    val word: String,
    val category: String, // "College & Hostel", "Movies & Pop Culture", "Tech & Brands", "Food & Desi Life", "Custom"
    val bannedWords: List<String> // Exactly 5 ranked forbidden words (ordered from most obvious to hardest)
)
