package com.nadinee.interactivechristmasfireplace.presentation.fireplace

import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.SettingsTab

data class SparkBurstEvent(
    val id: Long = 0L,
    val count: Int = 0,
    val fromLogs: Boolean = false
)

data class FireplaceState(
    val settings: FireplaceSettings = FireplaceSettings(),
    val isSettingsOpen: Boolean = false,
    val activeTab: SettingsTab = SettingsTab.PRESETS,
    val isFullscreen: Boolean = false,
    val sparkBurstEvent: SparkBurstEvent = SparkBurstEvent()
)
