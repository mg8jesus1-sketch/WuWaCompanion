package com.jesus.wuwacompanion.model

/** Criterios de búsqueda de resonadores. Se traducen a parámetros de query de la API. */
data class ResonatorFilter(
    val search: String = "",
    val attribute: String? = null,
    val weapon: String? = null,
    val rarity: Int? = null,
) {
    val isActive: Boolean get() = search.isNotBlank() || attribute != null || weapon != null || rarity != null
}
