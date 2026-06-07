package com.example.placartruco.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.placartruco.data.ThemeMode

private val LightColors = lightColorScheme(
    primary = FeltGreen,
    onPrimary = CreamBackground,
    primaryContainer = FeltGreenLight,
    onPrimaryContainer = CreamBackground,
    secondary = GoldAccentDark,
    onSecondary = CreamBackground,
    secondaryContainer = GoldAccent,
    onSecondaryContainer = FeltGreen,
    background = CreamBackground,
    onBackground = FeltGreen,
    surface = CreamBackground,
    onSurface = FeltGreen,
    surfaceVariant = Color(0xFFE8E2D6),
    onSurfaceVariant = FeltGreenLight,
    outline = Color(0xFFB7C4BC),
)

private val DarkColors = darkColorScheme(
    primary = PlayerOneDark,
    onPrimary = DarkSurface,
    primaryContainer = FeltGreen,
    onPrimaryContainer = CreamBackground,
    secondary = GoldAccent,
    onSecondary = DarkSurface,
    secondaryContainer = GoldAccentDark,
    onSecondaryContainer = CreamBackground,
    background = DarkSurface,
    onBackground = CreamBackground,
    surface = DarkSurface,
    onSurface = CreamBackground,
    surfaceVariant = DarkCard,
    onSurfaceVariant = Color(0xFFB7C4BC),
    outline = Color(0xFF3D5248),
)

@Composable
fun PlacarTrucoTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit,
) {
    val colorScheme = when (themeMode) {
        ThemeMode.LIGHT -> LightColors
        ThemeMode.DARK -> DarkColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
