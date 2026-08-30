package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SentimentVeryDissatisfied
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GameMode
import com.example.ui.components.GlassCanvas
import com.example.ui.components.GlassCard
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.GlassBorderSubtle
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.GlassSurfaceVariant
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonRed
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.GameState
import com.example.viewmodel.GameViewModel

@Composable
fun LeaderboardScreen(
    gameState: GameState,
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    val sortedRoster = gameState.playersRoster.sortedByDescending { it.score }
    val winner = sortedRoster.firstOrNull()
    val isTeamMode = gameState.gameMode == GameMode.TEAM_VS_TEAM
    val superlatives = gameState.superlatives

    GlassCanvas(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // WINNER CELEBRATION HEADER
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                NeonAmber.copy(alpha = 0.35f),
                                GlassSurfaceVariant
                            )
                        )
                    )
                    .border(2.dp, NeonAmber, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = NeonAmber,
                    modifier = Modifier.size(44.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "MATCH FINISHED!",
                style = MaterialTheme.typography.labelLarge,
                color = NeonAmber,
                letterSpacing = 2.sp,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (gameState.isTie) "IT'S A TIE!" else "${gameState.winningTeamName.ifEmpty { winner?.name ?: "Winner" }} WINS!",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Black,
                color = if (isTeamMode) NeonMagenta else NeonCyan,
                textAlign = TextAlign.Center,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // RANKED LEADERBOARD
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                containerColor = GlassSurfaceElevated,
                accentColor = NeonAmber
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "FINAL SCOREBOARD",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    sortedRoster.forEachIndexed { rankIndex, player ->
                        val rank = rankIndex + 1
                        val (rankBadgeColor, rankEmoji) = when (rank) {
                            1 -> Pair(NeonAmber, "🥇")
                            2 -> Pair(Color(0xFFB0BEC5), "🥈")
                            3 -> Pair(Color(0xFFCD7F32), "🥉")
                            else -> Pair(GlassBorderLight, "#$rank")
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (rank == 1) NeonAmber.copy(alpha = 0.12f) else GlassSurfaceVariant
                                )
                                .border(
                                    1.dp,
                                    if (rank == 1) NeonAmber.copy(alpha = 0.6f) else GlassBorderSubtle,
                                    RoundedCornerShape(14.dp)
                                )
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = rankEmoji,
                                    fontSize = if (rank <= 3) 20.sp else 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = rankBadgeColor,
                                    modifier = Modifier.width(32.dp)
                                )

                                Column {
                                    Text(
                                        text = player.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = "Guessed: ${player.correctCount} | Taboos: ${player.tabooCount}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextMuted,
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            Text(
                                text = "${player.score} pts",
                                style = MaterialTheme.typography.titleLarge,
                                color = if (rank == 1) NeonAmber else TextPrimary,
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // MATCH HIGHLIGHT SUPERLATIVES
            Text(
                text = "MATCH HIGHLIGHTS",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary,
                letterSpacing = 1.sp,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // MVP / Top Scorer
                SuperlativeCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Star,
                    iconTint = NeonAmber,
                    title = "Match MVP",
                    playerName = superlatives.topScorer.ifEmpty { winner?.name ?: "-" },
                    detail = "${superlatives.topScorePoints} points"
                )

                // The Rulebreaker (Most Taboos)
                SuperlativeCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.SentimentVeryDissatisfied,
                    iconTint = NeonRed,
                    title = "The Rulebreaker",
                    playerName = superlatives.ruleBreaker.ifEmpty { "None! (Clean)" },
                    detail = if (superlatives.ruleBreakerCount > 0) "${superlatives.ruleBreakerCount} Taboos" else "0 Taboos"
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Speedster
                SuperlativeCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.FlashOn,
                    iconTint = NeonGreen,
                    title = "Speedster",
                    playerName = superlatives.speedster.ifEmpty { "-" },
                    detail = "${superlatives.speedsterCount} Guesses"
                )

                // Skipper
                SuperlativeCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Replay,
                    iconTint = NeonCyan,
                    title = "The Pacifist",
                    playerName = superlatives.skipper.ifEmpty { "0 Skips" },
                    detail = if (superlatives.skipperCount > 0) "${superlatives.skipperCount} Skips" else "Fearless"
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // PLAY AGAIN WITH SAME ROSTER BUTTON
            Button(
                onClick = { viewModel.playAgainSameRoster() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(62.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .border(1.5.dp, Color.White.copy(alpha = 0.8f), RoundedCornerShape(18.dp))
                    .testTag("play_again_button"),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeonGreen)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Replay,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "PLAY AGAIN (SAME ROSTER)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = Color.Black,
                        fontSize = 15.sp,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // NEW GAME / SETTINGS
            OutlinedButton(
                onClick = { viewModel.resetToLobby() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .testTag("new_game_settings_button"),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, GlassBorderLight),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = TextSecondary,
                    containerColor = GlassSurfaceVariant
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "NEW GAME / LOBBY SETTINGS",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SuperlativeCard(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    playerName: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        containerColor = GlassSurfaceElevated
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(iconTint.copy(alpha = 0.2f))
                    .border(1.dp, iconTint.copy(alpha = 0.5f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontSize = 11.sp
            )

            Text(
                text = playerName,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall,
                color = iconTint,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp
            )
        }
    }
}
