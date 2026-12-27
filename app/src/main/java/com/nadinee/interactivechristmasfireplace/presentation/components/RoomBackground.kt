package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.domain.LightingMode
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.DarkGround
import com.nadinee.interactivechristmasfireplace.ui.theme.DeepestShadow
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import kotlin.math.sin
import kotlin.random.Random

private class DustMote(
    var x: Float,
    var y: Float,
    val r: Float,
    val vy: Float,
    val vx: Float,
    val phase: Float,
    val warm: Boolean
)

/**
 * Full-bleed chalet wall paneling, chimney breast, wainscoting, plank floor,
 * volumetric light rays, dust motes, and smooth lighting mode tint.
 */
@Composable
fun RoomBackground(
    lighting: LightingMode,
    roomBrightnessPercent: Int,
    fireBrightnessPercent: Int,
    modifier: Modifier = Modifier
) {
    val brightFactor = roomBrightnessPercent / 100f
    val fireFactor = fireBrightnessPercent / 100f

    val targetTint = when (lighting) {
        LightingMode.WARM_GLOW -> FireGlow.copy(alpha = 0.14f * brightFactor)
        LightingMode.BLUE_HOUR -> Color(0xFF4A86C4).copy(alpha = 0.22f * brightFactor)
        LightingMode.CANDLELIGHT -> GoldAccent.copy(alpha = 0.12f * brightFactor)
        LightingMode.MIDNIGHT -> Color(0xFF070C0A).copy(alpha = 0.72f - 0.22f * brightFactor)
        LightingMode.CHRISTMAS_LIGHTS -> ChristmasRed.copy(alpha = 0.14f * brightFactor)
    }
    val smoothTint by animateColorAsState(
        targetValue = targetTint,
        animationSpec = tween(durationMillis = 600),
        label = "lightingTint"
    )

    val motes = remember {
        List(36) { i ->
            val warm = i % 2 == 0
            DustMote(
                x = Random.nextFloat(),
                y = if (warm) 0.45f + Random.nextFloat() * 0.45f else 0.12f + Random.nextFloat() * 0.38f,
                r = 1.0f + Random.nextFloat() * 2.0f,
                vy = if (warm) -(0.015f + Random.nextFloat() * 0.025f) else 0.008f + Random.nextFloat() * 0.018f,
                vx = (Random.nextFloat() - 0.5f) * 0.015f,
                phase = Random.nextFloat() * 6.28f,
                warm = warm
            )
        }
    }
    var time by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                if (lastNanos != 0L) {
                    val dt = ((nanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                    time += dt
                    motes.forEach { m ->
                        m.x += m.vx * dt + sin(time * 0.7f + m.phase) * 0.0005f
                        m.y += m.vy * dt
                        if (m.warm && m.y < 0.38f) {
                            m.y = 0.90f
                            m.x = 0.20f + Random.nextFloat() * 0.60f
                        }
                        if (!m.warm && m.y > 0.52f) {
                            m.y = 0.11f
                            m.x = 0.24f + Random.nextFloat() * 0.52f
                        }
                        if (m.x < 0f) m.x = 1f
                        if (m.x > 1f) m.x = 0f
                    }
                }
                lastNanos = nanos
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        // Wall gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(SurfaceLow, DarkGround, SurfaceLow)
                    )
                )
        )

        // Wood paneling planks & wainscoting & floor planks
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Vertical chalet planks
            var x = 0f
            val plankStep = 36.dp.toPx()
            while (x < w) {
                drawLine(
                    color = SurfaceLow.copy(alpha = 0.55f),
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = 2.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.04f),
                    start = Offset(x + 2.dp.toPx(), 0f),
                    end = Offset(x + 2.dp.toPx(), h),
                    strokeWidth = 1.5.dp.toPx()
                )
                x += plankStep
            }

            // Ambient fire glow behind room props
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FireGlow.copy(alpha = 0.34f * (0.35f + fireFactor * 0.65f)),
                        GoldAccent.copy(alpha = 0.14f * (0.35f + fireFactor * 0.65f)),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.5f, h * 0.62f),
                    radius = w * 0.78f
                ),
                radius = w * 0.78f,
                center = Offset(w * 0.5f, h * 0.62f)
            )
        }

        // Chimney breast rising behind fireplace
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .width(256.dp)
                .height(520.dp)
                .background(InteriorSurface.copy(alpha = 0.72f))
                .border(1.dp, SurfaceHigh.copy(alpha = 0.7f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
                    .background(SurfaceHigh.copy(alpha = 0.85f))
            )
        }

        // Wainscoting & floor
        WainscotingAndFloor()

        // Volumetric blue window rays + warm fire cone + dust motes + smooth lighting tint
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Blue hour ray trapezoid
            val blueRay = Path().apply {
                moveTo(w * 0.32f, h * 0.12f)
                lineTo(w * 0.68f, h * 0.12f)
                lineTo(w * 0.84f, h * 0.52f)
                lineTo(w * 0.16f, h * 0.52f)
                close()
            }
            val rayAlpha = if (lighting == LightingMode.BLUE_HOUR) 0.24f else 0.12f
            drawPath(
                path = blueRay,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF6CA6DB).copy(alpha = rayAlpha * (0.5f + brightFactor * 0.5f)),
                        Color.Transparent
                    ),
                    startY = h * 0.12f,
                    endY = h * 0.52f
                )
            )

            // Floating dust motes
            motes.forEach { m ->
                val pulse = 0.25f + 0.35f * (0.5f + 0.5f * sin(time * 1.6f + m.phase))
                val color = if (m.warm) {
                    FireGlow.copy(alpha = pulse * fireFactor)
                } else {
                    Color(0xFFADD4F5).copy(alpha = pulse * 0.7f)
                }
                drawCircle(
                    color = color,
                    radius = m.r.dp.toPx() * 0.75f,
                    center = Offset(m.x * w, m.y * h)
                )
            }

            // Smooth lighting mode overlay
            drawRect(color = smoothTint)
        }
    }
}

@Composable
private fun BoxScope.WainscotingAndFloor() {
    // Wainscoting
    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(224.dp)
            .background(InteriorSurface.copy(alpha = 0.86f))
            .border(1.dp, SurfaceHigh)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(SurfaceHigh.copy(alpha = 0.75f))
        )
    }

    // Hearth plank floor
    Canvas(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(112.dp)
            .background(SurfaceLow)
    ) {
        var y = 0f
        val row = 14.dp.toPx()
        while (y < size.height) {
            drawLine(
                color = DeepestShadow,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1.dp.toPx()
            )
            y += row
        }
        var x = 0f
        val col = 58.dp.toPx()
        while (x < size.width) {
            drawLine(
                color = SurfaceLow.copy(alpha = 0.8f),
                start = Offset(x, 0f),
                end = Offset(x, size.height),
                strokeWidth = 2.dp.toPx()
            )
            x += col
        }
    }
}
