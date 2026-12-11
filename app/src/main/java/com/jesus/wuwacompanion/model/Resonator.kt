package com.jesus.wuwacompanion.model

/** Resonador (personaje) tal como lo usa la UI. Independiente del formato JSON. */
data class Resonator(
    val id: String,
    val name: String,
    val attribute: String,
    val weapon: String,
    val rarity: Int,
    val resonatorClass: String,
    val birthday: String,
    val quote: String,
    val description: String,
    val imageUrl: String?,
    val skills: List<Skill>,
    val version: String,
)

data class Skill(
    val name: String,
    val type: String,
    val description: String,
)
