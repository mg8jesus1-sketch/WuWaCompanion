package com.jesus.wuwacompanion.uistate

import com.jesus.wuwacompanion.model.Attribute
import com.jesus.wuwacompanion.model.Resonator

/** Datos que muestra el Dashboard, cargados en paralelo. */
data class DashboardData(
    val username: String,
    val featured: List<Resonator>,
    val resonatorCount: Int,
    val weaponCount: Int,
    val echoCount: Int,
    val attributes: List<Attribute>,
)

/** Opciones de filtro disponibles, obtenidas de los datos reales de la API. */
data class ResonatorFilterOptions(
    val attributes: List<String> = emptyList(),
    val weapons: List<String> = emptyList(),
    val rarities: List<Int> = emptyList(),
)
