package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRedDark
import com.nadinee.interactivechristmasfireplace.ui.theme.EmberRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.OnGold
import com.nadinee.interactivechristmasfireplace.ui.theme.OnSurfaceVariant
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDark
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDeep
import com.nadinee.interactivechristmasfireplace.ui.theme.PineHighlight
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodDark
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodLight
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodMid
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodWarm
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import com.nadinee.interactivechristmasfireplace.ui.theme.DarkGround

/**
 * Draped ceiling evergreen garland with hanging red/gold baubles and 10 alternating twinkling fairy lights.
 */
@Composable
fun CeilingGarland(
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Canvas(modifier = modifier.fillMaxWidth().height(64.dp)) {
        val w = size.width
        val h = size.height
        val garland = Path().apply {
            moveTo(-w * 0.02f, h * 0.09f)
            quadraticTo(w * 0.24f, h * 0.59f, w * 0.50f, h * 0.19f)
            quadraticTo(w * 0.76f, h * 0.59f, w * 1.02f, h * 0.09f)
        }
        drawPath(garland, PineDeep, style = Stroke(14.dp.toPx(), cap = StrokeCap.Round))
        drawPath(
            garland,
            PineBright,
            style = Stroke(
                width = 8.dp.toPx(),
                cap = StrokeCap.Round,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(5.dp.toPx(), 5.dp.toPx()), 0f)
            )
        )

        // Hanging red & gold baubles
        val baubles = listOf(
            Triple(0.174f, 0.34f, ChristmasRed to 5.dp.toPx()),
            Triple(0.500f, 0.22f, GoldAccent to 6.dp.toPx()),
            Triple(0.826f, 0.34f, ChristmasRed to 5.dp.toPx())
        )
        baubles.forEach { (fx, topY, pair) ->
            val bx = w * fx
            val by = h * (topY + 0.25f)
            drawLine(GoldAccent, Offset(bx, h * topY), Offset(bx, by - pair.second), 1.dp.toPx())
            drawCircle(pair.first, pair.second, Offset(bx, by))
            drawCircle(WarmParchment.copy(alpha = 0.55f), pair.second * 0.26f, Offset(bx - pair.second * 0.32f, by - pair.second * 0.32f))
        }

        // 10 twinkling fairy lights with soft halos
        val master = if (garlandsEnabled) 1f else 0.12f
        val bulbs = listOf(
            Triple(0.062f, 0.22f, FireGlow),
            Triple(0.133f, 0.33f, GoldAccent),
            Triple(0.246f, 0.38f, FireGlow),
            Triple(0.349f, 0.31f, FireGlow),
            Triple(0.446f, 0.23f, GoldAccent),
            Triple(0.554f, 0.23f, FireGlow),
            Triple(0.656f, 0.31f, FireGlow),
            Triple(0.764f, 0.38f, GoldAccent),
            Triple(0.877f, 0.33f, FireGlow),
            Triple(0.944f, 0.22f, FireGlow)
        )
        bulbs.forEachIndexed { idx, (fx, fy, col) ->
            val pulse = if (idx % 2 == 0) oddPulse else evenPulse
            val alpha = master * pulse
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
            drawCircle(col.copy(alpha = alpha), 2.7.dp.toPx(), pos)
        }
    }
}

/**
 * Vertical evergreen swag on the left wall with red ribbon, gold ring, twin brass bells,
 * berries, ornaments, and twinkling bulbs.
 */
@Composable
fun LeftWallSwag(
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Canvas(modifier = modifier.size(width = 64.dp, height = 148.dp)) {
        val w = size.width
        val h = size.height

        // Gold hanging ring & red ribbon bow
        drawCircle(GoldAccent, 4.dp.toPx(), Offset(w * 0.50f, h * 0.053f), style = Stroke(2.dp.toPx()))
        drawPath(
            Path().apply {
                moveTo(w * 0.50f, h * 0.08f)
                lineTo(w * 0.28f, h * 0.19f)
                lineTo(w * 0.50f, h * 0.16f)
                lineTo(w * 0.72f, h * 0.19f)
                close()
            },
            color = ChristmasRed
        )

        // Vertical pine swag body
        val swag = Path().apply {
            moveTo(w * 0.50f, h * 0.16f)
            cubicTo(w * 0.31f, h * 0.29f, w * 0.28f, h * 0.47f, w * 0.41f, h * 0.64f)
            cubicTo(w * 0.47f, h * 0.75f, w * 0.38f, h * 0.85f, w * 0.50f, h * 0.95f)
            cubicTo(w * 0.62f, h * 0.85f, w * 0.53f, h * 0.75f, w * 0.59f, h * 0.64f)
            cubicTo(w * 0.72f, h * 0.47f, w * 0.69f, h * 0.29f, w * 0.50f, h * 0.16f)
            close()
        }
        drawPath(swag, PineDeep)
        drawPath(swag, PineBright, style = Stroke(1.5.dp.toPx()))

        // Feathery side branches
        listOf(0.31f to 0.36f, 0.48f to 0.55f, 0.67f to 0.72f).forEach { (tipY, midY) ->
            drawPath(
                Path().apply {
                    moveTo(w * 0.24f, h * tipY)
                    lineTo(w * 0.50f, h * midY)
                    lineTo(w * 0.76f, h * tipY)
                },
                color = PineBright,
                style = Stroke(3.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Twin brass bells
        listOf(0.39f to 0.43f, 0.62f to 0.44f).forEach { (bx, by) ->
            drawPath(
                Path().apply {
                    moveTo(w * (bx - 0.05f), h * by)
                    cubicTo(w * (bx - 0.05f), h * (by - 0.05f), w * (bx + 0.05f), h * (by - 0.05f), w * (bx + 0.05f), h * by)
                    lineTo(w * (bx + 0.08f), h * (by + 0.05f))
                    lineTo(w * (bx - 0.08f), h * (by + 0.05f))
                    close()
                },
                color = GoldAccent
            )
        }

        // Red berries & ornaments
        drawCircle(ChristmasRed, 3.dp.toPx(), Offset(w * 0.38f, h * 0.32f))
        drawCircle(GoldAccent, 3.dp.toPx(), Offset(w * 0.62f, h * 0.37f))
        drawCircle(ChristmasRed, 3.5.dp.toPx(), Offset(w * 0.41f, h * 0.53f))
        drawCircle(WarmParchment, 3.dp.toPx(), Offset(w * 0.59f, h * 0.64f))

        // Twinkling bulbs
        val master = if (garlandsEnabled) 1f else 0.14f
        listOf(
            Offset(w * 0.34f, h * 0.25f) to oddPulse,
            Offset(w * 0.66f, h * 0.47f) to evenPulse,
            Offset(w * 0.50f, h * 0.79f) to oddPulse
        ).forEach { (pos, pulse) ->
            val alpha = master * pulse
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(FireGlow.copy(alpha = 0.72f * alpha), Color.Transparent),
                    center = pos,
                    radius = 6.dp.toPx()
                ),
                radius = 6.dp.toPx(),
                center = pos
            )
            drawCircle(FireGlow.copy(alpha = alpha), 2.3.dp.toPx(), pos)
        }
    }
}

/**
 * Two framed winter paintings hung above the fireplace with brass nail wires,
 * gold frames, winter landscapes, and brass nameplate plaques.
 */
@Composable
fun FramedPaintings(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.width(224.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Painting 1: Winter Chalet
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            PaintingWire()
            Box(
                modifier = Modifier
                    .size(width = 96.dp, height = 64.dp)
                    .background(SurfaceLow, RoundedCornerShape(3.dp))
                    .border(3.dp, GoldAccent.copy(alpha = 0.85f), RoundedCornerShape(3.dp))
                    .padding(2.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    drawRect(Brush.verticalGradient(listOf(Color(0xFF0E2233), Color(0xFF223B48))))
                    // Mountains
                    drawPath(Path().apply { moveTo(0f, h * 0.75f); lineTo(w * 0.29f, h * 0.33f); lineTo(w * 0.58f, h * 0.75f); close() }, Color(0xFF3B4A43))
                    drawPath(Path().apply { moveTo(w * 0.37f, h * 0.75f); lineTo(w * 0.70f, h * 0.25f); lineTo(w, h * 0.75f); close() }, Color(0xFF2F3F38))
                    // Snow caps
                    drawPath(Path().apply { moveTo(w * 0.29f, h * 0.33f); lineTo(w * 0.21f, h * 0.46f); lineTo(w * 0.37f, h * 0.46f); close() }, WarmParchment.copy(alpha = 0.65f))
                    drawPath(Path().apply { moveTo(w * 0.70f, h * 0.25f); lineTo(w * 0.61f, h * 0.40f); lineTo(w * 0.79f, h * 0.40f); close() }, WarmParchment.copy(alpha = 0.70f))
                    // Snowy meadow
                    drawPath(
                        Path().apply {
                            moveTo(0f, h * 0.71f)
                            quadraticTo(w * 0.5f, h * 0.63f, w, h * 0.71f)
                            lineTo(w, h); lineTo(0f, h); close()
                        },
                        color = OnSurfaceVariant.copy(alpha = 0.28f)
                    )
                    // Pines
                    drawPath(Path().apply { moveTo(w * 0.145f, h * 0.79f); lineTo(w * 0.197f, h * 0.56f); lineTo(w * 0.25f, h * 0.79f); close() }, SurfaceLow)
                    drawPath(Path().apply { moveTo(w * 0.79f, h * 0.81f); lineTo(w * 0.84f, h * 0.54f); lineTo(w * 0.895f, h * 0.81f); close() }, SurfaceLow)
                    // Chalet cabin + red roof + glowing window
                    drawRect(WoodMid, Offset(w * 0.46f, h * 0.615f), Size(w * 0.105f, h * 0.115f))
                    drawPath(Path().apply { moveTo(w * 0.44f, h * 0.615f); lineTo(w * 0.513f, h * 0.53f); lineTo(w * 0.585f, h * 0.615f); close() }, ChristmasRed)
                    drawRect(FireGlow, Offset(w * 0.493f, h * 0.644f), Size(w * 0.04f, h * 0.048f))
                }
            }
            Box(
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(width = 28.dp, height = 4.dp)
                    .background(GoldAccent.copy(alpha = 0.78f), RoundedCornerShape(2.dp))
            )
        }

        // Painting 2: Snowy Pines & Christmas Star
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            PaintingWire()
            Box(
                modifier = Modifier
                    .size(width = 96.dp, height = 64.dp)
                    .background(SurfaceLow, RoundedCornerShape(3.dp))
                    .border(3.dp, GoldAccent.copy(alpha = 0.85f), RoundedCornerShape(3.dp))
                    .padding(2.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    drawRect(Color(0xFF10253B))
                    drawCircle(FireGlow.copy(alpha = 0.85f), w * 0.059f, Offset(w * 0.75f, h * 0.23f))
                    drawCircle(WarmParchment, 1.dp.toPx(), Offset(w * 0.22f, h * 0.21f))
                    drawCircle(WarmParchment, 0.9.dp.toPx(), Offset(w * 0.43f, h * 0.17f))
                    drawCircle(WarmParchment, 1.dp.toPx(), Offset(w * 0.58f, h * 0.29f))
                    drawPath(
                        Path().apply {
                            moveTo(0f, h * 0.73f)
                            quadraticTo(w * 0.5f, h * 0.60f, w, h * 0.73f)
                            lineTo(w, h); lineTo(0f, h); close()
                        },
                        color = OnSurfaceVariant.copy(alpha = 0.34f)
                    )
                    drawPath(Path().apply { moveTo(w * 0.184f, h * 0.81f); lineTo(w * 0.29f, h * 0.35f); lineTo(w * 0.395f, h * 0.81f); close() }, PineDeep)
                    drawPath(Path().apply { moveTo(w * 0.408f, h * 0.85f); lineTo(w * 0.526f, h * 0.27f); lineTo(w * 0.645f, h * 0.85f); close() }, PineMid)
                    drawPath(Path().apply { moveTo(w * 0.632f, h * 0.81f); lineTo(w * 0.75f, h * 0.40f); lineTo(w * 0.868f, h * 0.81f); close() }, Color(0xFF15281E))
                    drawCircle(FireGlow, 2.dp.toPx(), Offset(w * 0.526f, h * 0.25f))
                    // Red sleigh silhouette
                    drawRoundRect(ChristmasRed, Offset(w * 0.30f, h * 0.73f), Size(w * 0.12f, h * 0.095f), CornerRadius(2f, 2f))
                    drawLine(GoldAccent, Offset(w * 0.276f, h * 0.846f), Offset(w * 0.447f, h * 0.846f), 1.5.dp.toPx(), StrokeCap.Round)
                }
            }
            Box(
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(width = 28.dp, height = 4.dp)
                    .background(GoldAccent.copy(alpha = 0.78f), RoundedCornerShape(2.dp))
            )
        }
    }
}

@Composable
private fun PaintingWire() {
    Canvas(modifier = Modifier.size(width = 36.dp, height = 8.dp)) {
        val w = size.width
        val h = size.height
        drawLine(Color(0xFF6B7B73), Offset(w * 0.09f, h), Offset(w * 0.50f, h * 0.22f), 1.dp.toPx())
        drawLine(Color(0xFF6B7B73), Offset(w * 0.91f, h), Offset(w * 0.50f, h * 0.22f), 1.dp.toPx())
        drawCircle(GoldAccent, 2.dp.toPx(), Offset(w * 0.50f, h * 0.22f))
    }
}

/**
 * Festive evergreen wreath with dashed bright pine needles, berries, red bow, and twinkling lights.
 */
@Composable
fun EvergreenWreath(
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Canvas(modifier = modifier.size(56.dp)) {
        val w = size.width
        val h = size.height
        val c = Offset(w * 0.5f, h * 0.5f)
        val r = size.minDimension * 0.32f
        drawCircle(PineMid, radius = r, center = c, style = Stroke(9.dp.toPx()))
        drawCircle(
            PineBright,
            radius = r,
            center = c,
            style = Stroke(
                width = 5.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 3.dp.toPx()), 0f)
            )
        )
        drawCircle(ChristmasRed, 2.4.dp.toPx(), Offset(w * 0.285f, h * 0.32f))
        drawCircle(ChristmasRed, 2.4.dp.toPx(), Offset(w * 0.715f, h * 0.32f))
        drawCircle(GoldAccent, 2.4.dp.toPx(), Offset(w * 0.25f, h * 0.61f))
        drawCircle(GoldAccent, 2.4.dp.toPx(), Offset(w * 0.75f, h * 0.61f))
        drawCircle(ChristmasRed, 2.6.dp.toPx(), Offset(w * 0.50f, h * 0.82f))

        // Twinkling bulbs
        val master = if (garlandsEnabled) 1f else 0.14f
        drawCircle(FireGlow.copy(alpha = master * oddPulse), 2.1.dp.toPx(), Offset(w * 0.36f, h * 0.23f))
        drawCircle(FireGlow.copy(alpha = master * evenPulse), 2.1.dp.toPx(), Offset(w * 0.64f, h * 0.23f))

        // Red velvet bow & gold knot
        drawPath(
            Path().apply {
                moveTo(w * 0.50f, h * 0.20f)
                lineTo(w * 0.36f, h * 0.11f)
                lineTo(w * 0.39f, h * 0.25f)
                close()
                moveTo(w * 0.50f, h * 0.20f)
                lineTo(w * 0.64f, h * 0.11f)
                lineTo(w * 0.61f, h * 0.25f)
                close()
            },
            color = ChristmasRed
        )
        drawCircle(GoldAccent, 3.dp.toPx(), Offset(w * 0.50f, h * 0.20f))
    }
}

/**
 * Woven festive Christmas hearth rug with dashed inner border, diamond stars,
 * left & right cream fringe, and a wooden tray with hot cocoa mug & gingerbread cookies.
 */
@Composable
fun HearthRug(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(344.dp)
            .height(78.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Rug + fringe + woven pattern
        Canvas(modifier = Modifier.fillMaxWidth().height(64.dp)) {
            val w = size.width
            val h = size.height
            val rugLeft = 8.dp.toPx()
            val rugW = w - 16.dp.toPx()

            // Left & right cream fringe
            var fy = 5.dp.toPx()
            while (fy < h - 4.dp.toPx()) {
                drawRect(WarmParchment.copy(alpha = 0.85f), Offset(0f, fy), Size(rugLeft, 2.dp.toPx()))
                drawRect(WarmParchment.copy(alpha = 0.85f), Offset(w - rugLeft, fy), Size(rugLeft, 2.dp.toPx()))
                fy += 4.dp.toPx()
            }

            // Crimson woven rug body
            drawRoundRect(
                color = ChristmasRed.copy(alpha = 0.92f),
                topLeft = Offset(rugLeft, 0f),
                size = Size(rugW, h),
                cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
            )
            // Subtle weave horizontal lines
            var wy = 6.dp.toPx()
            while (wy < h) {
                drawLine(Color.Black.copy(alpha = 0.12f), Offset(rugLeft + 4f, wy), Offset(w - rugLeft - 4f, wy), 1.dp.toPx())
                wy += 6.dp.toPx()
            }
            // Gold outer border
            drawRoundRect(
                color = GoldAccent.copy(alpha = 0.78f),
                topLeft = Offset(rugLeft, 0f),
                size = Size(rugW, h),
                cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx()),
                style = Stroke(2.dp.toPx())
            )
            // Dashed inner border
            drawRoundRect(
                color = FireGlow.copy(alpha = 0.65f),
                topLeft = Offset(rugLeft + 10.dp.toPx(), 8.dp.toPx()),
                size = Size(rugW - 20.dp.toPx(), h - 16.dp.toPx()),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                style = Stroke(
                    width = 1.2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(5.dp.toPx(), 4.dp.toPx()), 0f)
                )
            )
            // Center inner rectangle
            drawRoundRect(
                color = GoldAccent.copy(alpha = 0.42f),
                topLeft = Offset(w * 0.50f - 78.dp.toPx(), h * 0.50f - 12.dp.toPx()),
                size = Size(156.dp.toPx(), 24.dp.toPx()),
                cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                style = Stroke(1.dp.toPx())
            )
            // Woven 8-point diamond stars
            drawEightPointStar(Offset(rugLeft + 34.dp.toPx(), h * 0.50f), 5.5.dp.toPx(), WarmParchment.copy(alpha = 0.62f))
            drawEightPointStar(Offset(w - rugLeft - 34.dp.toPx(), h * 0.50f), 5.5.dp.toPx(), WarmParchment.copy(alpha = 0.62f))
        }

        // Wooden tray with hot cocoa mug & gingerbread cookies
        Canvas(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 96.dp, y = 0.dp)
                .size(width = 64.dp, height = 24.dp)
        ) {
            val w = size.width
            val h = size.height
            drawOval(WoodWarm, Offset(w * 0.06f, h * 0.68f), Size(w * 0.88f, h * 0.29f))
            drawOval(GoldAccent, Offset(w * 0.06f, h * 0.68f), Size(w * 0.88f, h * 0.29f), style = Stroke(0.9.dp.toPx()))
            // Red mug
            drawRoundRect(ChristmasRed, Offset(w * 0.22f, h * 0.33f), Size(w * 0.19f, h * 0.46f), CornerRadius(2.dp.toPx(), 2.dp.toPx()))
            drawRoundRect(WarmParchment, Offset(w * 0.22f, h * 0.33f), Size(w * 0.19f, h * 0.46f), CornerRadius(2.dp.toPx(), 2.dp.toPx()), style = Stroke(0.9.dp.toPx()))
            // Handle
            drawArc(
                color = WarmParchment,
                startAngle = -90f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(w * 0.37f, h * 0.42f),
                size = Size(w * 0.09f, h * 0.24f),
                style = Stroke(1.5.dp.toPx())
            )
            // Marshmallows
            drawCircle(WarmParchment, 2.dp.toPx(), Offset(w * 0.28f, h * 0.33f))
            drawCircle(WarmParchment, 2.dp.toPx(), Offset(w * 0.35f, h * 0.33f))
            // Gingerbread cookies
            drawCircle(Color(0xFF9B6844), 3.dp.toPx(), Offset(w * 0.625f, h * 0.71f))
            drawCircle(Color(0xFF9B6844), 3.dp.toPx(), Offset(w * 0.75f, h * 0.71f))
        }
    }
}

/**
 * Fireside tufted crimson wingback armchair with turned wooden legs, rolled armrests,
 * brass nailhead trim, fringed knit throw blanket, and evergreen star pillow.
 */
@Composable
fun WingbackArmchair(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(width = 184.dp, height = 236.dp)) {
        val w = size.width
        val h = size.height

        // Turned wooden legs
        drawPath(Path().apply { moveTo(w * 0.196f, h * 0.847f); lineTo(w * 0.16f, h * 0.972f); lineTo(w * 0.214f, h * 0.972f); lineTo(w * 0.25f, h * 0.847f); close() }, WoodMid)
        drawPath(Path().apply { moveTo(w * 0.696f, h * 0.847f); lineTo(w * 0.732f, h * 0.972f); lineTo(w * 0.786f, h * 0.972f); lineTo(w * 0.75f, h * 0.847f); close() }, OnGold)

        // Outer wingback backrest
        drawPath(
            Path().apply {
                moveTo(w * 0.107f, h * 0.167f)
                cubicTo(w * 0.107f, h * 0.069f, w * 0.41f, h * 0.056f, w * 0.589f, h * 0.125f)
                lineTo(w * 0.679f, h * 0.569f)
                lineTo(w * 0.125f, h * 0.611f)
                close()
            },
            color = Color(0xFF6E251A)
        )
        // Tufted crimson velvet inner back
        drawPath(
            Path().apply {
                moveTo(w * 0.161f, h * 0.194f)
                cubicTo(w * 0.179f, h * 0.125f, w * 0.41f, h * 0.111f, w * 0.536f, h * 0.167f)
                lineTo(w * 0.607f, h * 0.542f)
                lineTo(w * 0.179f, h * 0.569f)
                close()
            },
            color = ChristmasRed
        )
        // Tufting dimples
        drawCircle(ChristmasRedDark, 2.dp.toPx(), Offset(w * 0.304f, h * 0.278f))
        drawCircle(ChristmasRedDark, 2.dp.toPx(), Offset(w * 0.429f, h * 0.292f))
        drawCircle(ChristmasRedDark, 2.dp.toPx(), Offset(w * 0.339f, h * 0.389f))

        // Plush seat cushion
        drawPath(
            Path().apply {
                moveTo(w * 0.143f, h * 0.583f)
                lineTo(w * 0.750f, h * 0.542f)
                cubicTo(w * 0.821f, h * 0.556f, w * 0.839f, h * 0.653f, w * 0.786f, h * 0.722f)
                lineTo(w * 0.143f, h * 0.750f)
                close()
            },
            color = Color(0xFF9C4032)
        )
        // Base apron + brass nailhead trim
        drawPath(
            Path().apply {
                moveTo(w * 0.125f, h * 0.722f)
                lineTo(w * 0.786f, h * 0.694f)
                lineTo(w * 0.768f, h * 0.861f)
                lineTo(w * 0.125f, h * 0.875f)
                close()
            },
            color = Color(0xFF6E251A)
        )
        drawLine(
            color = GoldAccent,
            start = Offset(w * 0.161f, h * 0.750f),
            end = Offset(w * 0.750f, h * 0.729f),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(1.dp.toPx(), 6.dp.toPx()), 0f)
        )

        // Rolled front & back armrests
        drawPath(
            Path().apply {
                moveTo(w * 0.054f, h * 0.431f)
                cubicTo(w * 0.054f, h * 0.361f, w * 0.214f, h * 0.361f, w * 0.232f, h * 0.444f)
                lineTo(w * 0.232f, h * 0.736f)
                lineTo(w * 0.071f, h * 0.736f)
                close()
            },
            color = ChristmasRed
        )
        drawPath(
            Path().apply {
                moveTo(w * 0.589f, h * 0.472f)
                cubicTo(w * 0.607f, h * 0.403f, w * 0.786f, h * 0.403f, w * 0.804f, h * 0.486f)
                lineTo(w * 0.804f, h * 0.722f)
                lineTo(w * 0.607f, h * 0.722f)
                close()
            },
            color = Color(0xFF7D2E22)
        )

        // Cozy knit throw blanket draped over left arm
        drawPath(
            Path().apply {
                moveTo(w * 0.071f, h * 0.403f)
                cubicTo(w * 0.143f, h * 0.389f, w * 0.232f, h * 0.431f, w * 0.250f, h * 0.514f)
                lineTo(w * 0.268f, h * 0.792f)
                lineTo(w * 0.089f, h * 0.806f)
                close()
            },
            color = WarmParchment
        )
        drawLine(ChristmasRed, Offset(w * 0.089f, h * 0.514f), Offset(w * 0.250f, h * 0.514f), 3.dp.toPx())
        drawLine(InteriorSurface, Offset(w * 0.089f, h * 0.597f), Offset(w * 0.259f, h * 0.597f), 2.5.dp.toPx())
        drawLine(GoldAccent, Offset(w * 0.089f, h * 0.681f), Offset(w * 0.259f, h * 0.681f), 2.5.dp.toPx())
        // Fringe tassels
        listOf(0.107f, 0.143f, 0.179f, 0.214f, 0.250f).forEach { fx ->
            drawLine(WarmParchment, Offset(w * fx, h * 0.80f), Offset(w * fx, h * 0.845f), 1.6.dp.toPx(), StrokeCap.Round)
        }

        // Rotated evergreen throw pillow with 8-point gold star
        rotate(-8f, pivot = Offset(w * 0.42f, h * 0.486f)) {
            drawRoundRect(
                color = InteriorSurface,
                topLeft = Offset(w * 0.304f, h * 0.403f),
                size = Size(w * 0.232f, h * 0.167f),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            drawRoundRect(
                color = GoldAccent,
                topLeft = Offset(w * 0.304f, h * 0.403f),
                size = Size(w * 0.232f, h * 0.167f),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                style = Stroke(1.dp.toPx())
            )
            drawEightPointStar(Offset(w * 0.42f, h * 0.486f), 8.dp.toPx(), GoldAccent)
        }
    }
}

/**
 * Left hearth props: glowing brass Christmas lantern, stacked firewood basket with growth rings,
 * red poinsettia in gold pot, stacked emerald & crimson gifts, and iron poker tool stand.
 */
@Composable
fun LeftHearthProps(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.height(104.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.spacedBy((-4).dp)
    ) {
        // Brass lantern sitting on top of firewood basket
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(modifier = Modifier.size(width = 28.dp, height = 38.dp)) {
                val w = size.width
                val h = size.height
                drawArc(GoldAccent, 180f, 180f, false, Offset(w * 0.36f, h * 0.05f), Size(w * 0.28f, h * 0.16f), style = Stroke(1.5.dp.toPx()))
                drawPath(Path().apply { moveTo(w * 0.21f, h * 0.32f); lineTo(w * 0.50f, h * 0.16f); lineTo(w * 0.79f, h * 0.32f); close() }, InteriorSurface)
                drawPath(Path().apply { moveTo(w * 0.21f, h * 0.32f); lineTo(w * 0.50f, h * 0.16f); lineTo(w * 0.79f, h * 0.32f); close() }, GoldAccent, style = Stroke(1.dp.toPx()))
                drawRoundRect(DarkGround, Offset(w * 0.25f, h * 0.32f), Size(w * 0.50f, h * 0.53f), CornerRadius(2f, 2f))
                drawRoundRect(GoldAccent, Offset(w * 0.25f, h * 0.32f), Size(w * 0.50f, h * 0.53f), CornerRadius(2f, 2f), style = Stroke(1.2.dp.toPx()))
                drawCircle(
                    brush = Brush.radialGradient(
                        listOf(FireGlow.copy(alpha = 0.65f), Color.Transparent),
                        center = Offset(w * 0.50f, h * 0.58f),
                        radius = w * 0.35f
                    ),
                    radius = w * 0.35f,
                    center = Offset(w * 0.50f, h * 0.58f)
                )
                drawPath(
                    Path().apply {
                        moveTo(w * 0.50f, h * 0.45f)
                        quadraticTo(w * 0.60f, h * 0.56f, w * 0.50f, h * 0.66f)
                        quadraticTo(w * 0.40f, h * 0.56f, w * 0.50f, h * 0.45f)
                        close()
                    },
                    color = FireGlow
                )
                drawRoundRect(GoldAccent, Offset(w * 0.18f, h * 0.84f), Size(w * 0.64f, h * 0.11f), CornerRadius(2f, 2f))
            }
            // Firewood basket
            Canvas(modifier = Modifier.offset(y = (-4).dp).size(width = 56.dp, height = 48.dp)) {
                val w = size.width
                val h = size.height
                val logs = listOf(
                    Triple(0.31f, 0.46f, 0.125f) to Color(0xFF5A3721),
                    Triple(0.53f, 0.43f, 0.125f) to WoodLight,
                    Triple(0.72f, 0.48f, 0.11f) to Color(0xFF5A3721),
                    Triple(0.41f, 0.625f, 0.125f) to WoodWarm,
                    Triple(0.625f, 0.64f, 0.125f) to Color(0xFF5A3721)
                )
                logs.forEach { (spec, col) ->
                    val c = Offset(w * spec.first, h * spec.second)
                    val r = w * spec.third
                    drawCircle(col, r, c)
                    drawCircle(Color(0xFF351E10), r, c, style = Stroke(2.dp.toPx()))
                    drawCircle(Color(0xFF9B6844).copy(alpha = 0.65f), r * 0.5f, c, style = Stroke(0.9.dp.toPx()))
                }
                val basket = Path().apply {
                    moveTo(w * 0.125f, h * 0.61f)
                    lineTo(w * 0.875f, h * 0.61f)
                    lineTo(w * 0.78f, h * 0.93f)
                    lineTo(w * 0.22f, h * 0.93f)
                    close()
                }
                drawPath(basket, WoodMid)
                drawPath(basket, OnGold, style = Stroke(2.dp.toPx()))
            }
        }

        // Red poinsettia in gold pot + left hearth gifts
        Canvas(modifier = Modifier.size(width = 40.dp, height = 48.dp)) {
            val w = size.width
            val h = size.height
            // Poinsettia petals
            drawPath(
                Path().apply {
                    moveTo(w * 0.27f, h * 0.44f); lineTo(w * 0.14f, h * 0.33f); lineTo(w * 0.32f, h * 0.37f)
                    lineTo(w * 0.36f, h * 0.22f); lineTo(w * 0.41f, h * 0.37f); lineTo(w * 0.59f, h * 0.33f)
                    lineTo(w * 0.45f, h * 0.44f); lineTo(w * 0.54f, h * 0.52f); lineTo(w * 0.36f, h * 0.48f)
                    lineTo(w * 0.18f, h * 0.52f); close()
                },
                color = EmberRed
            )
            drawCircle(FireGlow, 2.dp.toPx(), Offset(w * 0.36f, h * 0.41f))
            // Gold pot
            drawPath(
                Path().apply { moveTo(w * 0.23f, h * 0.52f); lineTo(w * 0.50f, h * 0.52f); lineTo(w * 0.45f, h * 0.70f); lineTo(w * 0.27f, h * 0.70f); close() },
                color = GoldAccent
            )
            // Emerald gift
            drawRoundRect(InteriorSurface, Offset(w * 0.09f, h * 0.67f), Size(w * 0.59f, h * 0.33f), CornerRadius(2f, 2f))
            drawRoundRect(GoldAccent, Offset(w * 0.09f, h * 0.67f), Size(w * 0.59f, h * 0.33f), CornerRadius(2f, 2f), style = Stroke(0.9.dp.toPx()))
            drawRect(GoldAccent, Offset(w * 0.34f, h * 0.67f), Size(w * 0.09f, h * 0.33f))
            drawRect(GoldAccent, Offset(w * 0.09f, h * 0.80f), Size(w * 0.59f, h * 0.065f))
            // Crimson gift
            drawRoundRect(ChristmasRed, Offset(w * 0.55f, h * 0.52f), Size(w * 0.41f, h * 0.48f), CornerRadius(2f, 2f))
            drawRect(WarmParchment, Offset(w * 0.70f, h * 0.52f), Size(w * 0.08f, h * 0.48f))
            drawRect(WarmParchment, Offset(w * 0.55f, h * 0.72f), Size(w * 0.41f, h * 0.065f))
        }

        // Iron poker & fireplace tool stand
        Canvas(modifier = Modifier.size(width = 20.dp, height = 64.dp)) {
            val w = size.width
            val h = size.height
            drawOval(DarkGround, Offset(w * 0.17f, h * 0.92f), Size(w * 0.66f, h * 0.065f))
            drawOval(SurfaceHigh, Offset(w * 0.17f, h * 0.92f), Size(w * 0.66f, h * 0.065f), style = Stroke(1.dp.toPx()))
            drawLine(InteriorSurface, Offset(w * 0.50f, h * 0.12f), Offset(w * 0.50f, h * 0.95f), 2.dp.toPx())
            drawCircle(GoldAccent, 2.5.dp.toPx(), Offset(w * 0.50f, h * 0.10f))
            drawLine(Color(0xFF6B7B73), Offset(w * 0.29f, h * 0.19f), Offset(w * 0.71f, h * 0.19f), 1.5.dp.toPx())
            drawLine(SurfaceLow, Offset(w * 0.33f, h * 0.19f), Offset(w * 0.33f, h * 0.88f), 1.5.dp.toPx())
            drawLine(SurfaceLow, Offset(w * 0.67f, h * 0.19f), Offset(w * 0.67f, h * 0.88f), 1.5.dp.toPx())
        }
    }
}

/**
 * Tall realistic foreground Christmas tree with jagged spruce silhouette, firelight-rimmed
 * organic boughs, feathery needle sprays, frost highlights, 3D gold tinsel swags,
 * glowing 5-point Gold Star, glossy ornaments with specular shine, candy canes,
 * 16 alternating twinkling fairy lights, and stacked wrapped gifts with ribbon bows.
 */
@Composable
fun ChristmasTree(
    garlandsEnabled: Boolean,
    twinklePhase: Float,
    modifier: Modifier = Modifier
) {
    val oddPulse = 0.55f + 0.45f * twinklePhase
    val evenPulse = 0.55f + 0.45f * (1f - twinklePhase)

    Canvas(modifier = modifier.size(width = 180.dp, height = 456.dp)) {
        val w = size.width
        val h = size.height

        // Trunk
        drawRect(WoodMid, Offset(w * 0.678f, h * 0.86f), Size(w * 0.10f, h * 0.08f))

        // Deep shadowed inner foliage silhouette
        drawPath(
            Path().apply {
                moveTo(w * 0.733f, h * 0.075f)
                lineTo(w * 0.667f, h * 0.132f); lineTo(w * 0.600f, h * 0.145f)
                lineTo(w * 0.633f, h * 0.171f); lineTo(w * 0.533f, h * 0.202f)
                lineTo(w * 0.589f, h * 0.228f); lineTo(w * 0.456f, h * 0.276f)
                lineTo(w * 0.522f, h * 0.303f); lineTo(w * 0.378f, h * 0.360f)
                lineTo(w * 0.456f, h * 0.386f); lineTo(w * 0.300f, h * 0.452f)
                lineTo(w * 0.389f, h * 0.482f); lineTo(w * 0.222f, h * 0.561f)
                lineTo(w * 0.322f, h * 0.592f); lineTo(w * 0.156f, h * 0.684f)
                lineTo(w * 0.256f, h * 0.715f); lineTo(w * 0.100f, h * 0.825f)
                lineTo(w * 0.211f, h * 0.846f); lineTo(w * 0.089f, h * 0.886f)
                quadraticTo(w * 0.556f, h * 0.921f, w * 0.989f, h * 0.882f)
                lineTo(w * 0.989f, h * 0.189f)
                lineTo(w * 0.900f, h * 0.162f); lineTo(w * 0.933f, h * 0.136f)
                lineTo(w * 0.811f, h * 0.118f); close()
            },
            color = Color(0xFF0D1D15)
        )

        // Firelight left-to-right bough gradient
        val boughBrush = Brush.horizontalGradient(
            colors = listOf(Color(0xFF2D5E43), Color(0xFF1A3A29), Color(0xFF0E2017)),
            startX = w * 0.08f,
            endX = w
        )

        // 5 organically curved layered spruce tiers
        val tiers = listOf(
            // (apexY, midLeftX, midLeftY, skirtLeftX, skirtY, rightTopX, rightTopY)
            listOf(0.733f, 0.079f, 0.556f, 0.180f, 0.478f, 0.246f, 0.967f, 0.246f, 0.800f, 0.127f),
            listOf(0.733f, 0.180f, 0.400f, 0.325f, 0.322f, 0.390f, 0.978f, 0.399f, 0.800f, 0.202f),
            listOf(0.733f, 0.298f, 0.300f, 0.478f, 0.222f, 0.553f, 0.978f, 0.557f, 0.811f, 0.325f),
            listOf(0.733f, 0.430f, 0.211f, 0.645f, 0.133f, 0.728f, 0.978f, 0.732f, 0.811f, 0.456f),
            listOf(0.733f, 0.579f, 0.122f, 0.829f, 0.067f, 0.899f, 0.989f, 0.895f, 0.822f, 0.601f)
        )
        tiers.forEach { t ->
            drawPath(
                Path().apply {
                    moveTo(w * t[0], h * t[1])
                    quadraticTo(w * (t[2] + 0.08f), h * ((t[1] + t[3]) * 0.5f), w * t[2], h * t[3])
                    lineTo(w * (t[2] + 0.065f), h * (t[3] - 0.004f))
                    quadraticTo(w * (t[4] + 0.04f), h * ((t[3] + t[5]) * 0.5f), w * t[4], h * t[5])
                    lineTo(w * (t[4] + 0.15f), h * (t[5] - 0.012f))
                    lineTo(w * 0.62f, h * (t[5] + 0.008f))
                    lineTo(w * 0.78f, h * (t[5] - 0.006f))
                    lineTo(w * t[6], h * t[7])
                    quadraticTo(w * 0.94f, h * ((t[7] + t[9]) * 0.5f), w * t[8], h * t[9])
                    close()
                },
                brush = boughBrush
            )
        }

        // Dense feathery pine-needle sprays
        val needleColor = Color(0xFF33694B)
        val sprays = listOf(
            Offset(0.733f, 0.092f) to Offset(0.678f, 0.127f), Offset(0.733f, 0.092f) to Offset(0.789f, 0.127f),
            Offset(0.656f, 0.136f) to Offset(0.578f, 0.175f), Offset(0.733f, 0.140f) to Offset(0.711f, 0.184f),
            Offset(0.578f, 0.193f) to Offset(0.489f, 0.241f), Offset(0.678f, 0.193f) to Offset(0.633f, 0.246f),
            Offset(0.778f, 0.193f) to Offset(0.822f, 0.246f), Offset(0.878f, 0.197f) to Offset(0.956f, 0.241f),
            Offset(0.622f, 0.237f) to Offset(0.478f, 0.307f), Offset(0.711f, 0.241f) to Offset(0.633f, 0.320f),
            Offset(0.811f, 0.246f) to Offset(0.867f, 0.316f), Offset(0.467f, 0.316f) to Offset(0.344f, 0.382f),
            Offset(0.589f, 0.320f) to Offset(0.511f, 0.390f), Offset(0.711f, 0.325f) to Offset(0.689f, 0.395f),
            Offset(0.567f, 0.377f) to Offset(0.378f, 0.461f), Offset(0.678f, 0.382f) to Offset(0.567f, 0.474f),
            Offset(0.800f, 0.382f) to Offset(0.867f, 0.469f), Offset(0.400f, 0.465f) to Offset(0.244f, 0.544f),
            Offset(0.544f, 0.474f) to Offset(0.444f, 0.553f), Offset(0.689f, 0.474f) to Offset(0.667f, 0.553f),
            Offset(0.522f, 0.518f) to Offset(0.289f, 0.618f), Offset(0.656f, 0.526f) to Offset(0.522f, 0.636f),
            Offset(0.800f, 0.526f) to Offset(0.878f, 0.632f), Offset(0.322f, 0.627f) to Offset(0.156f, 0.719f),
            Offset(0.489f, 0.640f) to Offset(0.378f, 0.728f), Offset(0.656f, 0.640f) to Offset(0.633f, 0.728f),
            Offset(0.467f, 0.684f) to Offset(0.200f, 0.798f), Offset(0.622f, 0.697f) to Offset(0.456f, 0.820f),
            Offset(0.789f, 0.697f) to Offset(0.889f, 0.816f), Offset(0.244f, 0.807f) to Offset(0.089f, 0.890f),
            Offset(0.433f, 0.820f) to Offset(0.322f, 0.899f), Offset(0.622f, 0.825f) to Offset(0.578f, 0.899f)
        )
        sprays.forEach { (a, b) ->
            drawLine(needleColor, Offset(w * a.x, h * a.y), Offset(w * b.x, h * b.y), 2.5.dp.toPx(), StrokeCap.Round)
        }

        // Warm firelight rim highlights on left boughs + light frost tips
        val fireRim = listOf(
            Offset(0.567f, 0.175f) to Offset(0.522f, 0.197f),
            Offset(0.411f, 0.320f) to Offset(0.356f, 0.346f),
            Offset(0.311f, 0.474f) to Offset(0.256f, 0.500f),
            Offset(0.222f, 0.640f) to Offset(0.167f, 0.671f),
            Offset(0.133f, 0.825f) to Offset(0.089f, 0.855f)
        )
        fireRim.forEach { (a, b) ->
            drawLine(FireGlow.copy(alpha = 0.38f), Offset(w * a.x, h * a.y), Offset(w * b.x, h * b.y), 1.4.dp.toPx(), StrokeCap.Round)
        }
        val frostTips = listOf(
            Offset(0.489f, 0.241f) to Offset(0.533f, 0.224f),
            Offset(0.333f, 0.386f) to Offset(0.389f, 0.364f),
            Offset(0.233f, 0.548f) to Offset(0.300f, 0.522f),
            Offset(0.144f, 0.724f) to Offset(0.211f, 0.697f),
            Offset(0.078f, 0.890f) to Offset(0.156f, 0.864f)
        )
        frostTips.forEach { (a, b) ->
            drawLine(OnSurfaceVariant.copy(alpha = 0.45f), Offset(w * a.x, h * a.y), Offset(w * b.x, h * b.y), 1.2.dp.toPx(), StrokeCap.Round)
        }

        // 5 organic dashed gold tinsel swags
        listOf(
            Triple(0.533f, 0.224f, 0.944f) to 0.228f,
            Triple(0.411f, 0.368f, 0.967f) to 0.377f,
            Triple(0.300f, 0.526f, 0.978f) to 0.535f,
            Triple(0.200f, 0.697f, 0.978f) to 0.702f,
            Triple(0.122f, 0.860f, 0.978f) to 0.860f
        ).forEachIndexed { idx, (xSpec, rightY) ->
            drawPath(
                Path().apply {
                    moveTo(w * xSpec.first, h * xSpec.second)
                    quadraticTo(w * ((xSpec.first + xSpec.third) * 0.5f), h * (xSpec.second + 0.068f), w * xSpec.third, h * rightY)
                },
                color = GoldAccent.copy(alpha = 0.92f),
                style = Stroke(
                    width = (2.2f + idx * 0.2f).dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(3.5.dp.toPx(), 2.dp.toPx()), 0f)
                )
            )
        }

        // Glowing 5-point Gold Star topper
        drawCircle(
            brush = Brush.radialGradient(
                listOf(FireGlow.copy(alpha = 0.68f), Color.Transparent),
                center = Offset(w * 0.733f, h * 0.061f),
                radius = 22.dp.toPx()
            ),
            radius = 22.dp.toPx(),
            center = Offset(w * 0.733f, h * 0.061f)
        )
        drawFivePointStar(
            center = Offset(w * 0.733f, h * 0.061f),
            outerRadius = 19.dp.toPx(),
            innerRadius = 8.dp.toPx(),
            color = FireGlow
        )

        // 14 glossy ornaments with specular highlights
        val ornaments = listOf(
            Triple(0.633f, 0.206f, ChristmasRed to 5.dp.toPx()),
            Triple(0.844f, 0.215f, GoldAccent to 4.5.dp.toPx()),
            Triple(0.533f, 0.346f, GoldAccent to 5.5.dp.toPx()),
            Triple(0.789f, 0.333f, ChristmasRed to 5.dp.toPx()),
            Triple(0.911f, 0.373f, WarmParchment to 4.5.dp.toPx()),
            Triple(0.433f, 0.491f, ChristmasRed to 6.dp.toPx()),
            Triple(0.689f, 0.474f, GoldAccent to 5.5.dp.toPx()),
            Triple(0.878f, 0.513f, ChristmasRed to 5.5.dp.toPx()),
            Triple(0.344f, 0.658f, GoldAccent to 6.5.dp.toPx()),
            Triple(0.611f, 0.640f, ChristmasRed to 6.dp.toPx()),
            Triple(0.856f, 0.675f, GoldAccent to 6.dp.toPx()),
            Triple(0.256f, 0.825f, ChristmasRed to 7.dp.toPx()),
            Triple(0.533f, 0.807f, WarmParchment to 6.5.dp.toPx()),
            Triple(0.800f, 0.833f, ChristmasRed to 6.5.dp.toPx())
        )
        ornaments.forEach { (fx, fy, pair) ->
            val c = Offset(w * fx, h * fy)
            drawCircle(pair.first, pair.second, c)
            drawCircle(WarmParchment.copy(alpha = 0.72f), pair.second * 0.28f, Offset(c.x - pair.second * 0.30f, c.y - pair.second * 0.30f))
        }

        // 3 Candy canes
        listOf(
            Triple(0.744f, 0.254f, WarmParchment),
            Triple(0.500f, 0.579f, EmberRed),
            Triple(0.400f, 0.754f, WarmParchment)
        ).forEach { (fx, fy, col) ->
            val cx = w * fx
            val cy = h * fy
            drawLine(col, Offset(cx, cy), Offset(cx, cy + 14.dp.toPx()), 2.5.dp.toPx(), StrokeCap.Round)
            drawArc(col, 180f, 180f, false, Offset(cx, cy - 4.dp.toPx()), Size(6.dp.toPx(), 8.dp.toPx()), style = Stroke(2.5.dp.toPx(), cap = StrokeCap.Round))
        }

        // 16 alternating twinkling warm tree fairy lights with soft halos
        val master = if (garlandsEnabled) 1f else 0.14f
        val lights = listOf(
            Offset(0.700f, 0.154f), Offset(0.800f, 0.180f),
            Offset(0.511f, 0.298f), Offset(0.711f, 0.285f), Offset(0.889f, 0.320f),
            Offset(0.389f, 0.443f), Offset(0.600f, 0.425f), Offset(0.811f, 0.452f),
            Offset(0.300f, 0.596f), Offset(0.544f, 0.579f), Offset(0.789f, 0.605f), Offset(0.933f, 0.632f),
            Offset(0.211f, 0.768f), Offset(0.467f, 0.750f), Offset(0.733f, 0.772f), Offset(0.922f, 0.789f)
        )
        lights.forEachIndexed { idx, frac ->
            val pos = Offset(w * frac.x, h * frac.y)
            val pulse = if (idx % 2 == 0) oddPulse else evenPulse
            val alpha = master * pulse
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(FireGlow.copy(alpha = 0.85f * alpha), Color.Transparent),
                    center = pos,
                    radius = 9.dp.toPx()
                ),
                radius = 9.dp.toPx(),
                center = pos
            )
            drawCircle(FireGlow.copy(alpha = alpha), 3.dp.toPx(), pos)
        }

        // Foreground wrapped gifts under tree (with ribbon bows + stacked cream gift!)
        // Left emerald gift
        drawRoundRect(InteriorSurface, Offset(w * 0.156f, h * 0.917f), Size(w * 0.200f, h * 0.061f), CornerRadius(2.dp.toPx(), 2.dp.toPx()))
        drawRoundRect(GoldAccent, Offset(w * 0.156f, h * 0.917f), Size(w * 0.200f, h * 0.061f), CornerRadius(2.dp.toPx(), 2.dp.toPx()), style = Stroke(1.dp.toPx()))
        drawRect(GoldAccent, Offset(w * 0.244f, h * 0.917f), Size(w * 0.025f, h * 0.061f))
        drawRect(GoldAccent, Offset(w * 0.156f, h * 0.943f), Size(w * 0.200f, h * 0.009f))
        drawLine(GoldAccent, Offset(w * 0.256f, h * 0.917f), Offset(w * 0.228f, h * 0.904f), 1.6.dp.toPx(), StrokeCap.Round)
        drawLine(GoldAccent, Offset(w * 0.256f, h * 0.917f), Offset(w * 0.284f, h * 0.904f), 1.6.dp.toPx(), StrokeCap.Round)

        // Center crimson gift
        drawRoundRect(ChristmasRed, Offset(w * 0.378f, h * 0.895f), Size(w * 0.222f, h * 0.083f), CornerRadius(2.dp.toPx(), 2.dp.toPx()))
        drawRect(GoldAccent, Offset(w * 0.478f, h * 0.895f), Size(w * 0.028f, h * 0.083f))
        drawRect(GoldAccent, Offset(w * 0.378f, h * 0.930f), Size(w * 0.222f, h * 0.011f))
        drawLine(FireGlow, Offset(w * 0.489f, h * 0.895f), Offset(w * 0.456f, h * 0.880f), 1.8.dp.toPx(), StrokeCap.Round)
        drawLine(FireGlow, Offset(w * 0.489f, h * 0.895f), Offset(w * 0.522f, h * 0.880f), 1.8.dp.toPx(), StrokeCap.Round)

        // Right tall gold gift + stacked cream gift on top
        drawRoundRect(GoldAccent, Offset(w * 0.622f, h * 0.877f), Size(w * 0.256f, h * 0.101f), CornerRadius(2.dp.toPx(), 2.dp.toPx()))
        drawRect(ChristmasRed, Offset(w * 0.733f, h * 0.877f), Size(w * 0.031f, h * 0.101f))
        drawRect(ChristmasRed, Offset(w * 0.622f, h * 0.921f), Size(w * 0.256f, h * 0.012f))
        drawRoundRect(WarmParchment, Offset(w * 0.667f, h * 0.838f), Size(w * 0.167f, h * 0.039f), CornerRadius(2.dp.toPx(), 2.dp.toPx()))
        drawRect(ChristmasRed, Offset(w * 0.739f, h * 0.838f), Size(w * 0.022f, h * 0.039f))
        drawLine(ChristmasRed, Offset(w * 0.750f, h * 0.838f), Offset(w * 0.717f, h * 0.825f), 1.5.dp.toPx(), StrokeCap.Round)
        drawLine(ChristmasRed, Offset(w * 0.750f, h * 0.838f), Offset(w * 0.783f, h * 0.825f), 1.5.dp.toPx(), StrokeCap.Round)
    }
}

private fun DrawScope.drawEightPointStar(center: Offset, outerR: Float, color: Color) {
    val innerR = outerR * 0.36f
    val path = Path()
    for (i in 0 until 8) {
        val r = if (i % 2 == 0) outerR else innerR
        val angle = -PI / 2.0 + i * (PI / 4.0)
        val x = center.x + (r * cos(angle)).toFloat()
        val y = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, color = color)
}
