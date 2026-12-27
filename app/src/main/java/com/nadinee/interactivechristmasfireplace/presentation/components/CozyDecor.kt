package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.ui.theme.ChristmasRed
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.PineBright
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDark
import com.nadinee.interactivechristmasfireplace.ui.theme.PineDeep
import com.nadinee.interactivechristmasfireplace.ui.theme.PineMid
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import com.nadinee.interactivechristmasfireplace.ui.theme.WoodMid

@Composable
fun FramedPaintings(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.width(224.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Painting 1: Winter Chalet
        Box(
            modifier = Modifier
                .size(width = 96.dp, height = 64.dp)
                .background(SurfaceLow, RoundedCornerShape(4.dp))
                .border(3.dp, GoldAccent.copy(alpha = 0.8f), RoundedCornerShape(4.dp))
                .padding(2.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                drawRect(Brush.verticalGradient(listOf(Color(0xFF0E2233), Color(0xFF223B48))))
                drawPath(Path().apply { moveTo(0f, h * 0.75f); lineTo(w * 0.29f, h * 0.33f); lineTo(w * 0.58f, h * 0.75f); close() }, Color(0xFF3B4A43))
                drawPath(Path().apply { moveTo(w * 0.37f, h * 0.75f); lineTo(w * 0.70f, h * 0.25f); lineTo(w, h * 0.75f); close() }, Color(0xFF2F3F38))
                drawRect(WoodMid, Offset(w * 0.46f, h * 0.61f), Size(w * 0.11f, h * 0.12f))
                drawRect(FireGlow, Offset(w * 0.49f, h * 0.64f), Size(w * 0.04f, h * 0.05f))
            }
        }

        // Painting 2: Snowy Pines
        Box(
            modifier = Modifier
                .size(width = 96.dp, height = 64.dp)
                .background(SurfaceLow, RoundedCornerShape(4.dp))
                .border(3.dp, GoldAccent.copy(alpha = 0.8f), RoundedCornerShape(4.dp))
                .padding(2.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                drawRect(Color(0xFF10253B))
                drawCircle(FireGlow.copy(alpha = 0.85f), w * 0.06f, Offset(w * 0.75f, h * 0.23f))
                drawPath(Path().apply { moveTo(w * 0.18f, h * 0.81f); lineTo(w * 0.29f, h * 0.35f); lineTo(w * 0.40f, h * 0.81f); close() }, PineDeep)
                drawPath(Path().apply { moveTo(w * 0.41f, h * 0.85f); lineTo(w * 0.53f, h * 0.27f); lineTo(w * 0.65f, h * 0.85f); close() }, PineMid)
                drawPath(Path().apply { moveTo(w * 0.63f, h * 0.81f); lineTo(w * 0.75f, h * 0.40f); lineTo(w * 0.87f, h * 0.81f); close() }, PineDark)
                drawCircle(FireGlow, 2.dp.toPx(), Offset(w * 0.53f, h * 0.25f))
            }
        }
    }
}

@Composable
fun EvergreenWreath(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(54.dp)) {
        val c = Offset(size.width / 2f, size.height / 2f)
        drawCircle(PineMid, radius = size.minDimension * 0.32f, center = c, style = Stroke(9.dp.toPx()))
        drawCircle(PineBright, radius = size.minDimension * 0.32f, center = c, style = Stroke(4.dp.toPx()))
        drawCircle(ChristmasRed, 2.5.dp.toPx(), Offset(size.width * 0.28f, size.height * 0.32f))
        drawCircle(ChristmasRed, 2.5.dp.toPx(), Offset(size.width * 0.72f, size.height * 0.32f))
        drawCircle(GoldAccent, 2.5.dp.toPx(), Offset(size.width * 0.25f, size.height * 0.60f))
        drawCircle(GoldAccent, 2.5.dp.toPx(), Offset(size.width * 0.75f, size.height * 0.60f))
        drawCircle(ChristmasRed, 2.5.dp.toPx(), Offset(size.width * 0.50f, size.height * 0.82f))
        drawCircle(GoldAccent, 3.dp.toPx(), Offset(size.width * 0.50f, size.height * 0.19f))
    }
}

@Composable
fun HearthRug(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(336.dp)
            .height(64.dp)
            .background(ChristmasRed.copy(alpha = 0.90f), RoundedCornerShape(10.dp))
            .border(2.dp, GoldAccent.copy(alpha = 0.75f), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(48.dp)
                .border(1.dp, FireGlow.copy(alpha = 0.55f), RoundedCornerShape(6.dp))
        )
    }
}

@Composable
fun WingbackArmchair(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(width = 160.dp, height = 210.dp)) {
        val w = size.width
        val h = size.height
        // Backrest
        drawPath(
            Path().apply {
                moveTo(w * 0.11f, h * 0.17f)
                quadraticTo(w * 0.11f, h * 0.06f, w * 0.59f, h * 0.12f)
                lineTo(w * 0.68f, h * 0.57f)
                lineTo(w * 0.12f, h * 0.61f)
                close()
            },
            color = Color(0xFF6E251A)
        )
        drawPath(
            Path().apply {
                moveTo(w * 0.16f, h * 0.20f)
                quadraticTo(w * 0.18f, h * 0.12f, w * 0.54f, h * 0.16f)
                lineTo(w * 0.61f, h * 0.54f)
                lineTo(w * 0.18f, h * 0.57f)
                close()
            },
            color = ChristmasRed
        )
        // Seat cushion & base
        drawRoundRect(Color(0xFF9C4032), Offset(w * 0.14f, h * 0.54f), Size(w * 0.64f, h * 0.20f), CornerRadius(10.dp.toPx(), 10.dp.toPx()))
        drawRect(Color(0xFF6E251A), Offset(w * 0.12f, h * 0.72f), Size(w * 0.65f, h * 0.15f))
        // Wooden legs
        drawRect(WoodMid, Offset(w * 0.18f, h * 0.87f), Size(w * 0.06f, h * 0.11f))
        drawRect(Color(0xFF291800), Offset(w * 0.68f, h * 0.87f), Size(w * 0.06f, h * 0.11f))
        // Knit throw blanket
        drawRoundRect(WarmParchment, Offset(w * 0.07f, h * 0.42f), Size(w * 0.19f, h * 0.36f), CornerRadius(6.dp.toPx(), 6.dp.toPx()))
        drawLine(ChristmasRed, Offset(w * 0.07f, h * 0.52f), Offset(w * 0.26f, h * 0.52f), 3.dp.toPx())
        drawLine(InteriorSurface, Offset(w * 0.07f, h * 0.60f), Offset(w * 0.26f, h * 0.60f), 2.5.dp.toPx())
        drawLine(GoldAccent, Offset(w * 0.07f, h * 0.68f), Offset(w * 0.26f, h * 0.68f), 2.5.dp.toPx())
        // Throw pillow
        drawRoundRect(InteriorSurface, Offset(w * 0.30f, h * 0.41f), Size(w * 0.24f, h * 0.17f), CornerRadius(6.dp.toPx(), 6.dp.toPx()))
        drawCircle(GoldAccent, 3.dp.toPx(), Offset(w * 0.42f, h * 0.495f))
    }
}

@Composable
fun ChristmasTree(
    garlandsEnabled: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(width = 168.dp, height = 410.dp)) {
        val w = size.width
        val h = size.height

        // Trunk
        drawRect(WoodMid, Offset(w * 0.66f, h * 0.86f), Size(w * 0.11f, h * 0.08f))

        // Layered spruce boughs
        val layers = listOf(
            Triple(0.08f, 0.24f, 0.44f),
            Triple(0.18f, 0.39f, 0.58f),
            Triple(0.30f, 0.55f, 0.72f),
            Triple(0.44f, 0.72f, 0.86f),
            Triple(0.58f, 0.89f, 0.98f)
        )
        layers.forEach { (topY, botY, spread) ->
            drawPath(
                Path().apply {
                    moveTo(w * 0.72f, h * topY)
                    lineTo(w * (0.72f - spread), h * botY)
                    lineTo(w, h * botY)
                    close()
                },
                color = PineMid
            )
            drawPath(
                Path().apply {
                    moveTo(w * 0.72f, h * (topY + 0.02f))
                    lineTo(w * (0.72f - spread * 0.92f), h * (botY - 0.01f))
                    lineTo(w * 0.72f, h * (botY - 0.01f))
                    close()
                },
                color = PineBright.copy(alpha = 0.7f)
            )
        }

        // Gold tinsel swags
        listOf(0.24f, 0.39f, 0.55f, 0.72f, 0.87f).forEachIndexed { idx, yFrac ->
            val leftX = w * (0.52f - idx * 0.10f)
            drawPath(
                Path().apply {
                    moveTo(leftX, h * yFrac)
                    quadraticTo(w * 0.72f, h * (yFrac + 0.05f), w * 0.96f, h * yFrac)
                },
                color = GoldAccent.copy(alpha = 0.9f),
                style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Top star
        drawCircle(FireGlow.copy(alpha = 0.45f), 16.dp.toPx(), Offset(w * 0.72f, h * 0.06f))
        drawCircle(FireGlow, 6.dp.toPx(), Offset(w * 0.72f, h * 0.06f))

        // Ornaments
        val ornaments = listOf(
            Triple(0.62f, 0.21f, ChristmasRed),
            Triple(0.84f, 0.22f, GoldAccent),
            Triple(0.52f, 0.35f, GoldAccent),
            Triple(0.78f, 0.34f, ChristmasRed),
            Triple(0.42f, 0.50f, ChristmasRed),
            Triple(0.69f, 0.48f, GoldAccent),
            Triple(0.87f, 0.52f, ChristmasRed),
            Triple(0.34f, 0.66f, GoldAccent),
            Triple(0.61f, 0.64f, ChristmasRed),
            Triple(0.84f, 0.68f, GoldAccent),
            Triple(0.25f, 0.82f, ChristmasRed),
            Triple(0.54f, 0.80f, WarmParchment),
            Triple(0.80f, 0.83f, ChristmasRed)
        )
        ornaments.forEach { (fx, fy, col) ->
            drawCircle(col, 5.dp.toPx(), Offset(w * fx, h * fy))
            drawCircle(WarmParchment.copy(alpha = 0.6f), 1.4.dp.toPx(), Offset(w * fx - 2f, h * fy - 2f))
        }

        // Twinkling tree lights
        val bulbAlpha = if (garlandsEnabled) 1f else 0.14f
        val lights = listOf(
            Offset(w * 0.68f, h * 0.16f),
            Offset(w * 0.51f, h * 0.30f),
            Offset(w * 0.72f, h * 0.29f),
            Offset(w * 0.38f, h * 0.44f),
            Offset(w * 0.60f, h * 0.42f),
            Offset(w * 0.81f, h * 0.45f),
            Offset(w * 0.30f, h * 0.60f),
            Offset(w * 0.54f, h * 0.58f),
            Offset(w * 0.78f, h * 0.60f),
            Offset(w * 0.22f, h * 0.76f),
            Offset(w * 0.47f, h * 0.75f),
            Offset(w * 0.74f, h * 0.77f)
        )
        lights.forEach { pos ->
            drawCircle(FireGlow.copy(alpha = 0.26f * bulbAlpha), 8.dp.toPx(), pos)
            drawCircle(FireGlow.copy(alpha = bulbAlpha), 2.8.dp.toPx(), pos)
        }

        // Wrapped gifts under tree
        drawRoundRect(InteriorSurface, Offset(w * 0.14f, h * 0.90f), Size(w * 0.21f, h * 0.08f), CornerRadius(3f, 3f))
        drawRect(GoldAccent, Offset(w * 0.23f, h * 0.90f), Size(w * 0.03f, h * 0.08f))
        drawRoundRect(ChristmasRed, Offset(w * 0.38f, h * 0.88f), Size(w * 0.22f, h * 0.10f), CornerRadius(3f, 3f))
        drawRect(GoldAccent, Offset(w * 0.47f, h * 0.88f), Size(w * 0.03f, h * 0.10f))
        drawRoundRect(GoldAccent, Offset(w * 0.63f, h * 0.86f), Size(w * 0.26f, h * 0.12f), CornerRadius(3f, 3f))
        drawRect(ChristmasRed, Offset(w * 0.74f, h * 0.86f), Size(w * 0.035f, h * 0.12f))
    }
}
