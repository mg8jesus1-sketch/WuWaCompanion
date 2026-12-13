package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.Night

/**
 * Ilustración original para Splash y Login: cielo nocturno, un gran anillo en el cielo,
 * siluetas de ruinas en dos planos y una línea dorada en la base. Todo es vectorial,
 * sin imágenes del juego, y se adapta a cualquier tamaño de pantalla.
 */
@Composable
fun RuinsBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier.fillMaxSize()) {
        drawRect(Brush.verticalGradient(0f to Color(0xFF2A3360), 0.45f to Color(0xFF151A33), 1f to Night))
        drawSkyRing()
        drawRuins(layerTop = 0.62f, color = Color(0xFF1B2140), seed = 1)
        drawRuins(layerTop = 0.72f, color = Color(0xFF0F1222), seed = 2)
        drawRect(Brush.verticalGradient(0.55f to Color.Transparent, 1f to Night))
        drawGoldCurve()
    }
}

private fun DrawScope.drawSkyRing() {
    val center = Offset(size.width * 0.78f, size.height * 0.18f)
    val radius = size.width * 0.55f
    drawCircle(Color(0xFFDDE3FF).copy(alpha = 0.10f), radius, center, style = Stroke(width = size.width * 0.012f))
    drawCircle(Color(0xFFDDE3FF).copy(alpha = 0.05f), radius * 0.86f, center, style = Stroke(width = size.width * 0.004f))
    drawCircle(Color(0xFFE8ECFF).copy(alpha = 0.12f), size.width * 0.07f, center)
}

/** Torres y arcos de alturas variables; [seed] cambia el ritmo de cada plano. */
private fun DrawScope.drawRuins(layerTop: Float, color: Color, seed: Int) {
    val baseY = size.height * layerTop
    val path = Path().apply { moveTo(0f, size.height) }
    val count = 9
    val slot = size.width / count
    for (i in 0 until count) {
        val pattern = (i * 7 + seed * 3) % 5
        val height = size.height * (0.04f + pattern * 0.035f)
        val x0 = i * slot
        val towerW = slot * (0.35f + (pattern % 3) * 0.12f)
        val tx = x0 + (slot - towerW) / 2f
        path.lineTo(x0, baseY + size.height * 0.03f)
        path.lineTo(tx, baseY + size.height * 0.03f)
        path.lineTo(tx, baseY - height)
        path.lineTo(tx + towerW / 2f, baseY - height - towerW * 0.9f) // aguja
        path.lineTo(tx + towerW, baseY - height)
        path.lineTo(tx + towerW, baseY + size.height * 0.03f)
    }
    path.lineTo(size.width, baseY + size.height * 0.03f)
    path.lineTo(size.width, size.height)
    path.close()
    drawPath(path, color)
}

private fun DrawScope.drawGoldCurve() {
    val y = size.height * 0.94f
    val path = Path().apply {
        moveTo(0f, y - size.height * 0.03f)
        quadraticTo(size.width * 0.3f, y + size.height * 0.02f, size.width * 0.5f, y)
        quadraticTo(size.width * 0.7f, y - size.height * 0.02f, size.width, y - size.height * 0.04f)
    }
    drawPath(path, Gold.copy(alpha = 0.55f), style = Stroke(width = 1.5f))
    drawDiamond(Offset(size.width / 2f, y), size.width * 0.025f)
}

private fun DrawScope.drawDiamond(center: Offset, r: Float) {
    val path = Path().apply {
        moveTo(center.x, center.y - r * 1.6f)
        lineTo(center.x + r * 0.5f, center.y)
        lineTo(center.x, center.y + r * 1.6f)
        lineTo(center.x - r * 0.5f, center.y)
        close()
        moveTo(center.x - r * 1.6f, center.y)
        lineTo(center.x, center.y - r * 0.5f)
        lineTo(center.x + r * 1.6f, center.y)
        lineTo(center.x, center.y + r * 0.5f)
        close()
    }
    drawPath(path, Gold)
}

