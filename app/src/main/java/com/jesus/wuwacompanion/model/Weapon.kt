package com.jesus.wuwacompanion.model

data class Weapon(
    val id: String,
    val name: String,
    val type: String,
    val rarity: Int,
    val description: String,
    val imageUrl: String?,
    val stats: WeaponStats?,
    val availability: String,
    val signatureResonator: String?,
    val version: String,
)

data class WeaponStats(
    val baseAtk: Int?,
    val maxAtk: Int?,
    val subStat: String?,
    val subStatValue: Double?,
)
