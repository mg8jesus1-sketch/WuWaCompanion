package com.jesus.wuwacompanion.model

/** Elemento del juego (Aero, Electro...). [color] viene de la API en formato "#RRGGBB". */
data class Attribute(
    val id: String,
    val name: String,
    val description: String,
    val color: String?,
    val imageUrl: String?,
)
