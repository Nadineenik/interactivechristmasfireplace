package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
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
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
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
 * Full-bleed chalet wall paneling with wood grain texture, stone chimney breast
 * with crown molding & dentil trim, wainscoting, plank hearth floor, and soft
 * ambient fire glow rendered behind the room decor.
 */
@Composable
fun RoomBackground(
    fireBrightnessPercent: Int,
    modifier: Modifier = Modifier
) {
    val fireFactor = fireBrightnessPercent / 100f

    val infinite = rememberInfiniteTransition(label = "bgGlow")
    val glowPulse by infinite.animateFloat(
        initialValue = 0.90f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )

    Box(modifier = modifier.fillMaxSize()) {
        // Wall base gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(SurfaceLow, DarkGround, SurfaceLow)
                    )
                )
        )

        // Vertical chalet wood paneling + subtle wood grain streaks + ambient fire glow
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            val plankStep = 36.dp.toPx()
            var x = 0f
            var idx = 0
            while (x < w) {
                // Subtle plank tint variation
                if (idx % 2 == 0) {
                    drawRect(
                        color = Color(0xFF1E2F26).copy(alpha = 0.16f),
                        topLeft = Offset(x, 0f),
                        size = Size(plankStep, h)
                    )
                }
                // Vertical wood grain streaks
                val g1 = x + plankStep * 0.28f
                val g2 = x + plankStep * 0.68f
                drawLine(
                    color = DeepestShadow.copy(alpha = 0.14f),
                    start = Offset(g1, 0f),
                    end = Offset(g1, h),
                    strokeWidth = 1.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.025f),
                    start = Offset(g2, 0f),
                    end = Offset(g2, h),
                    strokeWidth = 1.dp.toPx()
                )
                // Seam groove & warm bevel
                drawLine(
                    color = SurfaceLow.copy(alpha = 0.65f),
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = 2.dp.toPx()
                )
                drawLine(
                    color = GoldAccent.copy(alpha = 0.045f),
                    start = Offset(x + 2.dp.toPx(), 0f),
                    end = Offset(x + 2.dp.toPx(), h),
                    strokeWidth = 1.5.dp.toPx()
                )
                x += plankStep
                idx++
            }

            // Warm ambient radial fire glow behind furniture
            val glowAlpha = (0.35f + fireFactor * 0.65f) * glowPulse.coerceAtMost(1.05f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FireGlow.copy(alpha = (0.38f * glowAlpha).coerceAtMost(0.46f)),
                        GoldAccent.copy(alpha = (0.16f * glowAlpha).coerceAtMost(0.24f)),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.5f, h * 0.62f),
                    radius = w * 0.85f
                ),
                radius = w * 0.85f,
                center = Offset(w * 0.5f, h * 0.62f)
            )
        }

        // Chimney breast with crown molding, dentil trim & mortar courses
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .width(256.dp)
                .height(520.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            InteriorSurface.copy(alpha = 0.62f),
                            InteriorSurface.copy(alpha = 0.78f),
                            InteriorSurface.copy(alpha = 0.62f)
                        )
                    )
                )
                .border(1.dp, SurfaceHigh.copy(alpha = 0.72f))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Mortar courses
                val courseH = 28.dp.toPx()
                var y = courseH
                var row = 0
                while (y < h) {
                    drawLine(
                        color = SurfaceLow.copy(alpha = 0.28f),
                        start = Offset(0f, y),
                        end = Offset(w, y),
                        strokeWidth = 1.6.dp.toPx()
                    )
                    // Staggered subtle stone blocks
                    val offset = if (row % 2 == 0) 0f else 32.dp.toPx()
                    var bx = offset
                    while (bx < w) {
                        drawLine(
                            color = SurfaceLow.copy(alpha = 0.16f),
                            start = Offset(bx, y - courseH),
                            end = Offset(bx, y),
                            strokeWidth = 1.2.dp.toPx()
                        )
                        bx += 64.dp.toPx()
                    }
                    y += courseH
                    row++
                }

                // Subtle surface highlights
                drawRect(
                    brush = Brush.verticalGradient(
                        listOf(SurfaceHigh.copy(alpha = 0.90f), InteriorSurface.copy(alpha = 0.65f))
                    ),
                    topLeft = Offset.Zero,
                    size = Size(w, 16.dp.toPx())
                )
                drawLine(
                    color = SurfaceHigh.copy(alpha = 0.85f),
                    start = Offset(0f, 16.dp.toPx()),
                    end = Offset(w, 16.dp.toPx()),
                    strokeWidth = 1.5.dp.toPx()
                )
                // Dentil greebles under crown molding
                var dx = 0f
                val dentilW = 6.dp.toPx()
                while (dx < w) {
                    drawRect(
                        color = SurfaceLow.copy(alpha = 0.42f),
                        topLeft = Offset(dx, 17.dp.toPx()),
                        size = Size(dentilW, 7.dp.toPx())
                    )
                    dx += dentilW * 2f
                }
            }
        }

        // Wainscoting & plank hearth floor
        WainscotingAndFloor()
    }
}

/**
 * Atmospheric overlay drawn above room decor and below the UI chrome:
 * swaying blue-hour window rays, flickering warm firelight cone, floating
 * bokeh dust motes, and radial lighting-mode vignette (matching the HTML).
 */
@Composable
fun RoomAtmosphereOverlay(
    lighting: LightingMode,
    roomBrightnessPercent: Int,
    fireBrightnessPercent: Int,
    modifier: Modifier = Modifier
) {
    val brightFactor = roomBrightnessPercent / 100f
    val fireFactor = fireBrightnessPercent / 100f

    val infinite = rememberInfiniteTransition(label = "rays")
    val raySway by infinite.animateFloat(
        initialValue = -0.025f,
        targetValue = 0.025f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "raySway"
    )
    val conePulse by infinite.animateFloat(
        initialValue = 0.78f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "conePulse"
    )

    val motes = remember {
        List(42) { i ->
            val warm = i % 2 == 0
            DustMote(
                x = Random.nextFloat(),
                y = if (warm) 0.45f + Random.nextFloat() * 0.45f else 0.11f + Random.nextFloat() * 0.39f,
                r = 0.9f + Random.nextFloat() * 1.9f,
                vy = if (warm) -(0.014f + Random.nextFloat() * 0.026f) else 0.007f + Random.nextFloat() * 0.016f,
                vx = (Random.nextFloat() - 0.5f) * 0.016f,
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
                        m.x += m.vx * dt + sin(time * 0.7f + m.phase) * 0.00045f
                        m.y += m.vy * dt
                        if (m.warm && m.y < 0.38f) {
                            m.y = 0.89f
                            m.x = 0.19f + Random.nextFloat() * 0.62f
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

    val blueRayBase = when (lighting) {
        LightingMode.WARM_GLOW -> 0.65f
        LightingMode.BLUE_HOUR -> 1.0f
        LightingMode.CANDLELIGHT -> 0.45f
        LightingMode.MIDNIGHT -> 0.55f
        LightingMode.CHRISTMAS_LIGHTS -> 0.60f
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Blue-hour volumetric light shafts from window
        val rayOpacity = blueRayBase * (0.55f + brightFactor * 0.45f)
        val blueRay = Path().apply {
            moveTo(w * 0.30f, h * 0.11f)
            lineTo(w * 0.70f, h * 0.11f)
            lineTo(w * (0.86f + raySway), h * 0.50f)
            lineTo(w * (0.14f + raySway), h * 0.50f)
            close()
        }
        drawPath(
            path = blueRay,
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF6CA6DB).copy(alpha = 0.18f * rayOpacity),
                    Color(0xFF4A7EB3).copy(alpha = 0.08f * rayOpacity),
                    Color.Transparent
                ),
                startY = h * 0.11f,
                endY = h * 0.50f
            )
        )

        // Warm volumetric firelight cone rising from hearth
        val coneAlpha = (0.35f + fireFactor * 0.65f) * conePulse
        val fireCone = Path().apply {
            moveTo(w * 0.24f, h * 0.92f)
            lineTo(w * 0.76f, h * 0.92f)
            lineTo(w * 0.86f, h * 0.52f)
            lineTo(w * 0.14f, h * 0.52f)
            close()
        }
        drawPath(
            path = fireCone,
            brush = Brush.radialGradient(
                colors = listOf(
                    FireGlow.copy(alpha = 0.24f * coneAlpha),
                    GoldAccent.copy(alpha = 0.09f * coneAlpha),
                    Color.Transparent
                ),
                center = Offset(w * 0.50f, h * 0.86f),
                radius = w * 0.62f
            )
        )

        // Instanced floating dust motes & bokeh
        motes.forEach { m ->
            val pulse = 0.25f + 0.38f * (0.5f + 0.5f * sin(time * 1.6f + m.phase))
            val radiusPx = m.r.dp.toPx() * 0.85f
            val center = Offset(m.x * w, m.y * h)
            val color = if (m.warm) {
                FireGlow.copy(alpha = pulse * (0.4f + fireFactor * 0.6f))
            } else {
                Color(0xFFADD4F5).copy(alpha = pulse * 0.75f)
            }
            drawCircle(color = color.copy(alpha = color.alpha * 0.32f), radius = radiusPx * 2.2f, center = center)
            drawCircle(color = color, radius = radiusPx, center = center)
        }

        // Radial lighting-mode vignette (no muddy flat wash!)
        drawLightingVignette(lighting, brightFactor)
    }
}

private fun DrawScope.drawLightingVignette(lighting: LightingMode, brightFactor: Float) {
    val w = size.width
    val h = size.height
    when (lighting) {
        LightingMode.WARM_GLOW -> {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FireGlow.copy(alpha = 0.14f * brightFactor),
                        Color(0xFF101E19).copy(alpha = (0.48f - 0.30f * brightFactor).coerceAtLeast(0.08f))
                    ),
                    center = Offset(w * 0.50f, h * 0.60f),
                    radius = h * 0.62f
                )
            )
        }
        LightingMode.BLUE_HOUR -> {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF4A86C4).copy(alpha = 0.22f * brightFactor),
                        Color(0xFF0D1B2D).copy(alpha = (0.56f - 0.26f * brightFactor).coerceAtLeast(0.18f)),
                        Color(0xFF0A121C).copy(alpha = (0.72f - 0.24f * brightFactor).coerceAtLeast(0.28f))
                    ),
                    center = Offset(w * 0.50f, h * 0.24f),
                    radius = h * 0.78f
                )
            )
        }
        LightingMode.CANDLELIGHT -> {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        GoldAccent.copy(alpha = 0.12f * brightFactor),
                        Color(0xFF0A120F).copy(alpha = (0.72f - 0.24f * brightFactor).coerceAtLeast(0.28f))
                    ),
                    center = Offset(w * 0.50f, h * 0.48f),
                    radius = h * 0.66f
                )
            )
        }
        LightingMode.MIDNIGHT -> {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        FireGlow.copy(alpha = 0.06f),
                        Color(0xFF070C0A).copy(alpha = (0.86f - 0.25f * brightFactor).coerceAtLeast(0.36f))
                    ),
                    center = Offset(w * 0.50f, h * 0.64f),
                    radius = h * 0.58f
                )
            )
        }
        LightingMode.CHRISTMAS_LIGHTS -> {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ChristmasRed.copy(alpha = 0.12f * brightFactor),
                        GoldAccent.copy(alpha = 0.08f * brightFactor),
                        Color(0xFF101E19).copy(alpha = (0.50f - 0.28f * brightFactor).coerceAtLeast(0.10f))
                    ),
                    center = Offset(w * 0.32f, h * 0.42f),
                    radius = h * 0.72f
                )
            )
        }
    }
}

@Composable
private fun BoxScope.WainscotingAndFloor() {
    // Wooden wainscoting with baseboard trim
    Box(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(224.dp)
            .background(InteriorSurface.copy(alpha = 0.88f))
            .border(1.dp, SurfaceHigh)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            // Top trim rail
            drawRect(SurfaceHigh.copy(alpha = 0.78f), Offset.Zero, Size(w, 8.dp.toPx()))
            drawLine(SurfaceLow.copy(alpha = 0.7f), Offset(0f, 8.dp.toPx()), Offset(w, 8.dp.toPx()), 1.5.dp.toPx())
            // Vertical wainscoting panels
            var px = 20.dp.toPx()
            val panelStep = 44.dp.toPx()
            while (px < w) {
                drawLine(
                    color = SurfaceLow.copy(alpha = 0.28f),
                    start = Offset(px, 14.dp.toPx()),
                    end = Offset(px, h - 112.dp.toPx()),
                    strokeWidth = 1.dp.toPx()
                )
                drawLine(
                    color = WarmParchment.copy(alpha = 0.03f),
                    start = Offset(px + 2.dp.toPx(), 14.dp.toPx()),
                    end = Offset(px + 2.dp.toPx(), h - 112.dp.toPx()),
                    strokeWidth = 1.dp.toPx()
                )
                px += panelStep
            }
        }
    }

    // Procedural plank hearth floor
    Canvas(
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(112.dp)
            .background(SurfaceLow)
    ) {
        val w = size.width
        val h = size.height
        val rowH = 14.dp.toPx()
        var y = 0f
        var rowIdx = 0
        while (y < h) {
            // Subtle warm plank shade
            drawRect(
                color = if (rowIdx % 2 == 0) Color(0xFF13221C) else Color(0xFF0E1B16),
                topLeft = Offset(0f, y),
                size = Size(w, rowH)
            )
            // Grain sheen
            drawLine(
                color = GoldAccent.copy(alpha = 0.03f),
                start = Offset(0f, y + rowH * 0.45f),
                end = Offset(w, y + rowH * 0.45f),
                strokeWidth = 1.dp.toPx()
            )
            drawLine(
                color = DeepestShadow,
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 1.2.dp.toPx()
            )
            // Staggered plank joints
            val colStep = 58.dp.toPx()
            var x = if (rowIdx % 2 == 0) 0f else colStep * 0.5f
            while (x < w) {
                drawLine(
                    color = SurfaceLow.copy(alpha = 0.85f),
                    start = Offset(x, y),
                    end = Offset(x, y + rowH),
                    strokeWidth = 1.8.dp.toPx()
                )
                x += colStep
            }
            y += rowH
            rowIdx++
        }
        // Subtle floor edge trim
        drawLine(SurfaceHigh, Offset.Zero, Offset(w, 0f), 1.5.dp.toPx())
    }
}
