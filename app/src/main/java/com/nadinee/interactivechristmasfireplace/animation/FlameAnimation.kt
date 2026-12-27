package com.nadinee.interactivechristmasfireplace.animation

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.nadinee.interactivechristmasfireplace.domain.FireIntensity
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import kotlin.math.cos
import kotlin.math.sin

/**
 * Multi-layered swaying Bezier flame engine rendered on Compose Canvas.
 * Intensity dynamically controls flame speed, height, and brightness.
 */
@Composable
fun FlameAnimation(
    intensity: FireIntensity,
    flameHeightPercent: Int,
    fireBrightnessPercent: Int,
    modifier: Modifier = Modifier
) {
    var time by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(intensity) {
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                if (lastNanos != 0L) {
                    val dt = ((nanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                    time += dt * 2.4f * intensity.speedMultiplier
                }
                lastNanos = nanos
            }
        }
    }

    val heightMult = (flameHeightPercent / 100f) * intensity.heightMultiplier
    val brightAlpha = 0.55f + (fireBrightnessPercent / 100f) * 0.45f

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val baseY = h * 0.84f

        // Warm inner firebox glow
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    FireGlow.copy(alpha = 0.46f * brightAlpha),
                    ChristmasRed.copy(alpha = 0.28f * brightAlpha),
                    Color.Transparent
                ),
                center = Offset(w * 0.5f, h * 0.82f),
                radius = w * 0.72f
            )
        )

        // Outer amber-red flames
        drawFlameTongue(w * 0.365f, baseY, w * 0.21f, h * 0.46f * heightMult, time, 0.2f, ChristmasRed, GoldAccent, 0.72f * brightAlpha)
        drawFlameTongue(w * 0.635f, baseY, w * 0.20f, h * 0.43f * heightMult, time, 1.8f, ChristmasRed, GoldAccent, 0.72f * brightAlpha)
        drawFlameTongue(w * 0.500f, baseY, w * 0.28f, h * 0.59f * heightMult, time, 0.9f, GoldAccent, FireGlow, 0.85f * brightAlpha)

        // Mid golden flames
        drawFlameTongue(w * 0.425f, baseY, w * 0.165f, h * 0.41f * heightMult, time, 2.4f, GoldAccent, FireGlow, 0.88f * brightAlpha)
        drawFlameTongue(w * 0.570f, baseY, w * 0.155f, h * 0.38f * heightMult, time, 3.6f, GoldAccent, FireGlow, 0.88f * brightAlpha)

        // Bright parchment-gold core
        drawFlameTongue(w * 0.500f, baseY, w * 0.135f, h * 0.30f * heightMult, time, 1.4f, WarmParchment, FireGlow, 0.92f * brightAlpha)
    }
}

private fun DrawScope.drawFlameTongue(
    cx: Float,
    baseY: Float,
    width: Float,
    height: Float,
    time: Float,
    phase: Float,
    innerColor: Color,
    outerColor: Color,
    alpha: Float
) {
    val sway = sin(time * 2.6f + phase) * (width * 0.22f) +
            cos(time * 4.3f + phase) * (width * 0.11f)
    val tipX = cx + sway
    val tipY = baseY - height

    val path = Path().apply {
        moveTo(cx - width * 0.5f, baseY)
        cubicTo(
            cx - width * 0.65f, baseY - height * 0.38f,
            tipX - width * 0.25f, baseY - height * 0.72f,
            tipX, tipY
        )
        cubicTo(
            tipX + width * 0.25f, baseY - height * 0.72f,
            cx + width * 0.65f, baseY - height * 0.38f,
            cx + width * 0.5f, baseY
        )
        close()
    }

    drawPath(
        path = path,
        brush = Brush.linearGradient(
            colors = listOf(
                innerColor.copy(alpha = alpha),
                outerColor.copy(alpha = alpha * 0.9f),
                FireGlow.copy(alpha = 0f)
            ),
            start = Offset(cx, baseY),
            end = Offset(tipX, tipY)
        )
    )
}
