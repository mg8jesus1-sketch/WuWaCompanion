package com.jesus.wuwacompanion.data.remote.dto

import com.jesus.wuwacompanion.model.Weapon
import com.jesus.wuwacompanion.model.WeaponStats

/** JSON de GET /weapons y /weapons/{id}. */
data class WeaponDto(
    val id: String,
    val name: String,
    val type: String?,
    val rarity: Int?,
    val description: String?,
    val imageUrl: String?,
    val stats: WeaponStatsDto?,
    val availability: String?,
    val signatureResonator: String?,
    val version: String?,
)

data class WeaponStatsDto(
    val baseAtk: Int?,
    val maxAtk: Int?,
    val subStat: String?,
    val subStatValue: Double?,
)

fun WeaponDto.toModel() = Weapon(
    id = id,
    name = name,
    type = type.orUnknown(),
    rarity = rarity ?: 0,
    description = description.orEmpty(),
    imageUrl = imageUrl,
    stats = stats?.let { WeaponStats(it.baseAtk, it.maxAtk, it.subStat, it.subStatValue) },
    availability = availability.orEmpty(),
    signatureResonator = signatureResonator,
    version = version.orEmpty(),
)
