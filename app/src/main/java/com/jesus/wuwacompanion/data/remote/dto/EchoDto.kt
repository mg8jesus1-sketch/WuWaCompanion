package com.jesus.wuwacompanion.data.remote.dto

import com.jesus.wuwacompanion.model.Echo
import com.jesus.wuwacompanion.model.EchoEffect
import com.jesus.wuwacompanion.model.EchoStats

/** JSON de GET /echoes y /echoes/{id}. [effects] tiene claves como "2piece" o "5piece". */
data class EchoDto(
    val id: String,
    val name: String,
    val type: String?,
    val rarity: Int?,
    val description: String?,
    val imageUrl: String?,
    val stats: EchoStatsDto?,
    val effects: Map<String, String>?,
    val version: String?,
)

data class EchoStatsDto(val hp: Int?, val atk: Int?, val def: Int?)

fun EchoDto.toModel() = Echo(
    id = id,
    name = name,
    type = type.orUnknown(),
    rarity = rarity ?: 0,
    description = description.orEmpty(),
    imageUrl = imageUrl,
    stats = stats?.let { EchoStats(it.hp, it.atk, it.def) },
    effects = effects.orEmpty().mapNotNull { (key, value) ->
        key.takeWhile(Char::isDigit).toIntOrNull()?.let { EchoEffect(it, value) }
    }.sortedBy { it.pieces },
    version = version.orEmpty(),
)
