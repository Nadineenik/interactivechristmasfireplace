package com.nadinee.interactivechristmasfireplace.presentation.fireplace

import android.app.Activity
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import com.nadinee.interactivechristmasfireplace.presentation.components.CeilingGarland
import com.nadinee.interactivechristmasfireplace.presentation.components.ChristmasTree
import com.nadinee.interactivechristmasfireplace.presentation.components.EvergreenWreath
import com.nadinee.interactivechristmasfireplace.presentation.components.FireplaceMantel
import com.nadinee.interactivechristmasfireplace.presentation.components.FireplaceSurround
import com.nadinee.interactivechristmasfireplace.presentation.components.FramedPaintings
import com.nadinee.interactivechristmasfireplace.presentation.components.HearthRug
import com.nadinee.interactivechristmasfireplace.presentation.components.LeftHearthProps
import com.nadinee.interactivechristmasfireplace.presentation.components.LeftWallSwag
import com.nadinee.interactivechristmasfireplace.presentation.components.MantelGarlandOverlay
import com.nadinee.interactivechristmasfireplace.presentation.components.RoomAtmosphereOverlay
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

    // Shared twinkling rhythm driving alternating odd/even bulbs across all garlands & tree
    val twinkleTransition = rememberInfiniteTransition(label = "twinkle")
    val twinklePhase by twinkleTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "twinklePhase"
    )

    // Procedural audio engine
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
        // 1. Background room architecture, wood grain, chimney breast & hearth glow
        RoomBackground(
            fireBrightnessPercent = settings.fireBrightness
        )

        // 2. Centered Blue Hour window with 5-point star, snow & lush evergreen garland
        WindowScene(
            snowLevel = settings.snowLevel,
            garlandsEnabled = settings.garlandsEnabled,
            twinklePhase = twinklePhase,
            onCycleSnow = viewModel::cycleSnow,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 80.dp)
                .offset { IntOffset((parallaxX * 0.45f).roundToInt(), (parallaxY * 0.45f).roundToInt()) }
        )

        // 3. Left wall festive evergreen swag with twin brass bells
        LeftWallSwag(
            garlandsEnabled = settings.garlandsEnabled,
            twinklePhase = twinklePhase,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 176.dp, start = 6.dp)
                .offset { IntOffset((parallaxX * 0.35f).roundToInt(), (parallaxY * 0.35f).roundToInt()) }
        )

        // 4. Framed winter paintings hung above fireplace
        FramedPaintings(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 284.dp)
                .offset { IntOffset((parallaxX * 0.45f).roundToInt(), (parallaxY * 0.45f).roundToInt()) }
        )

        // 5. Evergreen wreath centered above mantel
        EvergreenWreath(
            garlandsEnabled = settings.garlandsEnabled,
            twinklePhase = twinklePhase,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 380.dp)
                .offset { IntOffset((parallaxX * 0.50f).roundToInt(), (parallaxY * 0.50f).roundToInt()) }
        )

        // 6. Ceiling evergreen garland & fairy lights
        CeilingGarland(
            garlandsEnabled = settings.garlandsEnabled,
            twinklePhase = twinklePhase,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 48.dp)
                .offset { IntOffset((parallaxX * 1.15f).roundToInt(), (parallaxY * 0.75f).roundToInt()) }
        )

        // 7. Centerpiece Fireplace (flush mantel + surround + zero-gap garland/stockings overlay)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
                .offset { IntOffset((parallaxX * 0.75f).roundToInt(), (parallaxY * 0.65f).roundToInt()) },
            contentAlignment = Alignment.TopCenter
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                FireplaceMantel(
                    settings = settings,
                    onToggleCandle = viewModel::toggleCandle
                )
                FireplaceSurround(
                    settings = settings,
                    sparkBurstEvent = state.sparkBurstEvent,
                    onTapFire = { viewModel.triggerSparkBurst(count = 18, fromLogs = false) },
                    onTapLogs = { viewModel.triggerSparkBurst(count = 14, fromLogs = true) }
                )
            }
            MantelGarlandOverlay(
                garlandsEnabled = settings.garlandsEnabled,
                twinklePhase = twinklePhase,
                onToggleGarlands = viewModel::toggleGarlands,
                modifier = Modifier.padding(top = 82.dp)
            )
        }

        // 8. Woven hearth rug with fringe & hot cocoa tray
        HearthRug(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 54.dp)
                .offset { IntOffset((parallaxX * 0.90f).roundToInt(), (parallaxY * 0.60f).roundToInt()) }
        )

        // 9. Left hearth props: brass lantern, firewood basket, poinsettia, gifts & iron poker
        LeftHearthProps(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = 110.dp, y = (-64).dp)
                .offset { IntOffset((parallaxX * 0.95f).roundToInt(), (parallaxY * 0.70f).roundToInt()) }
        )

        // 10. Left foreground wingback armchair with throw blanket & star pillow
        WingbackArmchair(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-32).dp, y = (-46).dp)
                .offset { IntOffset((parallaxX * 1.05f).roundToInt(), (parallaxY * 0.75f).roundToInt()) }
        )

        // 11. Right foreground realistic Christmas tree with lights, candy canes & gifts
        ChristmasTree(
            garlandsEnabled = settings.garlandsEnabled,
            twinklePhase = twinklePhase,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 8.dp, y = (-64).dp)
                .offset { IntOffset((parallaxX * 1.05f).roundToInt(), (parallaxY * 0.75f).roundToInt()) }
        )

        // 12. Volumetric rays, warm firelight cone, floating bokeh dust motes & radial lighting vignette
        RoomAtmosphereOverlay(
            lighting = settings.lighting,
            roomBrightnessPercent = settings.roomBrightness,
            fireBrightnessPercent = settings.fireBrightness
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
