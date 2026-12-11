package com.jesus.wuwacompanion.ui.theme

import androidx.compose.ui.graphics.Color

// Paleta oscura y tecnológica: azul noche con acentos cian luminosos y dorado.
val Night = Color(0xFF0B0E14)
val NightSurface = Color(0xFF121722)
val NightSurfaceHigh = Color(0xFF1A2130)
val NightOutline = Color(0xFF2A3446)
val Cyan = Color(0xFF4FE3E8)
val CyanDim = Color(0xFF1F8C96)
val Gold = Color(0xFFE6C36A)
val Violet = Color(0xFF9B7CFF)
val TextPrimary = Color(0xFFE8EEF6)
val TextSecondary = Color(0xFF9AA7BA)
val ErrorRed = Color(0xFFFF6B7A)

// Rareza
val Rarity5 = Gold
val Rarity4 = Violet
val Rarity3 = Color(0xFF5AA9FF)

/** Color de acento de cada atributo. Es solo presentación; los datos vienen de la API. */
fun attributeColor(attribute: String): Color = when (attribute.lowercase()) {
    "aero" -> Color(0xFF4DFFB8)
    "electro" -> Color(0xFFA64DFF)
    "fusion" -> Color(0xFFFF4D4D)
    "glacio" -> Color(0xFF4DC3FF)
    "havoc" -> Color(0xFFD14D8F)
    "spectro" -> Color(0xFFFFE14D)
    else -> Cyan
}

fun rarityColor(rarity: Int): Color = when (rarity) {
    5 -> Rarity5
    4 -> Rarity4
    else -> Rarity3
}
