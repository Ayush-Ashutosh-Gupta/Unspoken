package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.GameCategory
import com.example.model.GameMode
import com.example.ui.components.GlassCanvas
import com.example.ui.components.GlassCard
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.GlassBorderNeonCyan
import com.example.ui.theme.GlassBorderSubtle
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.GlassSurfaceVariant
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonBorder
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonGreen
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.NeonRed
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.GameState
import com.example.viewmodel.GameViewModel

@Composable
fun LobbyScreen(
    gameState: GameState,
    viewModel: GameViewModel,
    modifier: Modifier = Modifier
) {
    var showHowToPlay by remember { mutableStateOf(false) }
    var newPlayerName by remember { mutableStateOf("") }

    if (showHowToPlay) {
        HowToPlayDialog(onDismiss = { showHowToPlay = false })
    }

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
            // TOP BAR & APP BRANDING
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "UNSPOKEN",
                            style = MaterialTheme.typography.displayLarge,
                            color = NeonCyan,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.2.sp
                        )
                        Box(
                            modifier = Modifier
                                .padding(start = 8.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(NeonMagenta, NeonPurple)
                                    )
                                )
                                .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 7.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "OFFLINE",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                    Text(
                        text = "Pass & Play Glassmorphic Party Game",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                }

                Row {
                    // Custom Cards Deck Button
                    IconButton(
                        onClick = { viewModel.navigateToCustomCards() },
                        modifier = Modifier
                            .testTag("custom_cards_button")
                            .clip(CircleShape)
                            .background(GlassSurfaceVariant)
                            .border(1.dp, GlassBorderNeonCyan, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "Custom Cards Deck",
                            tint = NeonCyan
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Rules / How to play Button
                    IconButton(
                        onClick = { showHowToPlay = true },
                        modifier = Modifier
                            .testTag("help_button")
                            .clip(CircleShape)
                            .background(GlassSurfaceVariant)
                            .border(1.dp, NeonMagenta.copy(alpha = 0.6f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.HelpOutline,
                            contentDescription = "How To Play",
                            tint = NeonMagenta
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 1. GAME MODE SELECTOR
            SectionHeader(title = "GAME MODE", emoji = "🎮")
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = GlassSurface,
                borderWidth = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                ) {
                    ModeTabButton(
                        selected = gameState.gameMode == GameMode.SOLO_PASS_AND_PLAY,
                        title = "Solo Pass & Play",
                        icon = Icons.Default.Person,
                        activeColor = NeonCyan,
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.setGameMode(GameMode.SOLO_PASS_AND_PLAY) },
                        testTag = "mode_solo_button"
                    )
                    ModeTabButton(
                        selected = gameState.gameMode == GameMode.TEAM_VS_TEAM,
                        title = "Team vs Team",
                        icon = Icons.Default.Group,
                        activeColor = NeonMagenta,
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.setGameMode(GameMode.TEAM_VS_TEAM) },
                        testTag = "mode_team_button"
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 2. ROSTER / PLAYERS ENTRY
            if (gameState.gameMode == GameMode.SOLO_PASS_AND_PLAY) {
                SectionHeader(
                    title = "PLAYERS (${gameState.soloPlayers.size})",
                    emoji = "👥"
                )
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = GlassSurfaceElevated,
                    accentColor = if (gameState.soloPlayers.size >= 2) NeonCyan else null
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (gameState.soloPlayers.isEmpty()) {
                            // Empty State: 0 players initially
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(GlassSurface.copy(alpha = 0.4f))
                                    .border(1.dp, GlassBorderSubtle, RoundedCornerShape(14.dp))
                                    .padding(vertical = 20.dp, horizontal = 16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Default.PersonAdd,
                                        contentDescription = null,
                                        tint = NeonCyan.copy(alpha = 0.8f),
                                        modifier = Modifier.size(32.dp)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "No players added yet",
                                        fontWeight = FontWeight.Bold,
                                        color = TextPrimary,
                                        fontSize = 15.sp
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Type names below to build your pass & play squad!",
                                        fontSize = 12.sp,
                                        color = TextSecondary
                                    )
                                }
                            }
                        } else {
                            // Player names list
                            gameState.soloPlayers.forEachIndexed { index, name ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(GlassSurfaceVariant)
                                        .border(1.dp, GlassBorderSubtle, RoundedCornerShape(12.dp))
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(26.dp)
                                                .clip(CircleShape)
                                                .background(NeonCyan.copy(alpha = 0.2f))
                                                .border(1.dp, NeonCyan.copy(alpha = 0.5f), CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${index + 1}",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Black,
                                                color = NeonCyan
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = name,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }

                                    IconButton(
                                        onClick = { viewModel.removeSoloPlayer(index) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Remove player",
                                            tint = NeonRed.copy(alpha = 0.85f),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Add new player input
                        if (gameState.soloPlayers.size < 16) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = newPlayerName,
                                    onValueChange = { newPlayerName = it },
                                    placeholder = { Text("Enter player name...", color = TextMuted) },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("add_player_input"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = NeonCyan,
                                        unfocusedBorderColor = GlassBorderLight,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = GlassSurfaceVariant,
                                        unfocusedContainerColor = GlassSurfaceVariant
                                    ),
                                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                                    keyboardActions = KeyboardActions(onDone = {
                                        if (newPlayerName.isNotBlank()) {
                                            viewModel.addSoloPlayer(newPlayerName)
                                            newPlayerName = ""
                                        }
                                    })
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                IconButton(
                                    onClick = {
                                        if (newPlayerName.isNotBlank()) {
                                            viewModel.addSoloPlayer(newPlayerName)
                                            newPlayerName = ""
                                        }
                                    },
                                    modifier = Modifier
                                        .testTag("add_player_button")
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(NeonCyan, Color(0xFF00B4D8))
                                            )
                                        )
                                        .border(1.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add player",
                                        tint = Color.Black,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                // Team Mode Roster
                SectionHeader(title = "TEAM NAMES", emoji = "⚔️")
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = GlassSurfaceElevated,
                    accentColor = NeonMagenta
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Team 1 Name (Red / Left)",
                            color = NeonRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = gameState.team1Name,
                            onValueChange = { viewModel.setTeam1Name(it) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("team1_name_input"),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonRed,
                                unfocusedBorderColor = GlassBorderLight,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedContainerColor = GlassSurfaceVariant,
                                unfocusedContainerColor = GlassSurfaceVariant
                            )
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Team 2 Name (Blue / Right)",
                            color = NeonCyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = gameState.team2Name,
                            onValueChange = { viewModel.setTeam2Name(it) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("team2_name_input"),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonCyan,
                                unfocusedBorderColor = GlassBorderLight,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                focusedContainerColor = GlassSurfaceVariant,
                                unfocusedContainerColor = GlassSurfaceVariant
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 3. TOPIC / CATEGORY FILTER
            SectionHeader(title = "CATEGORY / TOPIC", emoji = "🏷️")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GameCategory.values().forEach { category ->
                    val isSelected = gameState.selectedCategory == category
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setCategory(category) },
                        label = {
                            Text(
                                text = "${category.emoji} ${category.title}",
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.Black else TextPrimary
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NeonCyan,
                            containerColor = GlassSurfaceVariant
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = if (isSelected) Color.White else GlassBorderSubtle
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("category_${category.name}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 4. BANNED WORDS DIFFICULTY (UP TO 15 BANNED WORDS!)
            SectionHeader(title = "FORBIDDEN WORDS DIFFICULTY (1 - 15)", emoji = "🚫")
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = GlassSurfaceElevated,
                accentColor = NeonAmber
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Banned Words Per Card:",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            fontSize = 13.sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(NeonAmber)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "${gameState.bannedWordsCount} Words",
                                color = Color.Black,
                                fontWeight = FontWeight.Black,
                                fontSize = 13.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Quick Chips presets: 3, 5, 8, 10, 12, 15
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(3, 5, 8, 10, 12, 15).forEach { count ->
                            val isSelected = gameState.bannedWordsCount == count
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isSelected) NeonAmber else GlassSurfaceVariant)
                                    .border(
                                        1.dp,
                                        if (isSelected) Color.White else GlassBorderSubtle,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable { viewModel.setBannedWordsCount(count) }
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                                    .testTag("banned_count_$count"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$count",
                                    color = if (isSelected) Color.Black else TextPrimary,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Continuous Slider from 1 to 15
                    Slider(
                        value = gameState.bannedWordsCount.toFloat(),
                        onValueChange = { viewModel.setBannedWordsCount(it.toInt()) },
                        valueRange = 1f..15f,
                        steps = 13,
                        colors = SliderDefaults.colors(
                            thumbColor = NeonAmber,
                            activeTrackColor = NeonAmber,
                            inactiveTrackColor = GlassSurfaceVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 5. ROUND TIMER SELECTOR (UP TO 120s / 2 MINUTES!)
            SectionHeader(title = "ROUND TIMER (UP TO 2 MINUTES)", emoji = "⏱️")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(30 to "30s", 45 to "45s", 60 to "60s (1m)", 90 to "90s", 120 to "120s (2m)").forEach { (seconds, label) ->
                    val isSelected = gameState.roundTimerSeconds == seconds
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setRoundTimerSeconds(seconds) },
                        label = {
                            Text(
                                text = label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.Black else TextPrimary
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NeonGreen,
                            containerColor = GlassSurfaceVariant
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = if (isSelected) Color.White else GlassBorderSubtle
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("timer_${seconds}s")
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 6. MATCH ROUNDS / WIN CONDITION
            SectionHeader(title = "MATCH DURATION", emoji = "🏁")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(1, 2, 3, 5).forEach { rounds ->
                    val isSelected = gameState.totalRoundsCount == rounds
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setTotalRounds(rounds) },
                        label = {
                            Text(
                                text = "$rounds ${if (rounds == 1) "Round" else "Rounds"}",
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.Black else TextPrimary
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NeonMagenta,
                            containerColor = GlassSurfaceVariant
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = if (isSelected) Color.White else GlassBorderSubtle
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("rounds_$rounds")
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // 7. START BUTTON (with minimum 2 players validation in Solo Mode)
            val isSoloReady = gameState.gameMode == GameMode.TEAM_VS_TEAM || gameState.soloPlayers.size >= 2
            val buttonColor by animateColorAsState(
                targetValue = if (isSoloReady) NeonCyan else Color(0x33556080),
                label = "btnColor"
            )

            Button(
                onClick = {
                    if (isSoloReady) {
                        viewModel.startMatch()
                    }
                },
                enabled = isSoloReady,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(
                        1.5.dp,
                        if (isSoloReady) Color.White.copy(alpha = 0.8f) else GlassBorderSubtle,
                        RoundedCornerShape(20.dp)
                    )
                    .testTag("start_match_button"),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor,
                    disabledContainerColor = Color(0x22303A58)
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = if (isSoloReady) Color.Black else TextMuted,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isSoloReady) "START MATCH" else "ADD AT LEAST 2 PLAYERS",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = if (isSoloReady) Color.Black else TextMuted,
                        letterSpacing = 1.sp,
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun SectionHeader(title: String, emoji: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = emoji,
            fontSize = 16.sp,
            modifier = Modifier.padding(end = 6.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = TextSecondary,
            letterSpacing = 0.5.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun ModeTabButton(
    selected: Boolean,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    activeColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        modifier = modifier
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (selected) {
                    Brush.verticalGradient(
                        listOf(
                            activeColor,
                            activeColor.copy(alpha = 0.85f)
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            Color.Transparent
                        )
                    )
                }
            )
            .border(
                1.dp,
                if (selected) Color.White.copy(alpha = 0.6f) else Color.Transparent,
                RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.Black else TextSecondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = title,
                color = if (selected) Color.Black else TextSecondary,
                fontWeight = if (selected) FontWeight.Black else FontWeight.Medium,
                fontSize = 13.sp
            )
        }
    }
}
