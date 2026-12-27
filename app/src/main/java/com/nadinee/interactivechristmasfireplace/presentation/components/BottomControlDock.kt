package com.nadinee.interactivechristmasfireplace.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.nadinee.interactivechristmasfireplace.ui.theme.FireGlow
import com.nadinee.interactivechristmasfireplace.ui.theme.GoldAccent
import com.nadinee.interactivechristmasfireplace.ui.theme.InteriorSurface
import com.nadinee.interactivechristmasfireplace.ui.theme.OnSurfaceVariant
import com.nadinee.interactivechristmasfireplace.ui.theme.PrimaryContainer
import com.nadinee.interactivechristmasfireplace.ui.theme.SurfaceHigh
import com.nadinee.interactivechristmasfireplace.ui.theme.WarmParchment

@Composable
fun BottomControlDock(
    soundOn: Boolean,
    snowOn: Boolean,
    onOpenSettings: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleSnow: () -> Unit,
    onCycleLighting: () -> Unit,
    onEnterFullscreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(InteriorSurface.copy(alpha = 0.90f))
            .border(1.dp, SurfaceHigh, RoundedCornerShape(24.dp))
            .padding(horizontal = 8.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        DockButton(
            icon = Icons.Rounded.Tune,
            label = "Settings",
            iconTint = GoldAccent,
            active = false,
            onClick = onOpenSettings,
            modifier = Modifier.weight(1f)
        )
        DockButton(
            icon = if (soundOn) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
            label = "Sound",
            iconTint = if (soundOn) GoldAccent else OnSurfaceVariant,
            active = soundOn,
            onClick = onToggleSound,
            modifier = Modifier.weight(1f)
        )
        DockButton(
            icon = Icons.Rounded.AcUnit,
            label = "Snow",
            iconTint = if (snowOn) GoldAccent else OnSurfaceVariant,
            active = snowOn,
            onClick = onToggleSnow,
            modifier = Modifier.weight(1f)
        )
        DockButton(
            icon = Icons.Rounded.LightMode,
            label = "Lighting",
            iconTint = FireGlow,
            active = false,
            onClick = onCycleLighting,
            modifier = Modifier.weight(1f)
        )
        DockButton(
            icon = Icons.Rounded.Fullscreen,
            label = "Fullscreen",
            iconTint = WarmParchment,
            active = false,
            onClick = onEnterFullscreen,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun DockButton(
    icon: ImageVector,
    label: String,
    iconTint: Color,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (active) PrimaryContainer.copy(alpha = 0.55f) else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = if (active) WarmParchment else OnSurfaceVariant,
            maxLines = 1
        )
    }
}
