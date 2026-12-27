package com.nadinee.interactivechristmasfireplace.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CozyHearthColorScheme = darkColorScheme(
    primary = GoldAccent,
    onPrimary = OnGold,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = FireGlow,
    secondary = ChristmasRed,
    onSecondary = WarmParchment,
    secondaryContainer = ChristmasRedDark,
    onSecondaryContainer = WarmParchment,
    tertiary = FireGlow,
    onTertiary = OnGold,
    background = DarkGround,
    onBackground = WarmParchment,
    surface = DarkGround,
    onSurface = WarmParchment,
    surfaceVariant = InteriorSurface,
    onSurfaceVariant = OnSurfaceVariant,
    outline = OutlineMuted,
    outlineVariant = SurfaceHigh,
    error = EmberRed
)

@Composable
fun InteractiveChristmasFireplaceTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CozyHearthColorScheme,
        typography = HearthTypography,
        content = content
    )
}
