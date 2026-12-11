package com.jesus.wuwacompanion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val WuWaColors = darkColorScheme(
    primary = Cyan,
    onPrimary = Night,
    primaryContainer = CyanDim,
    onPrimaryContainer = TextPrimary,
    secondary = Gold,
    onSecondary = Night,
    tertiary = Violet,
    background = Night,
    onBackground = TextPrimary,
    surface = NightSurface,
    onSurface = TextPrimary,
    surfaceVariant = NightSurfaceHigh,
    onSurfaceVariant = TextSecondary,
    surfaceContainer = NightSurface,
    surfaceContainerHigh = NightSurfaceHigh,
    outline = NightOutline,
    error = ErrorRed,
)

private val WuWaShapes = Shapes(
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(18.dp),
)

/** Tema único de la app: siempre oscuro. */
@Composable
fun WuWaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WuWaColors,
        typography = WuWaTypography,
        shapes = WuWaShapes,
        content = content,
    )
}
