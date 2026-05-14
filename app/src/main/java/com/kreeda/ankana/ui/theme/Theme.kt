package com.kreeda.ankana.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = OrangePrimary,
    onPrimary = OnOrange,
    primaryContainer = OrangeContainer,
    onPrimaryContainer = Color(0xFF3D1600),
    secondary = TealSecondary,
    onSecondary = OnTeal,
    secondaryContainer = TealContainer,
    onSecondaryContainer = Color(0xFF001F24),
    surface = SurfaceLight,
    onSurface = Color(0xFF1C1C1E),
    background = SurfaceLight,
    onBackground = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFFE8E8E3),
    onSurfaceVariant = Color(0xFF46464A)
)

private val DarkColorScheme = darkColorScheme(
    primary = OrangeContainer,
    onPrimary = Color(0xFF3D1600),
    secondary = TealContainer,
    onSecondary = Color(0xFF001F24),
    surface = Color(0xFF1C1C1E),
    background = Color(0xFF121212)
)

@Composable
fun KreedaAnkanaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
