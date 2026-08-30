package com.example.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CustomCardStorage
import com.example.data.DefaultCardsRepository
import com.example.model.CardResult
import com.example.model.GameCategory
import com.example.model.GameMode
import com.example.model.GameScreen
import com.example.model.PlayerScore
import com.example.model.RoundScoredCard
import com.example.model.TabooCard
import com.example.ui.util.HapticUtil
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MatchSuperlatives(
    val topScorer: String = "",
    val topScorePoints: Int = 0,
    val ruleBreaker: String = "",
    val ruleBreakerCount: Int = 0,
    val speedster: String = "",
    val speedsterCount: Int = 0,
    val skipper: String = "",
    val skipperCount: Int = 0
)

data class GameState(
    // Setup Settings
    val currentScreen: GameScreen = GameScreen.LOBBY,
    val gameMode: GameMode = GameMode.SOLO_PASS_AND_PLAY,
    val soloPlayers: List<String> = emptyList(),
    val team1Name: String = "Team Red",
    val team2Name: String = "Team Blue",
    val selectedCategory: GameCategory = GameCategory.ALL,
    val bannedWordsCount: Int = 5, // 1 to 15
    val roundTimerSeconds: Int = 60, // 30, 45, 60, 90, 120 (up to 2 minutes)
    val totalRoundsCount: Int = 3, // For Solo mode (e.g., 3 rounds per player)
    val targetScore: Int = 15, // For Team mode (first to 15 points or 3 rounds)
    val useTargetScoreInTeam: Boolean = false,

    // Active Match State
    val currentRoundNumber: Int = 1,
    val currentTurnIndex: Int = 0,
    val playersRoster: List<PlayerScore> = emptyList(),
    val matchDeck: List<TabooCard> = emptyList(),
    val currentDeckIndex: Int = 0,

    // Live Round State
    val remainingSeconds: Int = 60,
    val isTimerRunning: Boolean = false,
    val currentRoundScore: Int = 0,
    val roundScoredCards: List<RoundScoredCard> = emptyList(),

    // Custom Cards
    val customCards: List<TabooCard> = emptyList(),

    // Superlatives / Highlights
    val superlatives: MatchSuperlatives = MatchSuperlatives(),
    val winningTeamName: String = "",
    val isTie: Boolean = false
) {
    val currentTurnPlayer: PlayerScore?
        get() = if (playersRoster.isNotEmpty() && currentTurnIndex in playersRoster.indices) {
            playersRoster[currentTurnIndex]
        } else null

    val currentCard: TabooCard?
        get() = if (matchDeck.isNotEmpty() && currentDeckIndex in matchDeck.indices) {
            matchDeck[currentDeckIndex]
        } else null

    val visibleBannedWords: List<String>
        get() = currentCard?.bannedWords?.take(bannedWordsCount) ?: emptyList()
}

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val customStorage = CustomCardStorage(application)
    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private var timerJob: Job? = null
    private var lastActionTimestamp = 0L

    init {
        loadCustomCards()
    }

    private fun loadCustomCards() {
        val loaded = customStorage.loadCustomCards()
        _gameState.update { it.copy(customCards = loaded) }
    }

    // ==========================================
    // LOBBY & SETUP CONFIGURATION
    // ==========================================

    fun setGameMode(mode: GameMode) {
        _gameState.update { it.copy(gameMode = mode) }
    }

    fun addSoloPlayer(name: String) {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return
        _gameState.update { state ->
            val updated = state.soloPlayers.toMutableList()
            if (updated.size < 12) {
                updated.add(trimmed)
            }
            state.copy(soloPlayers = updated)
        }
    }

    fun removeSoloPlayer(index: Int) {
        _gameState.update { state ->
            if (index in state.soloPlayers.indices) {
                val updated = state.soloPlayers.toMutableList()
                updated.removeAt(index)
                state.copy(soloPlayers = updated)
            } else {
                state
            }
        }
    }

    fun updateSoloPlayerName(index: Int, newName: String) {
        _gameState.update { state ->
            if (index in state.soloPlayers.indices) {
                val updated = state.soloPlayers.toMutableList()
                updated[index] = newName
                state.copy(soloPlayers = updated)
            } else {
                state
            }
        }
    }

    fun setTeam1Name(name: String) {
        _gameState.update { it.copy(team1Name = name.ifBlank { "Team Red" }) }
    }

    fun setTeam2Name(name: String) {
        _gameState.update { it.copy(team2Name = name.ifBlank { "Team Blue" }) }
    }

    fun setCategory(category: GameCategory) {
        _gameState.update { it.copy(selectedCategory = category) }
    }

    fun setBannedWordsCount(count: Int) {
        _gameState.update { it.copy(bannedWordsCount = count.coerceIn(1, 15)) }
    }

    fun setRoundTimerSeconds(seconds: Int) {
        _gameState.update { it.copy(roundTimerSeconds = seconds.coerceIn(15, 120)) }
    }

    fun setTotalRounds(rounds: Int) {
        _gameState.update { it.copy(totalRoundsCount = rounds.coerceIn(1, 10)) }
    }

    fun setTargetScore(score: Int) {
        _gameState.update { it.copy(targetScore = score.coerceIn(5, 50)) }
    }

    fun setUseTargetScoreInTeam(useTarget: Boolean) {
        _gameState.update { it.copy(useTargetScoreInTeam = useTarget) }
    }

    // ==========================================
    // MATCH LIFECYCLE
    // ==========================================

    fun startMatch() {
        val state = _gameState.value
        val roster = mutableListOf<PlayerScore>()

        if (state.gameMode == GameMode.SOLO_PASS_AND_PLAY) {
            val validNames = state.soloPlayers.map { it.trim() }.filter { it.isNotEmpty() }
            val finalNames = if (validNames.size < 2) listOf("Player 1", "Player 2") else validNames
            finalNames.forEachIndexed { i, name ->
                roster.add(PlayerScore(id = "p_$i", name = name))
            }
        } else {
            val t1 = state.team1Name.trim().ifEmpty { "Team Red" }
            val t2 = state.team2Name.trim().ifEmpty { "Team Blue" }
            roster.add(PlayerScore(id = "t_1", name = t1))
            roster.add(PlayerScore(id = "t_2", name = t2))
        }

        // Build Match Deck
        val allCards = DefaultCardsRepository.defaultCards + state.customCards
        val filtered = when (state.selectedCategory) {
            GameCategory.ALL -> allCards
            GameCategory.CUSTOM -> if (state.customCards.isNotEmpty()) state.customCards else allCards
            else -> allCards.filter { it.category.equals(state.selectedCategory.title, ignoreCase = true) }
        }
        val initialDeck = (if (filtered.isEmpty()) allCards else filtered).shuffled()

        _gameState.update {
            it.copy(
                currentScreen = GameScreen.PRE_ROUND,
                currentRoundNumber = 1,
                currentTurnIndex = 0,
                playersRoster = roster,
                matchDeck = initialDeck,
                currentDeckIndex = 0,
                remainingSeconds = it.roundTimerSeconds,
                isTimerRunning = false,
                currentRoundScore = 0,
                roundScoredCards = emptyList()
            )
        }
    }

    fun startActiveRound(context: Context) {
        timerJob?.cancel()
        _gameState.update {
            it.copy(
                currentScreen = GameScreen.ACTIVE_PLAY,
                remainingSeconds = it.roundTimerSeconds,
                isTimerRunning = true,
                currentRoundScore = 0,
                roundScoredCards = emptyList()
            )
        }

        timerJob = viewModelScope.launch {
            while (_gameState.value.remainingSeconds > 0) {
                delay(1000L)
                val newSec = _gameState.value.remainingSeconds - 1
                _gameState.update { it.copy(remainingSeconds = newSec) }

                if (newSec in 1..4) {
                    HapticUtil.performTick(context)
                }

                if (newSec == 0) {
                    onRoundTimerExpired(context)
                    break
                }
            }
        }
    }

    private fun onRoundTimerExpired(context: Context) {
        timerJob?.cancel()
        HapticUtil.performTimeUpBuzzer(context)
        finishRound()
    }

    fun endRoundEarly() {
        timerJob?.cancel()
        finishRound()
    }

    private fun finishRound() {
        val state = _gameState.value
        val turnScore = state.currentRoundScore
        val correctCount = state.roundScoredCards.count { it.result == CardResult.CORRECT }
        val tabooCount = state.roundScoredCards.count { it.result == CardResult.TABOO }
        val skipCount = state.roundScoredCards.count { it.result == CardResult.SKIPPED }

        // Update player's aggregate score
        val updatedRoster = state.playersRoster.mapIndexed { index, p ->
            if (index == state.currentTurnIndex) {
                p.copy(
                    score = p.score + turnScore,
                    correctCount = p.correctCount + correctCount,
                    tabooCount = p.tabooCount + tabooCount,
                    skipCount = p.skipCount + skipCount,
                    turnsPlayed = p.turnsPlayed + 1
                )
            } else p
        }

        _gameState.update {
            it.copy(
                currentScreen = GameScreen.ROUND_SUMMARY,
                isTimerRunning = false,
                playersRoster = updatedRoster
            )
        }
    }

    // ==========================================
    // IN-GAME CARD ACTIONS (DEBOUNCED)
    // ==========================================

    private fun checkDebounce(): Boolean {
        val now = System.currentTimeMillis()
        if (now - lastActionTimestamp < 220L) return false
        lastActionTimestamp = now
        return true
    }

    fun onGotIt(context: Context) {
        if (!checkDebounce()) return
        val current = _gameState.value.currentCard ?: return
        HapticUtil.performSuccess(context)

        recordCardResult(current, CardResult.CORRECT, +1)
        advanceNextCard()
    }

    fun onTaboo(context: Context) {
        if (!checkDebounce()) return
        val current = _gameState.value.currentCard ?: return
        HapticUtil.performTaboo(context)

        recordCardResult(current, CardResult.TABOO, -1)
        advanceNextCard()
    }

    fun onSkip(context: Context) {
        if (!checkDebounce()) return
        val current = _gameState.value.currentCard ?: return
        HapticUtil.performSkip(context)

        recordCardResult(current, CardResult.SKIPPED, 0)
        advanceNextCard()
    }

    private fun recordCardResult(card: TabooCard, result: CardResult, pointChange: Int) {
        _gameState.update { state ->
            val updatedList = state.roundScoredCards + RoundScoredCard(card, result)
            state.copy(
                currentRoundScore = state.currentRoundScore + pointChange,
                roundScoredCards = updatedList
            )
        }
    }

    private fun advanceNextCard() {
        val state = _gameState.value
        var nextIdx = state.currentDeckIndex + 1
        var deck = state.matchDeck

        // If deck is exhausted, re-shuffle remaining unseen or reshuffle whole pool
        if (nextIdx >= deck.size) {
            val allCards = DefaultCardsRepository.defaultCards + state.customCards
            val filtered = when (state.selectedCategory) {
                GameCategory.ALL -> allCards
                GameCategory.CUSTOM -> if (state.customCards.isNotEmpty()) state.customCards else allCards
                else -> allCards.filter { it.category.equals(state.selectedCategory.title, ignoreCase = true) }
            }
            deck = (if (filtered.isEmpty()) allCards else filtered).shuffled()
            nextIdx = 0
        }

        _gameState.update {
            it.copy(
                matchDeck = deck,
                currentDeckIndex = nextIdx
            )
        }
    }

    // ==========================================
    // ROUND ADVANCEMENT & MATCH OVER
    // ==========================================

    fun nextTurnOrFinish() {
        val state = _gameState.value
        val numPlayers = state.playersRoster.size
        if (numPlayers == 0) {
            resetToLobby()
            return
        }

        val nextTurnIdx = (state.currentTurnIndex + 1) % numPlayers
        val roundCompleted = nextTurnIdx == 0
        val nextRoundNum = if (roundCompleted) state.currentRoundNumber + 1 else state.currentRoundNumber

        // Check Match Over conditions
        var isMatchOver = false
        if (state.gameMode == GameMode.TEAM_VS_TEAM && state.useTargetScoreInTeam) {
            val teamWithTarget = state.playersRoster.any { it.score >= state.targetScore }
            if (roundCompleted && teamWithTarget) {
                isMatchOver = true
            }
        }

        if (roundCompleted && state.currentRoundNumber >= state.totalRoundsCount) {
            isMatchOver = true
        }

        if (isMatchOver) {
            computeMatchSuperlatives()
            _gameState.update { it.copy(currentScreen = GameScreen.LEADERBOARD) }
        } else {
            _gameState.update {
                it.copy(
                    currentScreen = GameScreen.PRE_ROUND,
                    currentTurnIndex = nextTurnIdx,
                    currentRoundNumber = nextRoundNum,
                    remainingSeconds = it.roundTimerSeconds,
                    currentRoundScore = 0,
                    roundScoredCards = emptyList()
                )
            }
        }
    }

    private fun computeMatchSuperlatives() {
        val state = _gameState.value
        val roster = state.playersRoster
        if (roster.isEmpty()) return

        val sortedByScore = roster.sortedByDescending { it.score }
        val top = sortedByScore.firstOrNull()
        val ruleBreaker = roster.maxByOrNull { it.tabooCount }
        val speedster = roster.maxByOrNull { it.correctCount }
        val skipper = roster.maxByOrNull { it.skipCount }

        var winningTeam = ""
        var tie = false
        if (state.gameMode == GameMode.TEAM_VS_TEAM && roster.size >= 2) {
            val score1 = roster[0].score
            val score2 = roster[1].score
            if (score1 > score2) {
                winningTeam = roster[0].name
            } else if (score2 > score1) {
                winningTeam = roster[1].name
            } else {
                tie = true
                winningTeam = "It's a Tie!"
            }
        } else if (top != null) {
            val topScore = top.score
            val topCount = roster.count { it.score == topScore }
            if (topCount > 1) {
                tie = true
                winningTeam = "Tied Match!"
            } else {
                winningTeam = top.name
            }
        }

        val superlatives = MatchSuperlatives(
            topScorer = top?.name ?: "",
            topScorePoints = top?.score ?: 0,
            ruleBreaker = if ((ruleBreaker?.tabooCount ?: 0) > 0) ruleBreaker?.name ?: "" else "",
            ruleBreakerCount = ruleBreaker?.tabooCount ?: 0,
            speedster = if ((speedster?.correctCount ?: 0) > 0) speedster?.name ?: "" else "",
            speedsterCount = speedster?.correctCount ?: 0,
            skipper = if ((skipper?.skipCount ?: 0) > 0) skipper?.name ?: "" else "",
            skipperCount = skipper?.skipCount ?: 0
        )

        _gameState.update {
            it.copy(
                superlatives = superlatives,
                winningTeamName = winningTeam,
                isTie = tie
            )
        }
    }

    fun playAgainSameRoster() {
        val state = _gameState.value
        val resetRoster = state.playersRoster.map {
            it.copy(score = 0, correctCount = 0, tabooCount = 0, skipCount = 0, turnsPlayed = 0)
        }

        val allCards = DefaultCardsRepository.defaultCards + state.customCards
        val filtered = when (state.selectedCategory) {
            GameCategory.ALL -> allCards
            GameCategory.CUSTOM -> if (state.customCards.isNotEmpty()) state.customCards else allCards
            else -> allCards.filter { it.category.equals(state.selectedCategory.title, ignoreCase = true) }
        }
        val newDeck = (if (filtered.isEmpty()) allCards else filtered).shuffled()

        _gameState.update {
            it.copy(
                currentScreen = GameScreen.PRE_ROUND,
                currentRoundNumber = 1,
                currentTurnIndex = 0,
                playersRoster = resetRoster,
                matchDeck = newDeck,
                currentDeckIndex = 0,
                remainingSeconds = it.roundTimerSeconds,
                isTimerRunning = false,
                currentRoundScore = 0,
                roundScoredCards = emptyList()
            )
        }
    }

    fun resetToLobby() {
        timerJob?.cancel()
        _gameState.update {
            it.copy(
                currentScreen = GameScreen.LOBBY,
                isTimerRunning = false
            )
        }
    }

    fun navigateToCustomCards() {
        _gameState.update { it.copy(currentScreen = GameScreen.CUSTOM_CARDS) }
    }

    // ==========================================
    // CUSTOM CARD MANAGEMENT
    // ==========================================

    fun addCustomCard(word: String, category: String, banned: List<String>) {
        val validBanned = banned.map { it.trim() }.filter { it.isNotEmpty() }
        if (word.isBlank() || validBanned.isEmpty()) return
        val newId = (System.currentTimeMillis() % 100000).toInt() + 5000
        val card = TabooCard(
            id = newId,
            word = word.trim(),
            category = category.trim().ifEmpty { "Custom" },
            bannedWords = validBanned.take(15)
        )
        val updated = customStorage.addCustomCard(card)
        _gameState.update { it.copy(customCards = updated) }
    }

    fun deleteCustomCard(id: Int) {
        val updated = customStorage.deleteCustomCard(id)
        _gameState.update { it.copy(customCards = updated) }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
