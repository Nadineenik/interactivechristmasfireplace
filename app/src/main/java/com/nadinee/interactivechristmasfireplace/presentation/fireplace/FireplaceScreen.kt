package com.nadinee.interactivechristmasfireplace.presentation.fireplace

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.nadinee.interactivechristmasfireplace.audio.HearthAudioEngine
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import com.nadinee.interactivechristmasfireplace.presentation.components.BottomControlDock
import com.nadinee.interactivechristmasfireplace.presentation.components.ChristmasTree
import com.nadinee.interactivechristmasfireplace.presentation.components.EvergreenWreath
import com.nadinee.interactivechristmasfireplace.presentation.components.FireplaceMantel
import com.nadinee.interactivechristmasfireplace.presentation.components.FireplaceSurround
import com.nadinee.interactivechristmasfireplace.presentation.components.FramedPaintings
import com.nadinee.interactivechristmasfireplace.presentation.components.HearthRug
import com.nadinee.interactivechristmasfireplace.presentation.components.RoomBackground
import com.nadinee.interactivechristmasfireplace.presentation.components.WindowScene
import com.nadinee.interactivechristmasfireplace.presentation.components.WingbackArmchair
import com.nadinee.interactivechristmasfireplace.presentation.settings.SettingsSheet
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment
import kotlin.math.roundToInt

@Composable
fun FireplaceScreen(
    viewModel: FireplaceViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val settings = state.settings

    // Procedural WebAudio-equivalent fire synthesizer
    val audioEngine = remember { HearthAudioEngine() }
    LaunchedEffect(
        settings.soundOn,
        settings.volume,
        settings.soundCrackle,
        settings.soundWind
    ) {
        audioEngine.updateParameters(
            enabled = settings.soundOn,
            volumePercent = settings.volume,
            crackle = settings.soundCrackle,
            wind = settings.soundWind
        )
    }
    DisposableEffect(Unit) {
        onDispose { audioEngine.release() }
    }

    // System bars handling for Fullscreen screensaver mode
    val view = LocalView.current
    LaunchedEffect(state.isFullscreen) {
        val window = (view.context as? Activity)?.window ?: return@LaunchedEffect
        val controller = WindowCompat.getInsetsController(window, view)
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        if (state.isFullscreen) {
            controller.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            controller.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    // Subtle drag parallax offset
    var parallaxX by remember { mutableFloatStateOf(0f) }
    var parallaxY by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        parallaxX = 0f
                        parallaxY = 0f
                    },
                    onDragCancel = {
                        parallaxX = 0f
                        parallaxY = 0f
                    }
                ) { _, dragAmount ->
                    parallaxX = (parallaxX + dragAmount.x * 0.14f).coerceIn(-18f, 18f)
                    parallaxY = (parallaxY + dragAmount.y * 0.10f).coerceIn(-10f, 10f)
                }
            }
    ) {
        // Background room architecture, lighting & dust motes
        RoomBackground(
            lighting = settings.lighting,
            roomBrightnessPercent = settings.roomBrightness,
            fireBrightnessPercent = settings.fireBrightness
        )

        // Window with blue hour sky, clipped snow & evergreen garland
        WindowScene(
            snowLevel = settings.snowLevel,
            garlandsEnabled = settings.garlandsEnabled,
            onCycleSnow = viewModel::cycleSnow,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 80.dp)
                .offset { IntOffset((parallaxX * 0.45f).roundToInt(), (parallaxY * 0.45f).roundToInt()) }
        )

        // Framed winter paintings above mantel
        FramedPaintings(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 290.dp)
                .offset { IntOffset((parallaxX * 0.45f).roundToInt(), (parallaxY * 0.45f).roundToInt()) }
        )

        // Festive evergreen wreath centered above mantel
        EvergreenWreath(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 376.dp)
                .offset { IntOffset((parallaxX * 0.50f).roundToInt(), (parallaxY * 0.50f).roundToInt()) }
        )

        // Festive hearth rug
        HearthRug(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 62.dp)
                .offset { IntOffset((parallaxX * 0.90f).roundToInt(), (parallaxY * 0.60f).roundToInt()) }
        )

        // Centerpiece Fireplace (mantel + garland + stockings + surround + firebox)
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 86.dp)
                .offset { IntOffset((parallaxX * 0.75f).roundToInt(), (parallaxY * 0.65f).roundToInt()) },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FireplaceMantel(
                settings = settings,
                onToggleCandle = viewModel::toggleCandle,
                onToggleGarlands = viewModel::toggleGarlands
            )
            FireplaceSurround(
                settings = settings,
                sparkBurstEvent = state.sparkBurstEvent,
                onTapFire = { viewModel.triggerSparkBurst(count = 18, fromLogs = false) },
                onTapLogs = { viewModel.triggerSparkBurst(count = 14, fromLogs = true) }
            )
        }

        // Left foreground wingback armchair
        WingbackArmchair(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-32).dp, y = (-52).dp)
                .offset { IntOffset((parallaxX * 1.05f).roundToInt(), (parallaxY * 0.75f).roundToInt()) }
        )

        // Right foreground Christmas tree with lights & gifts
        ChristmasTree(
            garlandsEnabled = settings.garlandsEnabled,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 8.dp, y = (-68).dp)
                .offset { IntOffset((parallaxX * 1.05f).roundToInt(), (parallaxY * 0.75f).roundToInt()) }
        )

        // Top compact header (hidden in fullscreen)
        if (!state.isFullscreen) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(SurfaceLow.copy(alpha = 0.85f), Color.Transparent)
                        )
                    )
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "DAY 27 • COZY HEARTH",
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldAccent
                    )
                    Text(
                        text = settings.preset.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = WarmParchment
                    )
                }
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(InteriorSurface.copy(alpha = 0.90f))
                        .border(1.dp, SurfaceHigh, CircleShape)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalFireDepartment,
                        contentDescription = null,
                        tint = FireGlow,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = settings.intensity.label,
                        style = MaterialTheme.typography.bodySmall,
                        color = WarmParchment
                    )
                }
            }
        }

        // Fullscreen exit pill (visible only in fullscreen)
        if (state.isFullscreen) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .statusBarsPadding()
                    .padding(16.dp)
                    .clip(CircleShape)
                    .background(InteriorSurface.copy(alpha = 0.85f))
                    .border(1.dp, SurfaceHigh, CircleShape)
                    .clickable { viewModel.setFullscreen(false) }
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.FullscreenExit,
                    contentDescription = "Выйти из полноэкранного режима",
                    tint = WarmParchment,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Выйти",
                    style = MaterialTheme.typography.labelLarge,
                    color = WarmParchment
                )
            }
        }

        // Bottom control dock (hidden in fullscreen)
        if (!state.isFullscreen) {
            BottomControlDock(
                soundOn = settings.soundOn,
                snowOn = settings.snowLevel != SnowLevel.OFF,
                onOpenSettings = viewModel::openSettings,
                onToggleSound = viewModel::toggleSound,
                onToggleSnow = viewModel::toggleSnow,
                onCycleLighting = viewModel::cycleLighting,
                onEnterFullscreen = { viewModel.setFullscreen(true) },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
            )
        }

        // Settings Bottom Sheet
        if (state.isSettingsOpen) {
            SettingsSheet(
                settings = settings,
                activeTab = state.activeTab,
                onSelectTab = viewModel::selectTab,
                onDismiss = viewModel::closeSettings,
                onApplyPreset = viewModel::applyPreset,
                onSelectStyle = viewModel::setStyle,
                onSelectIntensity = viewModel::setIntensity,
                onFlameHeightChange = viewModel::setFlameHeight,
                onEmberGlowChange = viewModel::setEmberGlow,
                onFireBrightnessChange = viewModel::setFireBrightness,
                onToggleSparks = viewModel::toggleSparks,
                onSelectLighting = viewModel::setLighting,
                onRoomBrightnessChange = viewModel::setRoomBrightness,
                onToggleGarlands = viewModel::toggleGarlands,
                onToggleCandleFlicker = viewModel::toggleCandleFlicker,
                onSelectSnow = viewModel::setSnowLevel,
                onToggleSound = viewModel::toggleSound,
                onVolumeChange = viewModel::setVolume,
                onToggleCrackle = viewModel::toggleCrackle,
                onToggleWind = viewModel::toggleWind
            )
        }
    }
}
