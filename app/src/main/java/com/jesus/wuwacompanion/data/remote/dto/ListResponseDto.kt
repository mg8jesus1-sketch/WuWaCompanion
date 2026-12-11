package com.jesus.wuwacompanion.data.remote.dto

/** Envoltorio de todas las listas de la API: { "count": n, "results": [...] }. */
data class ListResponseDto<T>(
    val count: Int,
    val results: List<T>?,
)
