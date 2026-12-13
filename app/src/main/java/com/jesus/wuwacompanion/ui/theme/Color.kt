package com.jesus.wuwacompanion.ui.theme

import androidx.compose.ui.graphics.Color

// Colores de los elementos: azul eléctrico, violeta y dorado.
// Fondos sobrios: negro azulado y tarjetas oscuras con borde fino neutro.
val Night = Color(0xFF0A0C12)
val NightSurface = Color(0xFF11141C)
val NightSurfaceHigh = Color(0xFF171A24)
val NightOutline = Color(0xFF2C3040)
val Cyan = Color(0xFF52C7FF)
val CyanDim = Color(0xFF2A5FD8)
val Gold = Color(0xFFFFC94A)
val Violet = Color(0xFFA77BFF)
val VioletDeep = Color(0xFF3A1D8F)

// Login "Mareas del API": contornos azul hielo / violeta y botón degradado azul-violeta suave.
val IceBlue = Color(0xFFA9CFFF)
val LavenderLink = Color(0xFFC3A8FF)
val TideBlue = Color(0xFF4C68D6)
val TideViolet = Color(0xFF7A5BD9)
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
