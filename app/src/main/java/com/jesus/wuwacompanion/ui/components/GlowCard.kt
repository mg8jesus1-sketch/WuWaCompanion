package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.NightOutline
import com.jesus.wuwacompanion.ui.theme.NightSurface
import com.jesus.wuwacompanion.ui.theme.NightSurfaceHigh
import com.jesus.wuwacompanion.ui.theme.TextPrimary

/**
 * Tarjeta translúcida con borde neón en degradado y un leve resplandor del color [accent].
 * El texto de dentro es claro por defecto.
 */
@Composable
fun GlowCard(
    modifier: Modifier = Modifier,
    accent: Color = Cyan,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = MaterialTheme.shapes.medium
    val border = BorderStroke(1.dp, Brush.linearGradient(listOf(accent.copy(alpha = 0.9f), NightOutline, accent.copy(alpha = 0.35f))))
    val colors = CardDefaults.cardColors(
        containerColor = NightSurfaceHigh.copy(alpha = 0.9f),
        contentColor = TextPrimary,
    )
    val glowModifier = modifier.shadow(10.dp, shape, ambientColor = accent.copy(alpha = 0.5f), spotColor = accent.copy(alpha = 0.5f))
    if (onClick != null) {
        Card(onClick = onClick, modifier = glowModifier, shape = shape, colors = colors, border = border, content = content)
    } else {
        Card(modifier = glowModifier, shape = shape, colors = colors, border = border, content = content)
    }
}

/** Degradado de fondo para tarjetas destacadas (contadores, cabeceras). */
fun neonFill(accent: Color): Brush = Brush.linearGradient(listOf(accent.copy(alpha = 0.25f), NightSurface.copy(alpha = 0.6f)))
