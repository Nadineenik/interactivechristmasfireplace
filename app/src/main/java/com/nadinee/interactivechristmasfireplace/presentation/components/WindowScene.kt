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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.animation.SnowAnimation
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyHorizon
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyMid
import com.nadinee.interactivechristmasfireplace.ui.theme.NightSkyTop
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDark
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment

/**
 * Blue-hour exterior window with crescent moon, snowy mountains, pine silhouettes,
 * hanging glowing Christmas star, strictly clipped 3-plane snowfall, and evergreen garland.
 */
@Composable
fun WindowScene(
    snowLevel: SnowLevel,
    garlandsEnabled: Boolean,
    onCycleSnow: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(width = 208.dp, height = 208.dp),
        contentAlignment = Alignment.Center
    ) {
        // Clickable Window
        Box(
            modifier = Modifier
                .size(width = 160.dp, height = 176.dp)
                .clip(RoundedCornerShape(14.dp))
                .border(4.dp, SurfaceHigh, RoundedCornerShape(14.dp))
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
                    color = WarmParchment.copy(alpha = 0.9f),
                    radius = w * 0.08f,
                    center = Offset(w * 0.75f, h * 0.19f)
                )
                drawCircle(
                    color = Color(0xFF0E223D),
                    radius = w * 0.07f,
                    center = Offset(w * 0.78f, h * 0.175f)
                )

                // Stars
                drawCircle(WarmParchment.copy(alpha = 0.8f), 1.4.dp.toPx(), Offset(w * 0.22f, h * 0.14f))
                drawCircle(WarmParchment.copy(alpha = 0.65f), 1.1.dp.toPx(), Offset(w * 0.42f, h * 0.23f))
                drawCircle(WarmParchment.copy(alpha = 0.55f), 1.2.dp.toPx(), Offset(w * 0.30f, h * 0.35f))

                // Far mountains
                drawPath(
                    Path().apply {
                        moveTo(-10f, h * 0.84f)
                        lineTo(w * 0.27f, h * 0.58f)
                        lineTo(w * 0.61f, h * 0.84f)
                        close()
                    },
                    color = Color(0xFF18324A).copy(alpha = 0.8f)
                )
                drawPath(
                    Path().apply {
                        moveTo(w * 0.39f, h * 0.84f)
                        lineTo(w * 0.75f, h * 0.55f)
                        lineTo(w * 1.10f, h * 0.84f)
                        close()
                    },
                    color = Color(0xFF13293E).copy(alpha = 0.85f)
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

                // Pines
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
            )

            // Hanging glowing Christmas star inside window
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                drawLine(
                    color = GoldAccent,
                    start = Offset(w * 0.26f, 0f),
                    end = Offset(w * 0.26f, h * 0.19f),
                    strokeWidth = 1.2.dp.toPx()
                )
                drawCircle(
                    color = FireGlow.copy(alpha = 0.28f),
                    radius = w * 0.11f,
                    center = Offset(w * 0.26f, h * 0.24f)
                )
                drawCircle(
                    color = FireGlow,
                    radius = w * 0.048f,
                    center = Offset(w * 0.26f, h * 0.24f)
                )
            }
        }

        // Lush evergreen garland draping around window
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val arch = Path().apply {
                moveTo(w * 0.09f, h * 0.85f)
                quadraticTo(w * 0.06f, h * 0.46f, w * 0.11f, h * 0.13f)
                quadraticTo(w * 0.50f, h * 0.02f, w * 0.89f, h * 0.13f)
                quadraticTo(w * 0.94f, h * 0.46f, w * 0.91f, h * 0.85f)
            }
            drawPath(arch, PineDark, style = Stroke(width = 19.dp.toPx(), cap = StrokeCap.Round))
            drawPath(arch, PineMid, style = Stroke(width = 14.dp.toPx(), cap = StrokeCap.Round))
            drawPath(arch, PineBright, style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round))

            // Top red velvet bow
            drawPath(
                Path().apply {
                    moveTo(w * 0.50f, h * 0.08f)
                    lineTo(w * 0.42f, h * 0.04f)
                    lineTo(w * 0.44f, h * 0.10f)
                    close()
                    moveTo(w * 0.50f, h * 0.08f)
                    lineTo(w * 0.58f, h * 0.04f)
                    lineTo(w * 0.56f, h * 0.10f)
                    close()
                },
                color = ChristmasRed
            )
            drawCircle(GoldAccent, 4.dp.toPx(), Offset(w * 0.50f, h * 0.08f))

            // Twinkling garland bulbs
            val bulbAlpha = if (garlandsEnabled) 1f else 0.14f
            val bulbs = listOf(
                Offset(w * 0.09f, h * 0.77f),
                Offset(w * 0.08f, h * 0.58f),
                Offset(w * 0.09f, h * 0.42f),
                Offset(w * 0.10f, h * 0.25f),
                Offset(w * 0.27f, h * 0.08f),
                Offset(w * 0.39f, h * 0.06f),
                Offset(w * 0.61f, h * 0.06f),
                Offset(w * 0.73f, h * 0.08f),
                Offset(w * 0.90f, h * 0.25f),
                Offset(w * 0.91f, h * 0.42f),
                Offset(w * 0.92f, h * 0.58f),
                Offset(w * 0.91f, h * 0.77f)
            )
            bulbs.forEach { pos ->
                drawCircle(FireGlow.copy(alpha = 0.28f * bulbAlpha), 6.dp.toPx(), pos)
                drawCircle(FireGlow.copy(alpha = bulbAlpha), 2.7.dp.toPx(), pos)
            }
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawPine(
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
