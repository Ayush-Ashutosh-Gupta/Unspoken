package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.GlassBorderSubtle
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassSurfaceElevated
import com.example.ui.theme.NeonBackground
import com.example.ui.theme.NeonBackgroundDark
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple

/**
 * Ambient Glassmorphic Background with soft glowing gradients and floating light orbs.
 */
@Composable
fun GlassCanvas(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "glass_ambient")
    val glowOffset1 by infiniteTransition.animateFloat(
        initialValue = -30f,
        targetValue = 30f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowOffset1"
    )
    val glowOffset2 by infiniteTransition.animateFloat(
        initialValue = 20f,
        targetValue = -25f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowOffset2"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        NeonBackground,
                        Color(0xFF0F111E),
                        NeonBackgroundDark
                    )
                )
            )
    ) {
        // Top-Right Ambient Cyan Glow Orb
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 60.dp + glowOffset1.dp, y = (-40).dp + glowOffset2.dp)
                .size(240.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            NeonCyan.copy(alpha = 0.15f),
                            NeonCyan.copy(alpha = 0.05f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )

        // Bottom-Left Ambient Magenta Glow Orb
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-60).dp + glowOffset2.dp, y = 50.dp + glowOffset1.dp)
                .size(260.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            NeonMagenta.copy(alpha = 0.14f),
                            NeonPurple.copy(alpha = 0.06f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )

        // Center Ambient Purple Diffuse Glow
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(300.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            NeonPurple.copy(alpha = 0.08f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )

        content()
    }
}

/**
 * Frosted Glass Card with translucent gradient and specular highlights.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    accentColor: Color? = null,
    borderWidth: Dp = 1.dp,
    containerColor: Color = GlassSurface,
    content: @Composable BoxScope.() -> Unit
) {
    val borderBrush = if (accentColor != null) {
        Brush.verticalGradient(
            listOf(
                accentColor.copy(alpha = 0.75f),
                accentColor.copy(alpha = 0.25f),
                GlassBorderSubtle
            )
        )
    } else {
        Brush.verticalGradient(
            listOf(
                GlassBorderLight,
                GlassBorderSubtle,
                Color(0x05FFFFFF)
            )
        )
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        containerColor.copy(alpha = 0.65f),
                        containerColor.copy(alpha = 0.40f)
                    )
                )
            )
            .border(borderWidth, borderBrush, shape)
    ) {
        content()
    }
}

/**
 * Frosted Glass Interactive Button / Chip surface.
 */
@Composable
fun GlassSurfaceButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(14.dp),
    selected: Boolean = false,
    selectedColor: Color = NeonCyan,
    content: @Composable BoxScope.() -> Unit
) {
    val backgroundBrush = if (selected) {
        Brush.verticalGradient(
            listOf(
                selectedColor.copy(alpha = 0.95f),
                selectedColor.copy(alpha = 0.85f)
            )
        )
    } else {
        Brush.verticalGradient(
            listOf(
                GlassSurfaceElevated.copy(alpha = 0.75f),
                GlassSurface.copy(alpha = 0.45f)
            )
        )
    }

    val borderBrush = if (selected) {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = 0.9f),
                selectedColor
            )
        )
    } else {
        Brush.verticalGradient(
            listOf(
                GlassBorderLight,
                GlassBorderSubtle
            )
        )
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(backgroundBrush)
            .border(if (selected) 1.5.dp else 1.dp, borderBrush, shape)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = if (selected) Color.Black else selectedColor),
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
