package com.nadinee.interactivechristmasfireplace.animation

import androidx.compose.animation.core.FastOutSlowInEasing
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.scale
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.OnGold
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment

/**
 * Interactive flickering candle drawn on Canvas.
 */
@Composable
fun CandleAnimation(
    lit: Boolean,
    flickerEnabled: Boolean,
    bodyColor: Color = WarmParchment,
    showDripAccent: Boolean = true,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "candle")
    val flickerScale by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.09f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 820, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "candleFlicker"
    )
    val flickerAlpha by infinite.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 640, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "candleAlpha"
    )

    val flameScaleY = if (lit && flickerEnabled) flickerScale else 1f
    val flameAlpha = if (lit) (if (flickerEnabled) flickerAlpha else 0.96f) else 0f

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Flame halo and teardrop flame
        if (flameAlpha > 0f) {
            drawOval(
                color = FireGlow.copy(alpha = 0.35f * flameAlpha),
                topLeft = Offset(w * 0.16f, h * 0.04f),
                size = Size(w * 0.68f, h * 0.32f)
            )
            scale(scaleX = 1f, scaleY = flameScaleY, pivot = Offset(w * 0.5f, h * 0.32f)) {
                val outerFlame = Path().apply {
                    moveTo(w * 0.5f, h * 0.04f)
                    cubicTo(w * 0.72f, h * 0.16f, w * 0.74f, h * 0.25f, w * 0.5f, h * 0.32f)
                    cubicTo(w * 0.26f, h * 0.25f, w * 0.28f, h * 0.16f, w * 0.5f, h * 0.04f)
                    close()
                }
                drawPath(outerFlame, color = FireGlow.copy(alpha = flameAlpha))

                val innerFlame = Path().apply {
                    moveTo(w * 0.5f, h * 0.14f)
                    cubicTo(w * 0.60f, h * 0.20f, w * 0.60f, h * 0.25f, w * 0.5f, h * 0.30f)
                    cubicTo(w * 0.40f, h * 0.25f, w * 0.40f, h * 0.20f, w * 0.5f, h * 0.14f)
                    close()
                }
                drawPath(innerFlame, color = WarmParchment.copy(alpha = flameAlpha))
            }
        }

        // Wick
        drawRect(
            color = OnGold,
            topLeft = Offset(w * 0.46f, h * 0.30f),
            size = Size(w * 0.08f, h * 0.07f)
        )

        // Wax body
        drawRoundRect(
            color = bodyColor,
            topLeft = Offset(w * 0.22f, h * 0.36f),
            size = Size(w * 0.56f, h * 0.62f),
            cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
        )

        if (showDripAccent) {
            drawRoundRect(
                color = GoldAccent.copy(alpha = 0.35f),
                topLeft = Offset(w * 0.22f, h * 0.36f),
                size = Size(w * 0.56f, h * 0.09f),
                cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
            )
        }
    }
}
