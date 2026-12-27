package com.nadinee.interactivechristmasfireplace.domain

enum class FireplacePreset(
    val title: String,
    val description: String,
    val applyTo: (FireplaceSettings) -> FireplaceSettings
) {
    CHRISTMAS_EVE(
        title = "Christmas Eve",
        description = "Гирлянды, снег за окном и яркий огонь",
        applyTo = { current ->
            current.copy(
                preset = CHRISTMAS_EVE,
                intensity = FireIntensity.HIGH,
                flameHeight = 82,
                emberGlow = 85,
                fireBrightness = 92,
                sparksEnabled = true,
                lighting = LightingMode.CHRISTMAS_LIGHTS,
                roomBrightness = 88,
                garlandsEnabled = true,
                candleFlickerEnabled = true,
                snowLevel = SnowLevel.MEDIUM
            )
        }
    ),
    WINTER_NIGHT(
        title = "Winter Night",
        description = "Тёмная комната, густой снег, мягкое пламя",
        applyTo = { current ->
            current.copy(
                preset = WINTER_NIGHT,
                intensity = FireIntensity.LOW,
                flameHeight = 52,
                emberGlow = 65,
                fireBrightness = 70,
                sparksEnabled = true,
                lighting = LightingMode.MIDNIGHT,
                roomBrightness = 45,
                garlandsEnabled = false,
                candleFlickerEnabled = true,
                snowLevel = SnowLevel.HEAVY
            )
        }
    ),
    COZY_CABIN(
        title = "Cozy Cabin",
        description = "Деревянный камин, яркий огонь и тёплый свет",
        applyTo = { current ->
            current.copy(
                preset = COZY_CABIN,
                style = FireplaceStyle.WOOD,
                intensity = FireIntensity.HIGH,
                flameHeight = 85,
                emberGlow = 90,
                fireBrightness = 95,
                sparksEnabled = true,
                lighting = LightingMode.WARM_GLOW,
                roomBrightness = 85,
                garlandsEnabled = true,
                candleFlickerEnabled = true,
                snowLevel = SnowLevel.LIGHT
            )
        }
    ),
    MIDNIGHT_FIREPLACE(
        title = "Midnight Fireplace",
        description = "Минимальное освещение, только огонь и свечи",
        applyTo = { current ->
            current.copy(
                preset = MIDNIGHT_FIREPLACE,
                intensity = FireIntensity.MEDIUM,
                flameHeight = 64,
                emberGlow = 80,
                fireBrightness = 78,
                sparksEnabled = true,
                lighting = LightingMode.CANDLELIGHT,
                roomBrightness = 38,
                garlandsEnabled = false,
                candleFlickerEnabled = true,
                snowLevel = SnowLevel.OFF
            )
        }
    )
}
