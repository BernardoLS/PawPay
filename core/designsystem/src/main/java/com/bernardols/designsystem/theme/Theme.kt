package com.bernardols.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = PawPrimary,
    onPrimary = Color.White,
    secondary = PawAccent,
    onSecondary = Color.White,
    background = PawBackground,
    surface = PawSurface,
    error = PawError,
    onBackground = PawTextPrimary,
    onSurface = PawTextPrimary
)
@Composable
fun PawPayTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = PawTypography,
        content = content
    )
}