package com.nadinee.interactivechristmasfireplace.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class SettingsRepository(
    private val dataStore: DataStore<Preferences>
) {
    val settingsFlow: Flow<FireplaceSettings> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs -> FireplacePreferences.fromPreferences(prefs) }

    suspend fun saveSettings(settings: FireplaceSettings) {
        dataStore.edit { prefs ->
            prefs[FireplacePreferences.PRESET] = settings.preset.name
            prefs[FireplacePreferences.STYLE] = settings.style.name
            prefs[FireplacePreferences.INTENSITY] = settings.intensity.name
            prefs[FireplacePreferences.FLAME_HEIGHT] = settings.flameHeight
            prefs[FireplacePreferences.EMBER_GLOW] = settings.emberGlow
            prefs[FireplacePreferences.FIRE_BRIGHTNESS] = settings.fireBrightness
            prefs[FireplacePreferences.SPARKS_ENABLED] = settings.sparksEnabled
            prefs[FireplacePreferences.LIGHTING] = settings.lighting.name
            prefs[FireplacePreferences.ROOM_BRIGHTNESS] = settings.roomBrightness
            prefs[FireplacePreferences.GARLANDS_ENABLED] = settings.garlandsEnabled
            prefs[FireplacePreferences.CANDLE_FLICKER] = settings.candleFlickerEnabled
            prefs[FireplacePreferences.CANDLE_0_LIT] = settings.candle0Lit
            prefs[FireplacePreferences.CANDLE_1_LIT] = settings.candle1Lit
            prefs[FireplacePreferences.CANDLE_2_LIT] = settings.candle2Lit
            prefs[FireplacePreferences.SNOW_LEVEL] = settings.snowLevel.name
            prefs[FireplacePreferences.SOUND_ON] = settings.soundOn
            prefs[FireplacePreferences.VOLUME] = settings.volume
            prefs[FireplacePreferences.SOUND_CRACKLE] = settings.soundCrackle
            prefs[FireplacePreferences.SOUND_WIND] = settings.soundWind
        }
    }
}
