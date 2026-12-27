package com.nadinee.interactivechristmasfireplace.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fireplace
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.domain.FireIntensity
import com.nadinee.interactivechristmasfireplace.domain.FireplacePreset
import com.nadinee.interactivechristmasfireplace.domain.FireplaceSettings
import com.nadinee.interactivechristmasfireplace.domain.FireplaceStyle
import com.nadinee.interactivechristmasfireplace.domain.LightingMode
import com.nadinee.interactivechristmasfireplace.domain.SettingsTab
import com.nadinee.interactivechristmasfireplace.domain.SnowLevel
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.OnGold
import com.nadinee.interactivechristmasfireplace.ui.theme.OnSurfaceVariant
import com.nadinee.interactivechristmasfireplace.ui.theme.OutlineMuted
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceLow
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    settings: FireplaceSettings,
    activeTab: SettingsTab,
    onSelectTab: (SettingsTab) -> Unit,
    onDismiss: () -> Unit,
    onApplyPreset: (FireplacePreset) -> Unit,
    onSelectStyle: (FireplaceStyle) -> Unit,
    onSelectIntensity: (FireIntensity) -> Unit,
    onFlameHeightChange: (Int) -> Unit,
    onEmberGlowChange: (Int) -> Unit,
    onFireBrightnessChange: (Int) -> Unit,
    onToggleSparks: () -> Unit,
    onSelectLighting: (LightingMode) -> Unit,
    onRoomBrightnessChange: (Int) -> Unit,
    onToggleGarlands: () -> Unit,
    onToggleCandleFlicker: () -> Unit,
    onSelectSnow: (SnowLevel) -> Unit,
    onToggleSound: () -> Unit,
    onVolumeChange: (Int) -> Unit,
    onToggleCrackle: () -> Unit,
    onToggleWind: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = InteriorSurface,
        contentColor = WarmParchment,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 6.dp)
                    .width(40.dp)
                    .height(4.dp)
                    .background(OutlineMuted, CircleShape)
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 560.dp)
                .padding(bottom = 24.dp)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Настройки камина",
                    style = MaterialTheme.typography.headlineMedium,
                    color = WarmParchment
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(36.dp)
                        .background(SurfaceHigh, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Закрыть настройки",
                        tint = WarmParchment,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            HorizontalDivider(color = SurfaceHigh)

            // Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TabChip(SettingsTab.PRESETS, Icons.Rounded.AutoAwesome, activeTab == SettingsTab.PRESETS, onSelectTab)
                TabChip(SettingsTab.FIRE, Icons.Rounded.LocalFireDepartment, activeTab == SettingsTab.FIRE, onSelectTab)
                TabChip(SettingsTab.STYLE, Icons.Rounded.Fireplace, activeTab == SettingsTab.STYLE, onSelectTab)
                TabChip(SettingsTab.ROOM, Icons.Rounded.LightMode, activeTab == SettingsTab.ROOM, onSelectTab)
                TabChip(SettingsTab.SOUND, Icons.Rounded.VolumeUp, activeTab == SettingsTab.SOUND, onSelectTab)
            }

            HorizontalDivider(color = SurfaceHigh)

            // Tab body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (activeTab) {
                    SettingsTab.PRESETS -> {
                        FireplacePreset.entries.forEach { preset ->
                            SelectableCard(
                                title = preset.title,
                                description = preset.description,
                                selected = settings.preset == preset,
                                onClick = { onApplyPreset(preset) }
                            )
                        }
                    }

                    SettingsTab.FIRE -> {
                        Text(
                            text = "Fire Intensity",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmParchment
                        )
                        SegmentedRow(
                            items = FireIntensity.entries,
                            selected = settings.intensity,
                            labelFor = { it.label },
                            onSelect = onSelectIntensity
                        )
                        LabeledSlider(
                            label = "Flame Height",
                            value = settings.flameHeight,
                            valueRange = 30f..100f,
                            onValueChange = onFlameHeightChange
                        )
                        LabeledSlider(
                            label = "Ember Glow",
                            value = settings.emberGlow,
                            valueRange = 10f..100f,
                            onValueChange = onEmberGlowChange
                        )
                        LabeledSlider(
                            label = "Fire Brightness",
                            value = settings.fireBrightness,
                            valueRange = 30f..100f,
                            onValueChange = onFireBrightnessChange
                        )
                        SettingSwitchRow(
                            label = "Sparks (Искры)",
                            checked = settings.sparksEnabled,
                            onToggle = onToggleSparks
                        )
                    }

                    SettingsTab.STYLE -> {
                        FireplaceStyle.entries.forEach { style ->
                            SelectableCard(
                                title = style.title,
                                description = style.description,
                                selected = settings.style == style,
                                onClick = { onSelectStyle(style) }
                            )
                        }
                    }

                    SettingsTab.ROOM -> {
                        Text(
                            text = "Освещение комнаты",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmParchment
                        )
                        val modes = LightingMode.entries
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                LightingChip(modes[0], settings.lighting == modes[0], onSelectLighting, Modifier.weight(1f))
                                LightingChip(modes[1], settings.lighting == modes[1], onSelectLighting, Modifier.weight(1f))
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                LightingChip(modes[2], settings.lighting == modes[2], onSelectLighting, Modifier.weight(1f))
                                LightingChip(modes[3], settings.lighting == modes[3], onSelectLighting, Modifier.weight(1f))
                            }
                            LightingChip(modes[4], settings.lighting == modes[4], onSelectLighting, Modifier.fillMaxWidth())
                        }
                        LabeledSlider(
                            label = "Общая яркость",
                            value = settings.roomBrightness,
                            valueRange = 20f..100f,
                            onValueChange = onRoomBrightnessChange
                        )
                        SettingSwitchRow(
                            label = "Гирлянды (Garlands)",
                            checked = settings.garlandsEnabled,
                            onToggle = onToggleGarlands
                        )
                        SettingSwitchRow(
                            label = "Мерцание свечей",
                            checked = settings.candleFlickerEnabled,
                            onToggle = onToggleCandleFlicker
                        )
                        Text(
                            text = "Снег за окном",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmParchment
                        )
                        SegmentedRow(
                            items = SnowLevel.entries,
                            selected = settings.snowLevel,
                            labelFor = { it.label },
                            onSelect = onSelectSnow
                        )
                    }

                    SettingsTab.SOUND -> {
                        SettingSwitchRow(
                            label = "Звук камина",
                            sublabel = "Треск дров и зимняя атмосфера",
                            checked = settings.soundOn,
                            onToggle = onToggleSound
                        )
                        LabeledSlider(
                            label = "Громкость",
                            value = settings.volume,
                            valueRange = 0f..100f,
                            onValueChange = onVolumeChange
                        )
                        HorizontalDivider(color = SurfaceHigh)
                        SettingSwitchRow(
                            label = "Потрескивание дров",
                            checked = settings.soundCrackle,
                            onToggle = onToggleCrackle
                        )
                        SettingSwitchRow(
                            label = "Лёгкий ветер за окном",
                            checked = settings.soundWind,
                            onToggle = onToggleWind
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabChip(
    tab: SettingsTab,
    icon: ImageVector,
    selected: Boolean,
    onClick: (SettingsTab) -> Unit
) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(if (selected) GoldAccent else SurfaceHigh)
            .clickable { onClick(tab) }
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) OnGold else OnSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = tab.label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) OnGold else OnSurfaceVariant
        )
    }
}

@Composable
private fun SelectableCard(
    title: String,
    description: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceLow)
            .border(1.dp, if (selected) GoldAccent else SurfaceHigh, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = WarmParchment)
            Text(text = description, style = MaterialTheme.typography.bodyMedium, color = OnSurfaceVariant)
        }
        if (selected) {
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = GoldAccent,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun <T> SegmentedRow(
    items: List<T>,
    selected: T,
    labelFor: (T) -> String,
    onSelect: (T) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CircleShape)
            .background(SurfaceLow)
            .border(1.dp, SurfaceHigh, CircleShape)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items.forEach { item ->
            val isSelected = item == selected
            Text(
                text = labelFor(item),
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) OnGold else OnSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(if (isSelected) GoldAccent else Color.Transparent)
                    .clickable { onSelect(item) }
                    .padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun LightingChip(
    mode: LightingMode,
    selected: Boolean,
    onSelect: (LightingMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) GoldAccent else SurfaceLow)
            .border(1.dp, if (selected) GoldAccent else SurfaceHigh, RoundedCornerShape(12.dp))
            .clickable { onSelect(mode) }
            .padding(vertical = 10.dp, horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = mode.label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) OnGold else WarmParchment,
            maxLines = 1
        )
    }
}

@Composable
private fun LabeledSlider(
    label: String,
    value: Int,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelLarge, color = WarmParchment)
            Text(
                text = "$value%",
                style = MaterialTheme.typography.bodySmall,
                color = GoldAccent
            )
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = valueRange,
            colors = SliderDefaults.colors(
                thumbColor = GoldAccent,
                activeTrackColor = GoldAccent,
                inactiveTrackColor = SurfaceLow
            )
        )
    }
}

@Composable
private fun SettingSwitchRow(
    label: String,
    checked: Boolean,
    onToggle: () -> Unit,
    sublabel: String? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = if (sublabel != null) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodyMedium,
                color = WarmParchment
            )
            if (sublabel != null) {
                Text(
                    text = sublabel,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OnSurfaceVariant
                )
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = { onToggle() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = OnGold,
                checkedTrackColor = GoldAccent,
                uncheckedThumbColor = OnSurfaceVariant,
                uncheckedTrackColor = SurfaceHigh
            )
        )
    }
}
