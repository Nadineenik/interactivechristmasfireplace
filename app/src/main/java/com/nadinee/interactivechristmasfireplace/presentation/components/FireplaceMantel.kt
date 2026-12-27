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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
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
import com.nadinee.interactivechristmasfireplace.ui.theme.OnGold
import com.nadinee.interactivechristmasfireplace.ui.theme.OnSurfaceVariant
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDeep
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodDark
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.sin

/**
 * Fireplace mantelpiece with 3 interactive candles, stacked gift boxes with ribbon bows,
 * snowglobe, brass mantle clock, nutcracker soldier, and wood-grain style-reactive mantel beam.
 * Garland & stockings are rendered in [MantelGarlandOverlay] so the surround sits flush below the beam.
 */
@Composable
fun FireplaceMantel(
    settings: FireplaceSettings,
    onToggleCandle: (Int) -> Unit,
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
        // Abundant holiday decorations standing on the mantel shelf
        Row(
            modifier = Modifier
                .width(308.dp)
                .height(54.dp)
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            // Left candle pair (interactive)
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.Bottom) {
                CandleAnimation(
                    lit = settings.candle0Lit,
                    flickerEnabled = settings.candleFlickerEnabled,
                    bodyColor = WarmParchment,
                    modifier = Modifier
                        .size(width = 17.dp, height = 40.dp)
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
                        .size(width = 14.dp, height = 32.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onToggleCandle(1) }
                        )
                )
            }

            // Large left-center wrapped gift stack + snowglobe
            Row(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                // Gift stack (red + cream with bows)
                Canvas(modifier = Modifier.size(width = 36.dp, height = 42.dp)) {
                    val w = size.width
                    val h = size.height
                    drawRoundRect(ChristmasRed, Offset(2f, h * 0.38f), Size(w - 4f, h * 0.60f), CornerRadius(3f, 3f))
                    drawRoundRect(ChristmasRedBright, Offset(1f, h * 0.33f), Size(w - 2f, h * 0.12f), CornerRadius(2f, 2f))
                    drawRect(GoldAccent, Offset(w * 0.44f, h * 0.33f), Size(w * 0.11f, h * 0.65f))
                    drawRect(GoldAccent, Offset(2f, h * 0.62f), Size(w - 4f, h * 0.09f))
                    // Top cream gift
                    drawRoundRect(WarmParchment, Offset(w * 0.19f, h * 0.10f), Size(w * 0.56f, h * 0.26f), CornerRadius(2f, 2f))
                    drawRect(ChristmasRed, Offset(w * 0.43f, h * 0.10f), Size(w * 0.08f, h * 0.26f))
                    // Bow loops
                    drawLine(ChristmasRed, Offset(w * 0.47f, h * 0.10f), Offset(w * 0.34f, h * 0.02f), 1.6.dp.toPx(), StrokeCap.Round)
                    drawLine(ChristmasRed, Offset(w * 0.47f, h * 0.10f), Offset(w * 0.60f, h * 0.02f), 1.6.dp.toPx(), StrokeCap.Round)
                }
                // Snowglobe
                Canvas(modifier = Modifier.size(width = 24.dp, height = 28.dp)) {
                    val w = size.width
                    val h = size.height
                    drawCircle(Color(0xFF173454).copy(alpha = 0.92f), w * 0.39f, Offset(w * 0.50f, h * 0.40f))
                    drawCircle(OnSurfaceVariant.copy(alpha = 0.72f), w * 0.39f, Offset(w * 0.50f, h * 0.40f), style = Stroke(1.2.dp.toPx()))
                    // Mini pine inside globe
                    drawPath(
                        Path().apply {
                            moveTo(w * 0.50f, h * 0.20f)
                            lineTo(w * 0.34f, h * 0.54f)
                            lineTo(w * 0.66f, h * 0.54f)
                            close()
                        },
                        color = Color(0xFF1F3A2C)
                    )
                    // Snow dots
                    drawCircle(WarmParchment, 1.dp.toPx(), Offset(w * 0.38f, h * 0.33f))
                    drawCircle(WarmParchment, 1.dp.toPx(), Offset(w * 0.62f, h * 0.40f))
                    drawCircle(WarmParchment, 0.9.dp.toPx(), Offset(w * 0.50f, h * 0.27f))
                    // Base
                    drawRoundRect(WoodWarm, Offset(w * 0.22f, h * 0.70f), Size(w * 0.56f, h * 0.24f), CornerRadius(3f, 3f))
                    drawRoundRect(GoldAccent, Offset(w * 0.22f, h * 0.70f), Size(w * 0.56f, h * 0.24f), CornerRadius(3f, 3f), style = Stroke(0.9.dp.toPx()))
                }
            }

            // Center arched brass mantle clock
            Canvas(modifier = Modifier.size(width = 36.dp, height = 38.dp)) {
                val w = size.width
                val h = size.height
                val arch = Path().apply {
                    moveTo(w * 0.16f, h * 0.89f)
                    lineTo(w * 0.16f, h * 0.47f)
                    cubicTo(w * 0.16f, h * 0.16f, w * 0.84f, h * 0.16f, w * 0.84f, h * 0.47f)
                    lineTo(w * 0.84f, h * 0.89f)
                    close()
                }
                drawPath(arch, color = WoodWarm)
                drawPath(arch, color = GoldAccent, style = Stroke(1.4.dp.toPx()))
                drawCircle(WarmParchment, w * 0.21f, Offset(w * 0.50f, h * 0.50f))
                drawCircle(GoldAccent, w * 0.21f, Offset(w * 0.50f, h * 0.50f), style = Stroke(1.5.dp.toPx()))
                drawLine(OnGold, Offset(w * 0.50f, h * 0.50f), Offset(w * 0.50f, h * 0.36f), 1.4.dp.toPx(), StrokeCap.Round)
                drawLine(OnGold, Offset(w * 0.50f, h * 0.50f), Offset(w * 0.62f, h * 0.55f), 1.2.dp.toPx(), StrokeCap.Round)
                drawRoundRect(GoldAccent, Offset(w * 0.08f, h * 0.86f), Size(w * 0.84f, h * 0.11f), CornerRadius(2f, 2f))
            }

            // Right-center nutcracker soldier + large emerald/gold gift stack
            Row(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                // Nutcracker soldier
                Canvas(modifier = Modifier.size(width = 18.dp, height = 44.dp)) {
                    val w = size.width
                    val h = size.height
                    // Shako hat & gold band
                    drawRoundRect(SurfaceLow, Offset(w * 0.27f, h * 0.04f), Size(w * 0.46f, h * 0.23f), CornerRadius(2f, 2f))
                    drawRect(GoldAccent, Offset(w * 0.22f, h * 0.23f), Size(w * 0.56f, h * 0.045f))
                    // Face, eyes & mustache
                    drawRoundRect(WarmParchment, Offset(w * 0.27f, h * 0.27f), Size(w * 0.46f, h * 0.18f), CornerRadius(2f, 2f))
                    drawCircle(SurfaceLow, 0.9.dp.toPx(), Offset(w * 0.41f, h * 0.34f))
                    drawCircle(SurfaceLow, 0.9.dp.toPx(), Offset(w * 0.59f, h * 0.34f))
                    drawLine(SurfaceLow, Offset(w * 0.33f, h * 0.41f), Offset(w * 0.67f, h * 0.41f), 1.5.dp.toPx(), StrokeCap.Round)
                    // Red tunic & gold braids
                    drawRect(ChristmasRed, Offset(w * 0.22f, h * 0.45f), Size(w * 0.56f, h * 0.27f))
                    drawLine(GoldAccent, Offset(w * 0.27f, h * 0.50f), Offset(w * 0.73f, h * 0.50f), 1.2.dp.toPx())
                    drawLine(GoldAccent, Offset(w * 0.27f, h * 0.59f), Offset(w * 0.73f, h * 0.59f), 1.2.dp.toPx())
                    // Blue trousers & boots
                    drawRect(Color(0xFF173454), Offset(w * 0.27f, h * 0.72f), Size(w * 0.20f, h * 0.20f))
                    drawRect(Color(0xFF173454), Offset(w * 0.53f, h * 0.72f), Size(w * 0.20f, h * 0.20f))
                    drawRoundRect(OnGold, Offset(w * 0.22f, h * 0.91f), Size(w * 0.56f, h * 0.07f), CornerRadius(2f, 2f))
                }
                // Large gold & emerald gift stack
                Canvas(modifier = Modifier.size(width = 42.dp, height = 46.dp)) {
                    val w = size.width
                    val h = size.height
                    drawRoundRect(GoldAccent, Offset(2f, h * 0.39f), Size(w - 4f, h * 0.59f), CornerRadius(3f, 3f))
                    drawRoundRect(FireGlow, Offset(1f, h * 0.35f), Size(w - 2f, h * 0.11f), CornerRadius(2f, 2f))
                    drawRect(ChristmasRed, Offset(w * 0.45f, h * 0.35f), Size(w * 0.11f, h * 0.63f))
                    drawRect(ChristmasRed, Offset(2f, h * 0.63f), Size(w - 4f, h * 0.10f))
                    // Top emerald gift
                    drawRoundRect(InteriorSurface, Offset(w * 0.19f, h * 0.09f), Size(w * 0.57f, h * 0.28f), CornerRadius(3f, 3f))
                    drawRoundRect(GoldAccent, Offset(w * 0.19f, h * 0.09f), Size(w * 0.57f, h * 0.28f), CornerRadius(3f, 3f), style = Stroke(0.9.dp.toPx()))
                    drawRect(GoldAccent, Offset(w * 0.43f, h * 0.09f), Size(w * 0.095f, h * 0.28f))
                    drawLine(FireGlow, Offset(w * 0.48f, h * 0.09f), Offset(w * 0.35f, h * 0.02f), 1.6.dp.toPx(), StrokeCap.Round)
                    drawLine(FireGlow, Offset(w * 0.48f, h * 0.09f), Offset(w * 0.61f, h * 0.02f), 1.6.dp.toPx(), StrokeCap.Round)
                }
            }

            // Right interactive candle
            CandleAnimation(
                lit = settings.candle2Lit,
                flickerEnabled = settings.candleFlickerEnabled,
                bodyColor = WarmParchment,
                modifier = Modifier
                    .size(width = 17.dp, height = 38.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { onToggleCandle(2) }
                    )
            )
        }

        // Wood-grain textured mantel beam (flush on top of FireplaceSurround)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(28.dp)
                .background(mantelColor, RoundedCornerShape(4.dp))
        ) {
            Canvas(modifier = Modifier.fillMaxWidth().height(28.dp)) {
                val w = size.width
                val h = size.height
                drawRect(WarmParchment.copy(alpha = 0.11f), Offset.Zero, Size(w, 4.dp.toPx()))
                // Procedural horizontal wood grain streaks
                drawLine(WoodDark.copy(alpha = 0.22f), Offset(w * 0.05f, h * 0.38f), Offset(w * 0.88f, h * 0.40f), 1.2.dp.toPx())
                drawLine(WoodDark.copy(alpha = 0.18f), Offset(w * 0.14f, h * 0.66f), Offset(w * 0.94f, h * 0.64f), 1.dp.toPx())
                drawLine(SurfaceLow.copy(alpha = 0.72f), Offset(0f, h - 1.dp.toPx()), Offset(w, h - 1.dp.toPx()), 2.dp.toPx())
            }
        }
    }
}

/**
 * Overlay rendered directly at the bottom seam of the mantel beam so the surround
 * sits flush against the beam with zero gap while the garland & 3 swinging stockings
 * drape organically over the top of the surround.
 */
@Composable
fun MantelGarlandOverlay(
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    onToggleGarlands: () -> Unit,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Box(modifier = modifier.width(304.dp).height(52.dp)) {
        // Clickable evergreen garland
        Canvas(
            modifier = Modifier
                .offset(y = (-8).dp)
                .fillMaxWidth()
                .height(48.dp)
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
            drawPath(garlandPath, PineDeep, style = Stroke(12.dp.toPx(), cap = StrokeCap.Round))
            drawPath(garlandPath, PineMid, style = Stroke(9.dp.toPx(), cap = StrokeCap.Round))
            drawPath(
                garlandPath,
                PineBright,
                style = Stroke(
                    width = 6.5.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 4.dp.toPx()), 0f)
                )
            )

            val bulbMaster = if (garlandsEnabled) 1f else 0.12f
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
            bulbColors.forEachIndexed { idx, (fx, col) ->
                val fy = if (fx < 0.5f) {
                    val t = fx / 0.5f
                    0.12f + 0.24f * sin(t * PI).toFloat()
                } else {
                    val t = (fx - 0.5f) / 0.5f
                    0.12f + 0.24f * sin(t * PI).toFloat()
                }
                val pulse = if (idx % 2 == 0) oddPulse else evenPulse
                val alpha = bulbMaster * pulse
                val pos = Offset(w * fx, h * fy)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(col.copy(alpha = 0.72f * alpha), Color.Transparent),
                        center = pos,
                        radius = 7.dp.toPx()
                    ),
                    radius = 7.dp.toPx(),
                    center = pos
                )
                drawCircle(col.copy(alpha = alpha), 3.dp.toPx(), pos)
            }
        }

        // 3 interactive swinging Christmas stockings
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .offset(y = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            InteractiveStocking(bodyColor = ChristmasRed, accentColor = GoldAccent, isTrim = true)
            InteractiveStocking(bodyColor = InteriorSurface, accentColor = GoldAccent, isTrim = false)
            InteractiveStocking(bodyColor = ChristmasRed, accentColor = WarmParchment, isTrim = false)
        }
    }
}

@Composable
private fun InteractiveStocking(
    bodyColor: Color,
    accentColor: Color,
    isTrim: Boolean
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
        if (isTrim) {
            drawLine(accentColor, Offset(w * 0.27f, h * 0.21f), Offset(w * 0.65f, h * 0.21f), 1.6.dp.toPx())
        } else {
            drawCircle(accentColor, 2.dp.toPx(), Offset(w * 0.46f, h * 0.47f))
        }
    }
}
