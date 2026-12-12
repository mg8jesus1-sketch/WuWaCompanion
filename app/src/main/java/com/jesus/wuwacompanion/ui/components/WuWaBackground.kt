package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.NightSurface
import com.jesus.wuwacompanion.ui.theme.Violet

/** Fondo común: degradado nocturno, halos violeta y azul y una retícula muy tenue. */
@Composable
fun WuWaBackground(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(NightSurface, Night, Night, NightSurface))),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val step = 36.dp.toPx()
            val line = Cyan.copy(alpha = 0.035f)
            var x = 0f
            while (x < size.width) {
                drawLine(line, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
                x += step
            }
            var y = 0f
            while (y < size.height) {
                drawLine(line, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
                y += step
            }
            glow(Violet.copy(alpha = 0.22f), Offset(0f, size.height * 0.15f), size.width * 0.9f)
            glow(Cyan.copy(alpha = 0.14f), Offset(size.width, size.height * 0.75f), size.width * 0.9f)
        }
        content()
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.glow(color: Color, center: Offset, radius: Float) {
    drawCircle(Brush.radialGradient(listOf(color, Color.Transparent), center = center, radius = radius), radius, center)
}
