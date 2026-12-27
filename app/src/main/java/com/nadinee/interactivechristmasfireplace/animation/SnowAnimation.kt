package com.nadinee.interactivechristmasfireplace.animation

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import kotlin.math.sin
import kotlin.random.Random

private class SnowFlake(
    val plane: Int,
    var x: Float,
    var y: Float,
    val radius: Float,
    val vy: Float,
    val vx: Float,
    val alpha: Float
)

/**
 * 3-plane parallax snowfall particle engine designed to stay strictly clipped
 * inside the window bounds.
 */
@Composable
fun SnowAnimation(
    snowLevel: SnowLevel,
    modifier: Modifier = Modifier
) {
    val flakes = remember {
        List(75) { i ->
            val plane = i % 3
            SnowFlake(
                plane = plane,
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                radius = when (plane) {
                    0 -> 0.8f + Random.nextFloat() * 0.6f
                    1 -> 1.3f + Random.nextFloat() * 0.9f
                    else -> 1.9f + Random.nextFloat() * 1.2f
                },
                vy = (0.09f + Random.nextFloat() * 0.14f) * when (plane) {
                    0 -> 0.65f
                    1 -> 1.0f
                    else -> 1.45f
                },
                vx = (Random.nextFloat() - 0.5f) * 0.05f,
                alpha = when (plane) {
                    0 -> 0.35f
                    1 -> 0.65f
                    else -> 0.88f
                }
            )
        }
    }

    var frameTick by remember { mutableLongStateOf(0L) }

    LaunchedEffect(snowLevel) {
        if (snowLevel == SnowLevel.OFF) return@LaunchedEffect
        var lastNanos = 0L
        while (true) {
            withFrameNanos { nanos ->
                if (lastNanos != 0L) {
                    val dt = ((nanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                    val speed = snowLevel.speedMultiplier
                    for (i in 0 until snowLevel.flakeCount) {
                        val f = flakes[i]
                        f.y += f.vy * speed * dt
                        f.x += (f.vx + sin(f.y * 8f + f.plane) * 0.03f) * dt
                        if (f.y > 1.03f) {
                            f.y = -0.03f
                            f.x = Random.nextFloat()
                        }
                        if (f.x > 1f) f.x = 0f
                        if (f.x < 0f) f.x = 1f
                    }
                    frameTick++
                }
                lastNanos = nanos
            }
        }
    }

    Canvas(modifier = modifier) {
        if (snowLevel == SnowLevel.OFF || frameTick < 0L) return@Canvas
        val w = size.width
        val h = size.height
        for (i in 0 until snowLevel.flakeCount) {
            val f = flakes[i]
            drawCircle(
                color = WarmParchment.copy(alpha = f.alpha),
                radius = f.radius.dp.toPx() * 0.72f,
                center = Offset(f.x * w, f.y * h)
            )
        }
    }
}
