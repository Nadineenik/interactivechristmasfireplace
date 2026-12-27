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
import com.nadinee.interactivechristmasfireplace.domain.FireIntensity
import com.nadinee.interactivechristmasfireplace.presentation.fireplace.SparkBurstEvent
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import kotlin.math.sin
import kotlin.random.Random

private class SparkParticle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var size: Float,
    var life: Float,
    var decay: Float
)

/**
 * Rising ember spark particle system supporting both ambient emission
 * and immediate tap bursts.
 */
@Composable
fun SparkAnimation(
    intensity: FireIntensity,
    sparksEnabled: Boolean,
    fireBrightnessPercent: Int,
    burstEvent: SparkBurstEvent,
    modifier: Modifier = Modifier
) {
    val sparks = remember { mutableListOf<SparkParticle>() }
    var frameTick by remember { mutableLongStateOf(0L) }

    // Burst sparks whenever user taps fire or logs
    LaunchedEffect(burstEvent.id) {
        if (burstEvent.count > 0) {
            val originY = if (burstEvent.fromLogs) 0.78f else 0.65f
            repeat(burstEvent.count) {
                sparks.add(
                    SparkParticle(
                        x = 0.50f + (Random.nextFloat() - 0.5f) * 0.36f,
                        y = originY + (Random.nextFloat() - 0.5f) * 0.08f,
                        vx = (Random.nextFloat() - 0.5f) * 0.14f,
                        vy = -(0.22f + Random.nextFloat() * 0.36f),
                        size = 1.6f + Random.nextFloat() * 2.2f,
                        life = 1.0f,
                        decay = 0.55f + Random.nextFloat() * 0.65f
                    )
                )
            }
        }
    }

    LaunchedEffect(intensity, sparksEnabled) {
        var lastNanos = 0L
        var elapsed = 0f
        while (true) {
            withFrameNanos { nanos ->
                if (lastNanos != 0L) {
                    val dt = ((nanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                    elapsed += dt

                    if (sparksEnabled && Random.nextFloat() < intensity.sparkSpawnRate) {
                        sparks.add(
                            SparkParticle(
                                x = 0.50f + (Random.nextFloat() - 0.5f) * 0.36f,
                                y = 0.79f + (Random.nextFloat() - 0.5f) * 0.06f,
                                vx = (Random.nextFloat() - 0.5f) * 0.08f,
                                vy = -(0.18f + Random.nextFloat() * 0.30f),
                                size = 1.2f + Random.nextFloat() * 2.0f,
                                life = 1.0f,
                                decay = 0.48f + Random.nextFloat() * 0.55f
                            )
                        )
                    }

                    val speed = intensity.speedMultiplier
                    for (i in sparks.lastIndex downTo 0) {
                        val s = sparks[i]
                        s.x += (s.vx + sin(elapsed * 4f + i) * 0.03f) * dt
                        s.y += s.vy * speed * dt
                        s.life -= s.decay * dt
                        if (s.life <= 0f || s.y < 0f) {
                            sparks.removeAt(i)
                        }
                    }
                    frameTick++
                }
                lastNanos = nanos
            }
        }
    }

    val brightAlpha = 0.55f + (fireBrightnessPercent / 100f) * 0.45f

    Canvas(modifier = modifier) {
        // Read frameTick so Canvas redraws smoothly every frame
        if (frameTick < 0L) return@Canvas
        val w = size.width
        val h = size.height
        sparks.forEach { s ->
            val color = if (s.life > 0.5f) FireGlow else GoldAccent
            drawCircle(
                color = color.copy(alpha = (s.life * brightAlpha).coerceIn(0f, 1f)),
                radius = s.size.dp.toPx() * 0.6f,
                center = Offset(s.x * w, s.y * h)
            )
        }
    }
}
