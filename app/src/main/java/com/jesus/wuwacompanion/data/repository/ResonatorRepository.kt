package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.data.remote.WuWaApiService
import com.jesus.wuwacompanion.data.remote.dto.toModel
import com.jesus.wuwacompanion.model.Attribute
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.ResonatorFilter

/** Acceso a resonadores y atributos. La búsqueda y los filtros los resuelve la API. */
class ResonatorRepository(
    private val api: WuWaApiService,
    private val safeApiCall: SafeApiCall,
) {
    suspend fun getResonators(filter: ResonatorFilter = ResonatorFilter()): DataResult<List<Resonator>> =
        safeApiCall {
            api.getResonators(
                search = filter.search.trim().ifBlank { null },
                attribute = filter.attribute,
                weapon = filter.weapon,
                rarity = filter.rarity,
            ).results.orEmpty().map { it.toModel() }
        }

    suspend fun getResonator(id: String): DataResult<Resonator> =
        safeApiCall { api.getResonator(id).toModel() }

    suspend fun getAttributes(): DataResult<List<Attribute>> =
        safeApiCall { api.getAttributes().results.orEmpty().map { it.toModel() } }
}
