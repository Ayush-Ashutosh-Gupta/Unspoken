package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val UnspokenDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = TextOnAccent,
    primaryContainer = NeonSurfaceVariant,
    onPrimaryContainer = NeonCyan,
    secondary = NeonMagenta,
    onSecondary = TextOnAccent,
    secondaryContainer = NeonSurfaceVariant,
    onSecondaryContainer = NeonMagenta,
    tertiary = NeonAmber,
    onTertiary = TextOnAccent,
    background = NeonBackground,
    onBackground = TextPrimary,
    surface = NeonSurface,
    onSurface = TextPrimary,
    surfaceVariant = NeonSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    error = NeonRed,
    onError = TextOnAccent,
    outline = NeonBorder
)

@Composable
fun UnspokenTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = UnspokenDarkColorScheme,
        typography = Typography,
        content = content
    )
}
