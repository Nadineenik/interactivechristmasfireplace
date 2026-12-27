package com.nadinee.interactivechristmasfireplace.animation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRedDark
import com.nadinee.interactivechristmasfireplace.ui.theme.EmberRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodDark
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodLight
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodMid
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm

/**
 * Burning stacked logs with pulsing ember bed and glowing bark cracks.
 */
@Composable
fun EmberAnimation(
    emberGlowPercent: Int,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "ember")
    val pulse by infinite.animateFloat(
        initialValue = 0.72f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "emberPulse"
    )

    val emberAlpha = (emberGlowPercent / 100f).coerceIn(0f, 1f) * pulse

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Glowing ember bed under logs
        drawOval(
            color = ChristmasRedDark,
            topLeft = Offset(w * 0.09f, h * 0.72f),
            size = Size(w * 0.82f, h * 0.25f)
        )

        val coals = listOf(
            Triple(0.27f, 0.84f, FireGlow),
            Triple(0.38f, 0.87f, EmberRed),
            Triple(0.50f, 0.83f, FireGlow),
            Triple(0.62f, 0.87f, EmberRed),
            Triple(0.73f, 0.84f, FireGlow)
        )
        coals.forEach { (cx, cy, color) ->
            drawCircle(
                color = color.copy(alpha = emberAlpha),
                radius = h * 0.068f,
                center = Offset(w * cx, h * cy)
            )
        }

        // Back log
        rotate(degrees = -5f, pivot = Offset(w * 0.50f, h * 0.60f)) {
            drawRoundRect(
                color = WoodMid,
                topLeft = Offset(w * 0.14f, h * 0.40f),
                size = Size(w * 0.72f, h * 0.28f),
                cornerRadius = CornerRadius(h * 0.13f, h * 0.13f)
            )
            drawOval(
                color = Color(0xFF5A3721),
                topLeft = Offset(w * 0.12f, h * 0.40f),
                size = Size(w * 0.06f, h * 0.28f)
            )
            drawLine(
                color = FireGlow.copy(alpha = emberAlpha),
                start = Offset(w * 0.30f, h * 0.50f),
                end = Offset(w * 0.43f, h * 0.53f),
                strokeWidth = h * 0.032f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = FireGlow.copy(alpha = emberAlpha),
                start = Offset(w * 0.58f, h * 0.47f),
                end = Offset(w * 0.70f, h * 0.52f),
                strokeWidth = h * 0.032f,
                cap = StrokeCap.Round
            )
        }

        // Front left log
        rotate(degrees = 8f, pivot = Offset(w * 0.36f, h * 0.68f)) {
            drawRoundRect(
                color = WoodWarm,
                topLeft = Offset(w * 0.10f, h * 0.54f),
                size = Size(w * 0.54f, h * 0.27f),
                cornerRadius = CornerRadius(h * 0.12f, h * 0.12f)
            )
            drawOval(
                color = WoodLight,
                topLeft = Offset(w * 0.60f, h * 0.54f),
                size = Size(w * 0.055f, h * 0.27f)
            )
            drawLine(
                color = EmberRed.copy(alpha = emberAlpha),
                start = Offset(w * 0.23f, h * 0.64f),
                end = Offset(w * 0.39f, h * 0.68f),
                strokeWidth = h * 0.038f,
                cap = StrokeCap.Round
            )
        }

        // Front right log
        rotate(degrees = -9f, pivot = Offset(w * 0.66f, h * 0.68f)) {
            drawRoundRect(
                color = WoodDark,
                topLeft = Offset(w * 0.36f, h * 0.55f),
                size = Size(w * 0.54f, h * 0.27f),
                cornerRadius = CornerRadius(h * 0.12f, h * 0.12f)
            )
            drawOval(
                color = Color(0xFF5A3721),
                topLeft = Offset(w * 0.35f, h * 0.55f),
                size = Size(w * 0.055f, h * 0.27f)
            )
            drawLine(
                color = FireGlow.copy(alpha = emberAlpha),
                start = Offset(w * 0.50f, h * 0.68f),
                end = Offset(w * 0.69f, h * 0.64f),
                strokeWidth = h * 0.034f,
                cap = StrokeCap.Round
            )
        }
    }
}
