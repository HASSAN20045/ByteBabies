package com.bytebabies.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = BrightPink,
    onPrimary = Color.White,
    secondary = AquaMint,
    onSecondary = DeepNavy,
    tertiary = Lavender,
    background = Color(0xFFFDF9FF),
    onBackground = DeepNavy,
    surface = Color.White,
    onSurface = DeepNavy,
    surfaceVariant = Color(0xFFF3EDF8)
)

private val DarkColors = darkColorScheme(
    primary = Sunshine,
    onPrimary = DeepNavy,
    secondary = AquaMint,
    onSecondary = Color(0xFF0A192F),
    tertiary = Lavender,
    background = Color(0xFF0A192F),
    onBackground = Color(0xFFEAE6FF),
    surface = Color(0xFF13213B),
    onSurface = Color(0xFFEAE6FF),
    surfaceVariant = Color(0xFF1F2D4A)
)

@Composable
fun ByteBabiesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
