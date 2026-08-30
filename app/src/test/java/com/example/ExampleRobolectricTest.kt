package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.DefaultCardsRepository
import com.example.model.GameMode
import com.example.viewmodel.GameViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Unspoken", appName)
  }

  @Test
  fun `verify cards repository has at least 80 cards and 15 banned words each`() {
    val cards = DefaultCardsRepository.defaultCards
    assertTrue("Should have at least 80 cards", cards.size >= 80)
    for (card in cards) {
      assertEquals("Each card must have 15 banned words: ${card.word}", 15, card.bannedWords.size)
      assertTrue("Word must not be blank", card.word.isNotBlank())
      assertTrue("Category must not be blank", card.category.isNotBlank())
    }
  }

  @Test
  fun `verify initial player count is 0 and users can add custom names and play`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val viewModel = GameViewModel(context as android.app.Application)
    
    // Initial player count is 0
    assertEquals(0, viewModel.gameState.value.soloPlayers.size)

    // User adds custom players
    viewModel.addSoloPlayer("Aarav")
    viewModel.addSoloPlayer("Priya")
    viewModel.addSoloPlayer("Rohan")
    assertEquals(3, viewModel.gameState.value.soloPlayers.size)

    viewModel.setGameMode(GameMode.SOLO_PASS_AND_PLAY)
    viewModel.setBannedWordsCount(15)
    viewModel.setRoundTimerSeconds(120)
    viewModel.startMatch()

    val state = viewModel.gameState.value
    assertEquals(3, state.playersRoster.size)
    assertEquals("Aarav", state.playersRoster[0].name)
    assertEquals(15, state.bannedWordsCount)
    assertEquals(120, state.roundTimerSeconds)
    assertTrue("Match deck must not be empty", state.matchDeck.isNotEmpty())
    assertEquals(1, state.currentRoundNumber)
    assertEquals(0, state.currentTurnIndex)
  }
}
