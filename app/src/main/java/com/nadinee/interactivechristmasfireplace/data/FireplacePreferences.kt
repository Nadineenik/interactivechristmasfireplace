package com.nadinee.interactivechristmasfireplace.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.nadinee.interactivechristmasfireplace.domain.FireIntensity
import com.nadinee.interactivechristmasfireplace.domain.FireplacePreset
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.FireplaceStyle
import com.nadinee.interactivechristmasfireplace.domain.LightingMode
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel

val Context.fireplaceDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "cozy_hearth_settings"
)

object FireplacePreferences {
    val PRESET = stringPreferencesKey("preset")
    val STYLE = stringPreferencesKey("style")
    val INTENSITY = stringPreferencesKey("intensity")
    val FLAME_HEIGHT = intPreferencesKey("flame_height")
    val EMBER_GLOW = intPreferencesKey("ember_glow")
    val FIRE_BRIGHTNESS = intPreferencesKey("fire_brightness")
    val SPARKS_ENABLED = booleanPreferencesKey("sparks_enabled")
    val LIGHTING = stringPreferencesKey("lighting")
    val ROOM_BRIGHTNESS = intPreferencesKey("room_brightness")
    val GARLANDS_ENABLED = booleanPreferencesKey("garlands_enabled")
    val CANDLE_FLICKER = booleanPreferencesKey("candle_flicker")
    val CANDLE_0_LIT = booleanPreferencesKey("candle_0_lit")
    val CANDLE_1_LIT = booleanPreferencesKey("candle_1_lit")
    val CANDLE_2_LIT = booleanPreferencesKey("candle_2_lit")
    val SNOW_LEVEL = stringPreferencesKey("snow_level")
    val SOUND_ON = booleanPreferencesKey("sound_on")
    val VOLUME = intPreferencesKey("volume")
    val SOUND_CRACKLE = booleanPreferencesKey("sound_crackle")
    val SOUND_WIND = booleanPreferencesKey("sound_wind")

    fun fromPreferences(prefs: Preferences): FireplaceSettings {
        val defaults = FireplaceSettings()
        return FireplaceSettings(
            preset = prefs[PRESET]?.let { safeValueOf(it, defaults.preset) } ?: defaults.preset,
            style = prefs[STYLE]?.let { safeValueOf(it, defaults.style) } ?: defaults.style,
            intensity = prefs[INTENSITY]?.let { safeValueOf(it, defaults.intensity) }
                ?: defaults.intensity,
            flameHeight = prefs[FLAME_HEIGHT] ?: defaults.flameHeight,
            emberGlow = prefs[EMBER_GLOW] ?: defaults.emberGlow,
            fireBrightness = prefs[FIRE_BRIGHTNESS] ?: defaults.fireBrightness,
            sparksEnabled = prefs[SPARKS_ENABLED] ?: defaults.sparksEnabled,
            lighting = prefs[LIGHTING]?.let { safeValueOf(it, defaults.lighting) }
                ?: defaults.lighting,
            roomBrightness = prefs[ROOM_BRIGHTNESS] ?: defaults.roomBrightness,
            garlandsEnabled = prefs[GARLANDS_ENABLED] ?: defaults.garlandsEnabled,
            candleFlickerEnabled = prefs[CANDLE_FLICKER] ?: defaults.candleFlickerEnabled,
            candle0Lit = prefs[CANDLE_0_LIT] ?: defaults.candle0Lit,
            candle1Lit = prefs[CANDLE_1_LIT] ?: defaults.candle1Lit,
            candle2Lit = prefs[CANDLE_2_LIT] ?: defaults.candle2Lit,
            snowLevel = prefs[SNOW_LEVEL]?.let { safeValueOf(it, defaults.snowLevel) }
                ?: defaults.snowLevel,
            // Do not auto-start sound on fresh app launch per spec
            soundOn = false,
            volume = prefs[VOLUME] ?: defaults.volume,
            soundCrackle = prefs[SOUND_CRACKLE] ?: defaults.soundCrackle,
            soundWind = prefs[SOUND_WIND] ?: defaults.soundWind
        )
    }

    private inline fun <reified T : Enum<T>> safeValueOf(name: String, fallback: T): T =
        try {
            enumValueOf<T>(name)
        } catch (_: IllegalArgumentException) {
            fallback
        }
}
