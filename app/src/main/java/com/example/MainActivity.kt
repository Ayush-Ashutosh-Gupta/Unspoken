package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.GameScreen
import com.example.ui.screens.ActiveGameScreen
import com.example.ui.screens.CustomDeckScreen
import com.example.ui.screens.LeaderboardScreen
import com.example.ui.screens.LobbyScreen
import com.example.ui.screens.PreRoundScreen
import com.example.ui.screens.RoundSummaryScreen
import com.example.ui.theme.NeonBackground
import com.example.ui.theme.UnspokenTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnspokenTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(NeonBackground),
                    color = NeonBackground
                ) {
                    UnspokenApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun UnspokenApp(viewModel: GameViewModel) {
    val gameState by viewModel.gameState.collectAsStateWithLifecycle()

    AnimatedContent(
        targetState = gameState.currentScreen,
        transitionSpec = {
            if (targetState.ordinal > initialState.ordinal) {
                (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> -width } + fadeOut()
                )
            } else {
                (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(
                    slideOutHorizontally { width -> width } + fadeOut()
                )
            }
        },
        label = "screenNavigationTransition"
    ) { screen ->
        when (screen) {
            GameScreen.LOBBY -> LobbyScreen(
                gameState = gameState,
                viewModel = viewModel
            )
            GameScreen.PRE_ROUND -> PreRoundScreen(
                gameState = gameState,
                viewModel = viewModel
            )
            GameScreen.ACTIVE_PLAY -> ActiveGameScreen(
                gameState = gameState,
                viewModel = viewModel
            )
            GameScreen.ROUND_SUMMARY -> RoundSummaryScreen(
                gameState = gameState,
                viewModel = viewModel
            )
            GameScreen.LEADERBOARD -> LeaderboardScreen(
                gameState = gameState,
                viewModel = viewModel
            )
            GameScreen.CUSTOM_CARDS -> CustomDeckScreen(
                gameState = gameState,
                viewModel = viewModel
            )
        }
    }
}
