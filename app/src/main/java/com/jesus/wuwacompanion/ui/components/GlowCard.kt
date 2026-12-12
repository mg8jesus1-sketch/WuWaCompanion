package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.NightOutline
import com.jesus.wuwacompanion.ui.theme.NightSurfaceHigh
import com.jesus.wuwacompanion.ui.theme.TextPrimary

/**
 * Tarjeta oscura con borde fino y sin resplandor.
 * [accent] se conserva en la firma para tintar un poco el borde con el color del elemento.
 */
@Composable
fun GlowCard(
    modifier: Modifier = Modifier,
    accent: Color = Cyan,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = MaterialTheme.shapes.medium
    val border = BorderStroke(1.dp, lerpBorder(accent))
    val colors = CardDefaults.cardColors(containerColor = NightSurfaceHigh, contentColor = TextPrimary)
    val elevation = CardDefaults.cardElevation(defaultElevation = 0.dp, pressedElevation = 0.dp)
    if (onClick != null) {
        Card(onClick = onClick, modifier = modifier, shape = shape, colors = colors, border = border, elevation = elevation, content = content)
    } else {
        Card(modifier = modifier, shape = shape, colors = colors, border = border, elevation = elevation, content = content)
    }
}

/** Borde neutro con un 25 % del color del elemento. */
private fun lerpBorder(accent: Color): Color = androidx.compose.ui.graphics.lerp(NightOutline, accent, 0.25f)
