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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRedDark
import com.nadinee.interactivechristmasfireplace.ui.theme.EmberRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodDark
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodLight
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodMid
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm

/**
 * Burning stacked logs with bark grain lines, growth rings, soft glowing coal halos,
 * and pulsing ember cracks.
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
            val center = Offset(w * cx, h * cy)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color.copy(alpha = 0.65f * emberAlpha), Color.Transparent),
                    center = center,
                    radius = h * 0.16f
                ),
                radius = h * 0.16f,
                center = center
            )
            drawCircle(
                color = color.copy(alpha = emberAlpha),
                radius = h * 0.068f,
                center = center
            )
        }

        // Back log (with bark texture & growth ring)
        rotate(degrees = -5f, pivot = Offset(w * 0.50f, h * 0.60f)) {
            drawRoundRect(
                color = WoodMid,
                topLeft = Offset(w * 0.14f, h * 0.40f),
                size = Size(w * 0.72f, h * 0.28f),
                cornerRadius = CornerRadius(h * 0.13f, h * 0.13f)
            )
            drawLine(WoodDark.copy(alpha = 0.7f), Offset(w * 0.20f, h * 0.46f), Offset(w * 0.81f, h * 0.46f), h * 0.02f)
            drawLine(WoodDark.copy(alpha = 0.7f), Offset(w * 0.25f, h * 0.57f), Offset(w * 0.76f, h * 0.57f), h * 0.02f)
            drawOval(Color(0xFF5A3721), Offset(w * 0.12f, h * 0.40f), Size(w * 0.06f, h * 0.28f))
            drawOval(
                color = Color(0xFF8C5A38).copy(alpha = 0.72f),
                topLeft = Offset(w * 0.135f, h * 0.46f),
                size = Size(w * 0.03f, h * 0.16f),
                style = Stroke(width = h * 0.015f)
            )
            drawLine(FireGlow.copy(alpha = emberAlpha), Offset(w * 0.30f, h * 0.50f), Offset(w * 0.43f, h * 0.53f), h * 0.032f, StrokeCap.Round)
            drawLine(FireGlow.copy(alpha = emberAlpha), Offset(w * 0.58f, h * 0.47f), Offset(w * 0.70f, h * 0.52f), h * 0.032f, StrokeCap.Round)
        }

        // Front left log (with bark texture & growth ring)
        rotate(degrees = 8f, pivot = Offset(w * 0.36f, h * 0.68f)) {
            drawRoundRect(
                color = WoodWarm,
                topLeft = Offset(w * 0.10f, h * 0.54f),
                size = Size(w * 0.54f, h * 0.27f),
                cornerRadius = CornerRadius(h * 0.12f, h * 0.12f)
            )
            drawLine(WoodDark.copy(alpha = 0.75f), Offset(w * 0.15f, h * 0.61f), Offset(w * 0.58f, h * 0.61f), h * 0.02f)
            drawLine(WoodDark.copy(alpha = 0.75f), Offset(w * 0.18f, h * 0.72f), Offset(w * 0.54f, h * 0.72f), h * 0.02f)
            drawOval(WoodLight, Offset(w * 0.60f, h * 0.54f), Size(w * 0.055f, h * 0.27f))
            drawOval(
                color = Color(0xFF9B6844).copy(alpha = 0.75f),
                topLeft = Offset(w * 0.613f, h * 0.60f),
                size = Size(w * 0.028f, h * 0.14f),
                style = Stroke(width = h * 0.015f)
            )
            drawLine(EmberRed.copy(alpha = emberAlpha), Offset(w * 0.23f, h * 0.64f), Offset(w * 0.39f, h * 0.68f), h * 0.038f, StrokeCap.Round)
        }

        // Front right log (with bark texture & growth ring)
        rotate(degrees = -9f, pivot = Offset(w * 0.66f, h * 0.68f)) {
            drawRoundRect(
                color = WoodDark,
                topLeft = Offset(w * 0.36f, h * 0.55f),
                size = Size(w * 0.54f, h * 0.27f),
                cornerRadius = CornerRadius(h * 0.12f, h * 0.12f)
            )
            drawLine(Color(0xFF1F1006).copy(alpha = 0.8f), Offset(w * 0.43f, h * 0.62f), Offset(w * 0.83f, h * 0.62f), h * 0.02f)
            drawLine(Color(0xFF1F1006).copy(alpha = 0.8f), Offset(w * 0.46f, h * 0.73f), Offset(w * 0.80f, h * 0.73f), h * 0.02f)
            drawOval(Color(0xFF5A3721), Offset(w * 0.35f, h * 0.55f), Size(w * 0.055f, h * 0.27f))
            drawOval(
                color = Color(0xFF8C5A38).copy(alpha = 0.72f),
                topLeft = Offset(w * 0.364f, h * 0.61f),
                size = Size(w * 0.028f, h * 0.14f),
                style = Stroke(width = h * 0.015f)
            )
            drawLine(FireGlow.copy(alpha = emberAlpha), Offset(w * 0.50f, h * 0.68f), Offset(w * 0.69f, h * 0.64f), h * 0.034f, StrokeCap.Round)
        }
    }
}
