package com.jesus.wuwacompanion.model

data class Echo(
    val id: String,
    val name: String,
    val type: String,
    val rarity: Int,
    val description: String,
    val imageUrl: String?,
    val stats: EchoStats?,
    val effects: List<EchoEffect>,
    val version: String,
)

data class EchoStats(val hp: Int?, val atk: Int?, val def: Int?)

/** Bonificación de conjunto: [pieces] piezas equipadas activan [description]. */
data class EchoEffect(val pieces: Int, val description: String)
