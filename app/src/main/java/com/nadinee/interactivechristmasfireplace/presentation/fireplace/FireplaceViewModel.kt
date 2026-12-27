package com.nadinee.interactivechristmasfireplace.presentation.fireplace

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nadinee.interactivechristmasfireplace.data.SettingsRepository
import com.nadinee.interactivechristmasfireplace.domain.FireIntensity
import com.nadinee.interactivechristmasfireplace.domain.FireplacePreset
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.FireplaceStyle
import com.nadinee.interactivechristmasfireplace.domain.LightingMode
import com.nadinee.interactivechristmasfireplace.domain.SettingsTab
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FireplaceViewModel(
    private val repository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FireplaceState())
    val uiState: StateFlow<FireplaceState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val loaded = repository.settingsFlow.first()
            _uiState.update { it.copy(settings = loaded) }
        }
    }

    private fun updateSettings(transform: (FireplaceSettings) -> FireplaceSettings) {
        val next = transform(_uiState.value.settings)
        _uiState.update { it.copy(settings = next) }
        viewModelScope.launch {
            repository.saveSettings(next)
        }
    }

    fun openSettings() {
        _uiState.update { it.copy(isSettingsOpen = true) }
    }

    fun closeSettings() {
        _uiState.update { it.copy(isSettingsOpen = false) }
    }

    fun selectTab(tab: SettingsTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun setFullscreen(fullscreen: Boolean) {
        _uiState.update {
            it.copy(
                isFullscreen = fullscreen,
                isSettingsOpen = if (fullscreen) false else it.isSettingsOpen
            )
        }
    }

    fun applyPreset(preset: FireplacePreset) = updateSettings { preset.applyTo(it) }

    fun setStyle(style: FireplaceStyle) = updateSettings { it.copy(style = style) }

    fun setIntensity(intensity: FireIntensity) = updateSettings { it.copy(intensity = intensity) }

    fun setFlameHeight(value: Int) = updateSettings {
        it.copy(flameHeight = value.coerceIn(30, 100))
    }

    fun setEmberGlow(value: Int) = updateSettings {
        it.copy(emberGlow = value.coerceIn(10, 100))
    }

    fun setFireBrightness(value: Int) = updateSettings {
        it.copy(fireBrightness = value.coerceIn(30, 100))
    }

    fun toggleSparks() = updateSettings { it.copy(sparksEnabled = !it.sparksEnabled) }

    fun setLighting(mode: LightingMode) = updateSettings { it.copy(lighting = mode) }

    fun cycleLighting() = updateSettings { it.copy(lighting = it.lighting.next()) }

    fun setRoomBrightness(value: Int) = updateSettings {
        it.copy(roomBrightness = value.coerceIn(20, 100))
    }

    fun toggleGarlands() = updateSettings { it.copy(garlandsEnabled = !it.garlandsEnabled) }

    fun toggleCandleFlicker() = updateSettings {
        it.copy(candleFlickerEnabled = !it.candleFlickerEnabled)
    }

    fun toggleCandle(index: Int) = updateSettings { it.toggleCandle(index) }

    fun setSnowLevel(level: SnowLevel) = updateSettings { it.copy(snowLevel = level) }

    fun toggleSnow() = updateSettings {
        it.copy(snowLevel = if (it.snowLevel == SnowLevel.OFF) SnowLevel.MEDIUM else SnowLevel.OFF)
    }

    fun cycleSnow() = updateSettings { it.copy(snowLevel = it.snowLevel.next()) }

    fun toggleSound() = updateSettings { it.copy(soundOn = !it.soundOn) }

    fun setVolume(value: Int) = updateSettings { it.copy(volume = value.coerceIn(0, 100)) }

    fun toggleCrackle() = updateSettings { it.copy(soundCrackle = !it.soundCrackle) }

    fun toggleWind() = updateSettings { it.copy(soundWind = !it.soundWind) }

    fun triggerSparkBurst(count: Int, fromLogs: Boolean = false) {
        _uiState.update { state ->
            state.copy(
                sparkBurstEvent = SparkBurstEvent(
                    id = state.sparkBurstEvent.id + 1L,
                    count = count,
                    fromLogs = fromLogs
                )
            )
        }
    }

    companion object {
        fun factory(repository: SettingsRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return FireplaceViewModel(repository) as T
                }
            }
    }
}
