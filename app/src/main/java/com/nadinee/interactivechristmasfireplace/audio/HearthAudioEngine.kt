package com.nadinee.interactivechristmasfireplace.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.exp
import kotlin.random.Random

/**
 * Procedural WebAudio-equivalent synthesizer using Android AudioTrack.
 * Generates soft fire roar (low-pass brown noise), wood crackling pops,
 * and optional gentle winter wind without requiring external MP3 assets.
 */
class HearthAudioEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var audioJob: Job? = null
    private var track: AudioTrack? = null

    @Volatile private var volume: Float = 0.65f
    @Volatile private var crackleEnabled: Boolean = true
    @Volatile private var windEnabled: Boolean = false

    fun updateParameters(
        enabled: Boolean,
        volumePercent: Int,
        crackle: Boolean,
        wind: Boolean
    ) {
        volume = (volumePercent / 100f).coerceIn(0f, 1f)
        crackleEnabled = crackle
        windEnabled = wind

        if (enabled && audioJob == null) {
            start()
        } else if (!enabled && audioJob != null) {
            stop()
        }
    }

    private fun start() {
        val sampleRate = 22050
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(2048)

        val audioTrack = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(minBuf * 2)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()

        track = audioTrack
        audioTrack.play()

        audioJob = scope.launch {
            val buffer = ShortArray(1024)
            var brown = 0f
            var lowPass = 0f
            var windLp = 0f
            var windHp = 0f
            var crackleEnv = 0f
            var crackleDecay = 0.992f
            var windPhase = 0f

            while (isActive) {
                val vol = volume
                val doCrackle = crackleEnabled
                val doWind = windEnabled

                for (i in buffer.indices) {
                    val white = Random.nextFloat() * 2f - 1f
                    // Soft brown/pink fire rumble
                    brown = (brown + 0.04f * white) / 1.04f
                    lowPass += 0.085f * (brown * 2.2f - lowPass)
                    var sample = lowPass * 0.42f

                    // Optional crackling pops
                    if (doCrackle) {
                        if (crackleEnv < 0.002f && Random.nextFloat() < 0.00045f) {
                            crackleEnv = 0.25f + Random.nextFloat() * 0.55f
                            crackleDecay = exp(-1f / (sampleRate * (0.004f + Random.nextFloat() * 0.012f)))
                        }
                        if (crackleEnv >= 0.002f) {
                            sample += white * crackleEnv * 0.45f
                            crackleEnv *= crackleDecay
                        }
                    } else {
                        crackleEnv = 0f
                    }

                    // Optional gentle whistling window wind
                    if (doWind) {
                        windPhase += 0.00008f
                        val gust = 0.55f + 0.45f * kotlin.math.sin(windPhase)
                        windLp += 0.14f * (white - windLp)
                        windHp += 0.02f * (windLp - windHp)
                        sample += (windLp - windHp) * 0.22f * gust
                    }

                    val scaled = (sample * vol * Short.MAX_VALUE).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    buffer[i] = scaled.toShort()
                }

                try {
                    audioTrack.write(buffer, 0, buffer.size, AudioTrack.WRITE_BLOCKING)
                } catch (_: IllegalStateException) {
                    break
                }
            }
        }
    }

    private fun stop() {
        audioJob?.cancel()
        audioJob = null
        try {
            track?.pause()
            track?.flush()
            track?.release()
        } catch (_: IllegalStateException) {
            // Safe cleanup
        }
        track = null
    }

    fun release() {
        stop()
        scope.cancel()
    }
}
