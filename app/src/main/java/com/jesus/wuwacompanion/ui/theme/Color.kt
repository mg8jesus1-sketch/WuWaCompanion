package com.jesus.wuwacompanion.ui.theme

import androidx.compose.ui.graphics.Color

// Paleta neón: azul noche con matices morados, acentos azul eléctrico y violeta, y dorado.
val Night = Color(0xFF080A1C)
val NightSurface = Color(0xFF111433)
val NightSurfaceHigh = Color(0xFF1A1E47)
val NightOutline = Color(0xFF2E3375)
val Cyan = Color(0xFF52C7FF)
val CyanDim = Color(0xFF2A5FD8)
val Gold = Color(0xFFFFC94A)
val Violet = Color(0xFFA77BFF)
val VioletDeep = Color(0xFF3A1D8F)
val TextPrimary = Color(0xFFF2F4FF)
val TextSecondary = Color(0xFFAEB4D9)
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
