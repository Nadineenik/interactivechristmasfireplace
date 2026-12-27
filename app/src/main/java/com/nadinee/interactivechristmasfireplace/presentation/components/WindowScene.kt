package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.animation.SnowAnimation
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.EmberRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyHorizon
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyMid
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyTop
import com.nadinee.interactivechristmasfireplace.ui.theme.OnGold
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDark
import com.nadinee.interactivechristmasfireplace.ui.theme.PineHighlight
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Blue-hour exterior window with crescent moon, snow-capped mountains, pine silhouettes,
 * hanging glowing 5-point Christmas star, strictly clipped 3-plane snowfall, frost rim,
 * and lush arched evergreen garland with gold ribbon, pinecones, holly berries, red bows,
 * and alternating twinkling lights.
 */
@Composable
fun WindowScene(
    snowLevel: SnowLevel,
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    onCycleSnow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Box(
        modifier = modifier.size(width = 208.dp, height = 208.dp),
        contentAlignment = Alignment.Center
    ) {
        // Clickable Window
        Box(
            modifier = Modifier
                .size(width = 160.dp, height = 176.dp)
                .clip(RoundedCornerShape(10.dp))
                .border(4.dp, SurfaceHigh, RoundedCornerShape(10.dp))
                .background(SurfaceLow)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onCycleSnow
                )
        ) {
            // Exterior sky, moon, mountains & pines
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                drawRect(
                    brush = Brush.verticalGradient(
                        listOf(NightSkyTop, NightSkyMid, NightSkyHorizon)
                    )
                )

                // Crescent moon
                drawCircle(
                    color = WarmParchment.copy(alpha = 0.92f),
                    radius = w * 0.078f,
                    center = Offset(w * 0.75f, h * 0.19f)
                )
                drawCircle(
                    color = Color(0xFF0E223D),
                    radius = w * 0.070f,
                    center = Offset(w * 0.78f, h * 0.176f)
                )

                // Stars
                drawCircle(WarmParchment.copy(alpha = 0.85f), 1.3.dp.toPx(), Offset(w * 0.22f, h * 0.14f))
                drawCircle(WarmParchment.copy(alpha = 0.65f), 1.0.dp.toPx(), Offset(w * 0.42f, h * 0.23f))
                drawCircle(WarmParchment.copy(alpha = 0.55f), 1.1.dp.toPx(), Offset(w * 0.30f, h * 0.35f))

                // Far mountains with soft snow caps
                drawPath(
                    Path().apply {
                        moveTo(-10f, h * 0.84f)
                        lineTo(w * 0.27f, h * 0.58f)
                        lineTo(w * 0.61f, h * 0.84f)
                        close()
                    },
                    color = Color(0xFF18324A).copy(alpha = 0.85f)
                )
                drawPath(
                    Path().apply {
                        moveTo(w * 0.39f, h * 0.84f)
                        lineTo(w * 0.75f, h * 0.55f)
                        lineTo(w * 1.10f, h * 0.84f)
                        close()
                    },
                    color = Color(0xFF13293E).copy(alpha = 0.88f)
                )
                drawPath(
                    Path().apply {
                        moveTo(w * 0.75f, h * 0.55f)
                        lineTo(w * 0.66f, h * 0.63f)
                        lineTo(w * 0.84f, h * 0.63f)
                        close()
                    },
                    color = WarmParchment.copy(alpha = 0.22f)
                )

                // Snowy ridge
                drawPath(
                    Path().apply {
                        moveTo(0f, h * 0.83f)
                        quadraticTo(w * 0.30f, h * 0.76f, w * 0.58f, h * 0.83f)
                        quadraticTo(w * 0.82f, h * 0.88f, w, h * 0.80f)
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    },
                    color = Color(0xFF254254)
                )

                // Exterior pine silhouettes
                drawPine(w * 0.26f, h * 0.84f, w * 0.18f, h * 0.20f, Color(0xFF122733))
                drawPine(w * 0.73f, h * 0.84f, w * 0.25f, h * 0.26f, Color(0xFF122733))
                drawPine(w * 0.92f, h * 0.86f, w * 0.22f, h * 0.18f, Color(0xFF0E1F29))
            }

            // Strictly clipped 3-plane snowfall
            SnowAnimation(
                snowLevel = snowLevel,
                modifier = Modifier.fillMaxSize()
            )

            // Window mullions + brass latch
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxHeight()
                    .width(6.dp)
                    .background(SurfaceHigh)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(SurfaceHigh)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(width = 10.dp, height = 14.dp)
                    .background(GoldAccent.copy(alpha = 0.9f), RoundedCornerShape(3.dp))
                    .border(1.dp, OnGold.copy(alpha = 0.45f), RoundedCornerShape(3.dp))
            )

            // Hanging glowing 5-point Christmas star inside window + sill frost
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.265f, 0f),
                    end = Offset(w * 0.265f, h * 0.19f),
                    strokeWidth = 1.2.dp.toPx()
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            FireGlow.copy(alpha = 0.36f * oddPulse),
                            Color.Transparent
                        ),
                        center = Offset(w * 0.265f, h * 0.25f),
                        radius = w * 0.14f
                    ),
                    radius = w * 0.14f,
                    center = Offset(w * 0.265f, h * 0.25f)
                )
                drawFivePointStar(
                    center = Offset(w * 0.265f, h * 0.25f),
                    outerRadius = w * 0.085f,
                    innerRadius = w * 0.036f,
                    color = FireGlow
                )

                // Frost glow along sill rim
                drawRect(
                    brush = Brush.verticalGradient(
                        listOf(Color.Transparent, WarmParchment.copy(alpha = 0.22f)),
                        startY = h * 0.91f,
                        endY = h
                    ),
                    topLeft = Offset(0f, h * 0.91f),
                    size = Size(w, h * 0.09f)
                )
            }
        }

        // Lush holiday evergreen garland draping around window
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val arch = Path().apply {
                moveTo(w * 0.09f, h * 0.85f)
                quadraticTo(w * 0.055f, h * 0.46f, w * 0.11f, h * 0.13f)
                quadraticTo(w * 0.50f, h * 0.02f, w * 0.89f, h * 0.13f)
                quadraticTo(w * 0.945f, h * 0.46f, w * 0.91f, h * 0.85f)
            }
            // Shadow, mid-tone & feathery needle dashed layer
            drawPath(arch, PineDark, style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round))
            drawPath(arch, PineMid, style = Stroke(width = 15.dp.toPx(), cap = StrokeCap.Round))
            drawPath(
                arch,
                PineBright,
                style = Stroke(
                    width = 11.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(3.dp.toPx(), 5.dp.toPx()), 0f)
                )
            )

            // Fine pine-needle bough tufts
            val tufts = listOf(
                Offset(0.05f, 0.74f) to Offset(0.11f, 0.70f),
                Offset(0.05f, 0.60f) to Offset(0.11f, 0.56f),
                Offset(0.05f, 0.44f) to Offset(0.11f, 0.40f),
                Offset(0.06f, 0.29f) to Offset(0.12f, 0.25f),
                Offset(0.17f, 0.06f) to Offset(0.22f, 0.12f),
                Offset(0.35f, 0.03f) to Offset(0.39f, 0.09f),
                Offset(0.65f, 0.03f) to Offset(0.61f, 0.09f),
                Offset(0.83f, 0.06f) to Offset(0.78f, 0.12f),
                Offset(0.94f, 0.29f) to Offset(0.88f, 0.25f),
                Offset(0.95f, 0.44f) to Offset(0.89f, 0.40f),
                Offset(0.95f, 0.60f) to Offset(0.89f, 0.56f),
                Offset(0.95f, 0.74f) to Offset(0.89f, 0.70f)
            )
            tufts.forEach { (a, b) ->
                drawLine(
                    color = PineHighlight,
                    start = Offset(w * a.x, h * a.y),
                    end = Offset(w * b.x, h * b.y),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }

            // Gold ribbon spiral
            drawPath(
                arch,
                GoldAccent.copy(alpha = 0.85f),
                style = Stroke(
                    width = 1.6.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(5.dp.toPx(), 4.dp.toPx()), 0f)
                )
            )

            // Pinecones
            rotate(-20f, pivot = Offset(w * 0.20f, h * 0.096f)) {
                drawOval(Color(0xFF5A3721), Offset(w * 0.178f, h * 0.068f), Size(w * 0.044f, h * 0.056f))
            }
            rotate(20f, pivot = Offset(w * 0.80f, h * 0.096f)) {
                drawOval(Color(0xFF5A3721), Offset(w * 0.778f, h * 0.068f), Size(w * 0.044f, h * 0.056f))
            }

            // Holly berry clusters
            val berries = listOf(
                Triple(0.087f, 0.365f, EmberRed), Triple(0.106f, 0.385f, ChristmasRed),
                Triple(0.913f, 0.365f, EmberRed), Triple(0.894f, 0.385f, ChristmasRed),
                Triple(0.087f, 0.644f, EmberRed), Triple(0.106f, 0.664f, ChristmasRed),
                Triple(0.913f, 0.644f, EmberRed), Triple(0.894f, 0.664f, ChristmasRed)
            )
            berries.forEach { (fx, fy, col) ->
                drawCircle(col, 2.5.dp.toPx(), Offset(w * fx, h * fy))
            }

            // Top center red velvet bow with ribbons
            drawBow(Offset(w * 0.50f, h * 0.077f), w * 0.08f, h * 0.042f, withTails = true)
            // Corner bows
            drawBow(Offset(w * 0.106f, h * 0.125f), w * 0.048f, h * 0.030f, withTails = false)
            drawBow(Offset(w * 0.894f, h * 0.125f), w * 0.048f, h * 0.030f, withTails = false)

            // 12 warm twinkling garland bulbs with soft halos
            val bulbMaster = if (garlandsEnabled) 1f else 0.12f
            val bulbs = listOf(
                Offset(w * 0.087f, h * 0.77f),
                Offset(w * 0.082f, h * 0.59f),
                Offset(w * 0.087f, h * 0.42f),
                Offset(w * 0.096f, h * 0.25f),
                Offset(w * 0.269f, h * 0.077f),
                Offset(w * 0.385f, h * 0.063f),
                Offset(w * 0.615f, h * 0.063f),
                Offset(w * 0.731f, h * 0.077f),
                Offset(w * 0.904f, h * 0.25f),
                Offset(w * 0.913f, h * 0.42f),
                Offset(w * 0.918f, h * 0.59f),
                Offset(w * 0.913f, h * 0.77f)
            )
            bulbs.forEachIndexed { idx, pos ->
                val pulse = if (idx % 2 == 0) oddPulse else evenPulse
                val alpha = bulbMaster * pulse
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(FireGlow.copy(alpha = 0.78f * alpha), Color.Transparent),
                        center = pos,
                        radius = 7.dp.toPx()
                    ),
                    radius = 7.dp.toPx(),
                    center = pos
                )
                drawCircle(FireGlow.copy(alpha = alpha), 2.7.dp.toPx(), pos)
            }
        }
    }
}

private fun DrawScope.drawBow(
    center: Offset,
    wingW: Float,
    wingH: Float,
    withTails: Boolean
) {
    drawPath(
        Path().apply {
            moveTo(center.x, center.y)
            lineTo(center.x - wingW, center.y - wingH)
            lineTo(center.x - wingW * 0.8f, center.y + wingH * 0.6f)
            close()
            moveTo(center.x, center.y)
            lineTo(center.x + wingW, center.y - wingH)
            lineTo(center.x + wingW * 0.8f, center.y + wingH * 0.6f)
            close()
        },
        color = ChristmasRed
    )
    if (withTails) {
        drawLine(
            color = ChristmasRed,
            start = Offset(center.x - wingW * 0.14f, center.y + 2.dp.toPx()),
            end = Offset(center.x - wingW * 0.55f, center.y + wingH * 1.9f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            color = ChristmasRed,
            start = Offset(center.x + wingW * 0.14f, center.y + 2.dp.toPx()),
            end = Offset(center.x + wingW * 0.55f, center.y + wingH * 1.9f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
    drawCircle(GoldAccent, if (withTails) 4.dp.toPx() else 3.dp.toPx(), center)
}

internal fun DrawScope.drawFivePointStar(
    center: Offset,
    outerRadius: Float,
    innerRadius: Float,
    color: Color
) {
    val path = Path()
    val startAngle = -PI / 2.0
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) outerRadius else innerRadius
        val angle = startAngle + i * (PI / 5.0)
        val x = center.x + (r * cos(angle)).toFloat()
        val y = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}

private fun DrawScope.drawPine(
    cx: Float,
    baseY: Float,
    width: Float,
    height: Float,
    color: Color
) {
    drawPath(
        Path().apply {
            moveTo(cx - width * 0.5f, baseY)
            lineTo(cx, baseY - height)
            lineTo(cx + width * 0.5f, baseY)
            close()
        },
        color = color
    )
}
