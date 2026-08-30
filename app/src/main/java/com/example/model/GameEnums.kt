package com.example.model

enum class GameMode(val label: String, val description: String) {
    SOLO_PASS_AND_PLAY("Solo Pass & Play", "Each friend takes a turn; individual scores on leaderboard"),
    TEAM_VS_TEAM("Team vs Team", "Red Team vs Blue Team battle head-to-head")
}

enum class GameCategory(val id: String, val title: String, val emoji: String) {
    ALL("all", "All / Mixed", "🔥"),
    COLLEGE("College & Hostel", "College Life", "🎓"),
    MOVIES("Movies & Pop Culture", "Movies & Pop", "🎬"),
    TECH("Tech & Brands", "Tech & Brands", "💻"),
    FOOD("Food & Desi Life", "Food & Desi", "🍛"),
    CUSTOM("Custom", "Custom Campus", "✨")
}

enum class CardResult(val points: Int, val label: String) {
    CORRECT(1, "Got It"),
    TABOO(-1, "Tabooed"),
    SKIPPED(0, "Skipped")
}

data class RoundScoredCard(
    val card: TabooCard,
    val result: CardResult,
    val timestampMillis: Long = System.currentTimeMillis()
)

data class PlayerScore(
    val id: String,
    val name: String,
    val score: Int = 0,
    val correctCount: Int = 0,
    val tabooCount: Int = 0,
    val skipCount: Int = 0,
    val turnsPlayed: Int = 0
)

enum class GameScreen {
    LOBBY,
    PRE_ROUND,
    ACTIVE_PLAY,
    ROUND_SUMMARY,
    LEADERBOARD,
    CUSTOM_CARDS
}
