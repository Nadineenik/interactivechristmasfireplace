package com.nadinee.interactivechristmasfireplace.domain

enum class FireplaceStyle(val title: String, val description: String) {
    STONE("Classic Stone", "Классический каменный камин"),
    WOOD("Rustic Wood", "Деревянный загородный камин"),
    MARBLE("Elegant Marble", "Элегантный мраморный камин")
}

enum class FireIntensity(
    val label: String,
    val speedMultiplier: Float,
    val heightMultiplier: Float,
    val sparkSpawnRate: Float
) {
    LOW("Low", 0.72f, 0.75f, 0.12f),
    MEDIUM("Medium", 1.0f, 1.0f, 0.22f),
    HIGH("High", 1.45f, 1.16f, 0.38f)
}

enum class LightingMode(val label: String) {
    WARM_GLOW("Warm Glow"),
    BLUE_HOUR("Blue Hour"),
    CANDLELIGHT("Candlelight"),
    MIDNIGHT("Midnight"),
    CHRISTMAS_LIGHTS("Christmas Lights");

    fun next(): LightingMode {
        val values = entries
        return values[(ordinal + 1) % values.size]
    }
}

enum class SnowLevel(val label: String, val flakeCount: Int, val speedMultiplier: Float) {
    OFF("Off", 0, 0f),
    LIGHT("Light", 24, 0.75f),
    MEDIUM("Medium", 45, 1.0f),
    HEAVY("Heavy", 75, 1.55f);

    fun next(): SnowLevel {
        val values = entries
        return values[(ordinal + 1) % values.size]
    }
}

data class FireplaceSettings(
    val preset: FireplacePreset = FireplacePreset.CHRISTMAS_EVE,
    val style: FireplaceStyle = FireplaceStyle.STONE,
    val intensity: FireIntensity = FireIntensity.MEDIUM,
    val flameHeight: Int = 70,
    val emberGlow: Int = 75,
    val fireBrightness: Int = 85,
    val sparksEnabled: Boolean = true,
    val lighting: LightingMode = LightingMode.WARM_GLOW,
    val roomBrightness: Int = 80,
    val garlandsEnabled: Boolean = true,
    val candleFlickerEnabled: Boolean = true,
    val candle0Lit: Boolean = true,
    val candle1Lit: Boolean = true,
    val candle2Lit: Boolean = true,
    val snowLevel: SnowLevel = SnowLevel.MEDIUM,
    val soundOn: Boolean = false,
    val volume: Int = 65,
    val soundCrackle: Boolean = true,
    val soundWind: Boolean = false
) {
    fun isCandleLit(index: Int): Boolean = when (index) {
        0 -> candle0Lit
        1 -> candle1Lit
        else -> candle2Lit
    }

    fun toggleCandle(index: Int): FireplaceSettings = when (index) {
        0 -> copy(candle0Lit = !candle0Lit)
        1 -> copy(candle1Lit = !candle1Lit)
        else -> copy(candle2Lit = !candle2Lit)
    }
}
