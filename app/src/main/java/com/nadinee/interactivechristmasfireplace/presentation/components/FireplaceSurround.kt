package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.animation.EmberAnimation
import com.nadinee.interactivechristmasfireplace.animation.FlameAnimation
import com.nadinee.interactivechristmasfireplace.animation.SparkAnimation
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.FireplaceStyle
import com.nadinee.interactivechristmasfireplace.presentation.fireplace.SparkBurstEvent
import com.nadinee.interactivechristmasfireplace.ui.theme.DarkGround
import com.nadinee.interactivechristmasfireplace.ui.theme.DeepestShadow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.MarbleBase
import com.nadinee.interactivechristmasfireplace.ui.theme.StoneMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodDark
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodMid
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm

/**
 * Switchable fireplace surround (Classic Stone / Rustic Wood / Elegant Marble)
 * enclosing the recessed 3D firebox, iron grate, flames, embers, and sparks.
 */
@Composable
fun FireplaceSurround(
    settings: FireplaceSettings,
    sparkBurstEvent: SparkBurstEvent,
    onTapFire: () -> Unit,
    onTapLogs: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(336.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(288.dp)
                .height(240.dp)
                .background(InteriorSurface)
                .border(8.dp, SurfaceHigh),
            contentAlignment = Alignment.BottomCenter
        ) {
            // Style texture overlay
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                when (settings.style) {
                    FireplaceStyle.STONE -> {
                        val blocks = listOf(
                            Triple(0.01f, 0.01f, Size(w * 0.21f, h * 0.10f)) to StoneMid,
                            Triple(0.23f, 0.01f, Size(w * 0.26f, h * 0.10f)) to SurfaceHigh,
                            Triple(0.51f, 0.01f, Size(w * 0.25f, h * 0.10f)) to StoneMid,
                            Triple(0.77f, 0.01f, Size(w * 0.22f, h * 0.10f)) to SurfaceHigh,
                            Triple(0.01f, 0.13f, Size(w * 0.11f, h * 0.18f)) to SurfaceHigh,
                            Triple(0.01f, 0.33f, Size(w * 0.11f, h * 0.20f)) to StoneMid,
                            Triple(0.01f, 0.55f, Size(w * 0.11f, h * 0.20f)) to SurfaceHigh,
                            Triple(0.01f, 0.77f, Size(w * 0.11f, h * 0.21f)) to StoneMid,
                            Triple(0.88f, 0.13f, Size(w * 0.11f, h * 0.18f)) to StoneMid,
                            Triple(0.88f, 0.33f, Size(w * 0.11f, h * 0.20f)) to SurfaceHigh,
                            Triple(0.88f, 0.55f, Size(w * 0.11f, h * 0.20f)) to StoneMid,
                            Triple(0.88f, 0.77f, Size(w * 0.11f, h * 0.21f)) to SurfaceHigh
                        )
                        blocks.forEach { (spec, color) ->
                            drawRoundRect(
                                color = color.copy(alpha = 0.72f),
                                topLeft = Offset(w * spec.first, h * spec.second),
                                size = spec.third,
                                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
                            )
                        }
                    }

                    FireplaceStyle.WOOD -> {
                        drawRect(WoodWarm, Offset.Zero, Size(w, h * 0.12f))
                        drawRect(WoodMid, Offset(0f, h * 0.12f), Size(w * 0.12f, h * 0.88f))
                        drawRect(WoodMid, Offset(w * 0.88f, h * 0.12f), Size(w * 0.12f, h * 0.88f))
                        drawLine(WoodDark, Offset(0f, h * 0.06f), Offset(w, h * 0.06f), 1.5.dp.toPx())
                        drawLine(WoodDark, Offset(w * 0.06f, h * 0.12f), Offset(w * 0.06f, h), 1.5.dp.toPx())
                        drawLine(WoodDark, Offset(w * 0.94f, h * 0.12f), Offset(w * 0.94f, h), 1.5.dp.toPx())
                    }

                    FireplaceStyle.MARBLE -> {
                        drawRect(MarbleBase, Offset.Zero, Size(w, h * 0.12f))
                        drawRect(MarbleBase, Offset(0f, h * 0.12f), Size(w * 0.12f, h * 0.88f))
                        drawRect(MarbleBase, Offset(w * 0.88f, h * 0.12f), Size(w * 0.12f, h * 0.88f))
                        drawLine(
                            color = GoldAccent.copy(alpha = 0.45f),
                            start = Offset(w * 0.04f, h * 0.04f),
                            end = Offset(w * 0.92f, h * 0.08f),
                            strokeWidth = 1.dp.toPx()
                        )
                        drawLine(GoldAccent.copy(alpha = 0.25f), Offset(w * 0.04f, h * 0.16f), Offset(w * 0.04f, h * 0.96f), 1.dp.toPx())
                        drawLine(GoldAccent.copy(alpha = 0.25f), Offset(w * 0.96f, h * 0.16f), Offset(w * 0.96f, h * 0.96f), 1.dp.toPx())
                        drawRect(GoldAccent.copy(alpha = 0.65f), Offset(w * 0.12f, h * 0.12f), Size(w * 0.76f, 3.dp.toPx()))
                    }
                }
            }

            // 3D Recessed Firebox Niche
            Box(
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .width(208.dp)
                    .height(192.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .background(SurfaceLow)
                    .border(1.dp, SurfaceHigh, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                contentAlignment = Alignment.BottomCenter
            ) {
                // Perspective firebrick walls & iron grate
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    // Angled side walls
                    drawPath(
                        Path().apply {
                            moveTo(0f, 0f); lineTo(w * 0.125f, h * 0.09f)
                            lineTo(w * 0.125f, h * 0.85f); lineTo(0f, h); close()
                        },
                        color = DarkGround
                    )
                    drawPath(
                        Path().apply {
                            moveTo(w, 0f); lineTo(w * 0.875f, h * 0.09f)
                            lineTo(w * 0.875f, h * 0.85f); lineTo(w, h); close()
                        },
                        color = DarkGround
                    )
                    // Ceiling soot plane
                    drawPath(
                        Path().apply {
                            moveTo(0f, 0f); lineTo(w, 0f)
                            lineTo(w * 0.875f, h * 0.09f); lineTo(w * 0.125f, h * 0.09f); close()
                        },
                        color = DeepestShadow
                    )
                    // Back firebrick wall
                    drawRect(
                        color = Color(0xFF121D18),
                        topLeft = Offset(w * 0.125f, h * 0.09f),
                        size = Size(w * 0.75f, h * 0.76f)
                    )
                    for (i in 1..6) {
                        val y = h * (0.09f + i * 0.10f)
                        drawLine(
                            color = InteriorSurface.copy(alpha = 0.45f),
                            start = Offset(w * 0.125f, y),
                            end = Offset(w * 0.875f, y),
                            strokeWidth = 1.dp.toPx()
                        )
                    }

                    // Iron fire grate
                    drawLine(SurfaceHigh, Offset(w * 0.27f, h * 0.87f), Offset(w * 0.27f, h * 0.96f), 2.5.dp.toPx())
                    drawLine(SurfaceHigh, Offset(w * 0.42f, h * 0.87f), Offset(w * 0.42f, h * 0.96f), 2.5.dp.toPx())
                    drawLine(SurfaceHigh, Offset(w * 0.58f, h * 0.87f), Offset(w * 0.58f, h * 0.96f), 2.5.dp.toPx())
                    drawLine(SurfaceHigh, Offset(w * 0.73f, h * 0.87f), Offset(w * 0.73f, h * 0.96f), 2.5.dp.toPx())
                }

                // Live animated flames
                FlameAnimation(
                    intensity = settings.intensity,
                    flameHeightPercent = settings.flameHeight,
                    fireBrightnessPercent = settings.fireBrightness,
                    modifier = Modifier.fillMaxSize()
                )

                // Rising ambient & burst sparks
                SparkAnimation(
                    intensity = settings.intensity,
                    sparksEnabled = settings.sparksEnabled,
                    fireBrightnessPercent = settings.fireBrightness,
                    burstEvent = sparkBurstEvent,
                    modifier = Modifier.fillMaxSize()
                )

                // Interactive fire tap area
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 12.dp, bottom = 56.dp)
                        .width(176.dp)
                        .height(120.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onTapFire
                        )
                )

                // Interactive burning logs & glowing embers
                EmberAnimation(
                    emberGlowPercent = settings.emberGlow,
                    modifier = Modifier
                        .padding(bottom = 4.dp)
                        .width(176.dp)
                        .height(56.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onTapLogs
                        )
                )
            }
        }

        // Hearthstone base
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(20.dp)
                .background(SurfaceHigh, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                .border(1.dp, SurfaceLow)
        )
    }
}
