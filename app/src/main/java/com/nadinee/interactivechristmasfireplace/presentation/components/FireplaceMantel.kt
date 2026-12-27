package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.animation.CandleAnimation
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.FireplaceStyle
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRedBright
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.MarbleBase
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm
import kotlinx.coroutines.launch

/**
 * Fireplace mantelpiece with 3 interactive candles, holiday gifts, snowglobe,
 * brass clock, nutcracker, style-reactive mantel beam, clickable garland,
 * and 3 swinging stockings.
 */
@Composable
fun FireplaceMantel(
    settings: FireplaceSettings,
    onToggleCandle: (Int) -> Unit,
    onToggleGarlands: () -> Unit,
    modifier: Modifier = Modifier
) {
    val mantelColor by animateColorAsState(
        targetValue = when (settings.style) {
            FireplaceStyle.WOOD -> WoodWarm
            FireplaceStyle.MARBLE -> MarbleBase
            FireplaceStyle.STONE -> SurfaceHigh
        },
        animationSpec = tween(durationMillis = 500),
        label = "mantelColor"
    )

    Column(
        modifier = modifier.width(320.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Items standing on the mantel shelf
        Row(
            modifier = Modifier
                .width(304.dp)
                .height(56.dp)
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            // Left candle pair
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.Bottom) {
                CandleAnimation(
                    lit = settings.candle0Lit,
                    flickerEnabled = settings.candleFlickerEnabled,
                    bodyColor = WarmParchment,
                    modifier = Modifier
                        .size(width = 18.dp, height = 42.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onToggleCandle(0) }
                        )
                )
                CandleAnimation(
                    lit = settings.candle1Lit,
                    flickerEnabled = settings.candleFlickerEnabled,
                    bodyColor = ChristmasRed,
                    showDripAccent = false,
                    modifier = Modifier
                        .size(width = 16.dp, height = 34.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onToggleCandle(1) }
                        )
                )
            }

            // Red gift stack
            Canvas(modifier = Modifier.size(width = 38.dp, height = 42.dp)) {
                val w = size.width
                val h = size.height
                drawRoundRect(ChristmasRed, Offset(2f, h * 0.38f), Size(w - 4f, h * 0.60f), CornerRadius(4f, 4f))
                drawRoundRect(ChristmasRedBright, Offset(0f, h * 0.33f), Size(w, h * 0.12f), CornerRadius(3f, 3f))
                drawRect(GoldAccent, Offset(w * 0.44f, h * 0.33f), Size(w * 0.12f, h * 0.65f))
                drawRoundRect(WarmParchment, Offset(w * 0.20f, h * 0.10f), Size(w * 0.56f, h * 0.24f), CornerRadius(3f, 3f))
                drawRect(ChristmasRed, Offset(w * 0.44f, h * 0.10f), Size(w * 0.09f, h * 0.24f))
            }

            // Brass mantle clock
            Canvas(modifier = Modifier.size(width = 36.dp, height = 38.dp)) {
                val w = size.width
                val h = size.height
                drawRoundRect(WoodWarm, Offset(w * 0.16f, h * 0.20f), Size(w * 0.68f, h * 0.72f), CornerRadius(w * 0.32f, w * 0.32f))
                drawCircle(WarmParchment, w * 0.22f, Offset(w * 0.5f, h * 0.5f))
                drawCircle(GoldAccent, w * 0.22f, Offset(w * 0.5f, h * 0.5f), style = Stroke(2.dp.toPx()))
                drawLine(SurfaceLow, Offset(w * 0.5f, h * 0.5f), Offset(w * 0.5f, h * 0.37f), 1.5.dp.toPx(), StrokeCap.Round)
                drawLine(SurfaceLow, Offset(w * 0.5f, h * 0.5f), Offset(w * 0.61f, h * 0.55f), 1.3.dp.toPx(), StrokeCap.Round)
                drawRoundRect(GoldAccent, Offset(w * 0.08f, h * 0.87f), Size(w * 0.84f, h * 0.11f), CornerRadius(2f, 2f))
            }

            // Gold & emerald gift stack
            Canvas(modifier = Modifier.size(width = 40.dp, height = 44.dp)) {
                val w = size.width
                val h = size.height
                drawRoundRect(GoldAccent, Offset(2f, h * 0.40f), Size(w - 4f, h * 0.58f), CornerRadius(4f, 4f))
                drawRoundRect(FireGlow, Offset(0f, h * 0.35f), Size(w, h * 0.11f), CornerRadius(3f, 3f))
                drawRect(ChristmasRed, Offset(w * 0.44f, h * 0.35f), Size(w * 0.12f, h * 0.63f))
                drawRoundRect(InteriorSurface, Offset(w * 0.18f, h * 0.09f), Size(w * 0.60f, h * 0.27f), CornerRadius(3f, 3f))
                drawRect(GoldAccent, Offset(w * 0.45f, h * 0.09f), Size(w * 0.10f, h * 0.27f))
            }

            // Right interactive candle
            CandleAnimation(
                lit = settings.candle2Lit,
                flickerEnabled = settings.candleFlickerEnabled,
                bodyColor = WarmParchment,
                modifier = Modifier
                    .size(width = 18.dp, height = 40.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { onToggleCandle(2) }
                    )
            )
        }

        // Mantel beam
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(28.dp)
                .background(mantelColor, RoundedCornerShape(4.dp))
                .padding(top = 2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(WarmParchment.copy(alpha = 0.10f))
            )
        }

        // Zero-height overlay for clickable garland & 3 swinging stockings
        Box(
            modifier = Modifier
                .width(304.dp)
                .height(1.dp)
        ) {
            // Garland
            Canvas(
                modifier = Modifier
                    .offset(y = (-8).dp)
                    .fillMaxWidth()
                    .height(46.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onToggleGarlands
                    )
            ) {
                val w = size.width
                val h = size.height
                val garlandPath = Path().apply {
                    moveTo(w * 0.02f, h * 0.12f)
                    quadraticTo(w * 0.25f, h * 0.56f, w * 0.50f, h * 0.24f)
                    quadraticTo(w * 0.75f, h * 0.56f, w * 0.98f, h * 0.12f)
                }
                drawPath(garlandPath, PineMid, style = Stroke(11.dp.toPx(), cap = StrokeCap.Round))
                drawPath(garlandPath, PineBright, style = Stroke(6.5.dp.toPx(), cap = StrokeCap.Round))

                val bulbAlpha = if (settings.garlandsEnabled) 1f else 0.14f
                val bulbColors = listOf(
                    0.09f to FireGlow,
                    0.19f to GoldAccent,
                    0.30f to FireGlow,
                    0.40f to ChristmasRed,
                    0.50f to FireGlow,
                    0.60f to GoldAccent,
                    0.70f to FireGlow,
                    0.81f to ChristmasRed,
                    0.91f to FireGlow
                )
                bulbColors.forEach { (fx, col) ->
                    val fy = if (fx < 0.5f) {
                        val t = fx / 0.5f
                        0.12f + 0.24f * kotlin.math.sin(t * Math.PI).toFloat()
                    } else {
                        val t = (fx - 0.5f) / 0.5f
                        0.12f + 0.24f * kotlin.math.sin(t * Math.PI).toFloat()
                    }
                    drawCircle(col.copy(alpha = bulbAlpha), 3.dp.toPx(), Offset(w * fx, h * fy))
                }
            }

            // 3 Interactive Stockings
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .offset(y = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InteractiveStocking(bodyColor = ChristmasRed, dotColor = GoldAccent)
                InteractiveStocking(bodyColor = InteriorSurface, dotColor = GoldAccent)
                InteractiveStocking(bodyColor = ChristmasRed, dotColor = WarmParchment)
            }
        }
    }
}

@Composable
private fun InteractiveStocking(
    bodyColor: Color,
    dotColor: Color
) {
    val rotation = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()

    Canvas(
        modifier = Modifier
            .size(width = 26.dp, height = 38.dp)
            .graphicsLayer {
                rotationZ = rotation.value
                transformOrigin = TransformOrigin(0.5f, 0f)
            }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                scope.launch {
                    rotation.animateTo(
                        targetValue = 0f,
                        animationSpec = keyframes {
                            durationMillis = 850
                            10f at 160
                            -8f at 360
                            5f at 560
                            -3f at 710
                            0f at 850
                        }
                    )
                }
            }
    ) {
        val w = size.width
        val h = size.height
        drawRoundRect(
            color = WarmParchment,
            topLeft = Offset(w * 0.23f, h * 0.05f),
            size = Size(w * 0.46f, h * 0.16f),
            cornerRadius = CornerRadius(4f, 4f)
        )
        drawPath(
            Path().apply {
                moveTo(w * 0.27f, h * 0.21f)
                lineTo(w * 0.65f, h * 0.21f)
                lineTo(w * 0.65f, h * 0.63f)
                quadraticTo(w * 0.85f, h * 0.78f, w * 0.85f, h * 0.90f)
                quadraticTo(w * 0.85f, h * 0.98f, w * 0.46f, h * 0.98f)
                lineTo(w * 0.30f, h * 0.98f)
                quadraticTo(w * 0.18f, h * 0.95f, w * 0.23f, h * 0.80f)
                lineTo(w * 0.27f, h * 0.63f)
                close()
            },
            color = bodyColor
        )
        drawCircle(dotColor, 2.dp.toPx(), Offset(w * 0.46f, h * 0.47f))
    }
}
