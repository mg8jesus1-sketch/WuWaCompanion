package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.data.remote.WuWaApiService
import com.jesus.wuwacompanion.data.remote.dto.toModel
import com.jesus.wuwacompanion.model.Resonator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Favoritos del usuario, guardados en el servidor (/me/favorites).
 * [favoriteIds] es la única fuente de verdad que observan todas las pantallas.
 */
class FavoritesRepository(
    private val api: WuWaApiService,
    private val safeApiCall: SafeApiCall,
) {
    private val _favoriteIds = MutableStateFlow<Set<String>>(emptySet())
    val favoriteIds: StateFlow<Set<String>> = _favoriteIds.asStateFlow()

    suspend fun refresh(): DataResult<List<Resonator>> =
        update { api.getFavorites().results.orEmpty() }

    suspend fun toggle(resonatorId: String): DataResult<List<Resonator>> =
        if (resonatorId in _favoriteIds.value) {
            update { api.removeFavorite(resonatorId).results.orEmpty() }
        } else {
            update { api.addFavorite(resonatorId).results.orEmpty() }
        }

    fun clear() {
        _favoriteIds.value = emptySet()
    }

    private suspend fun update(
        call: suspend () -> List<com.jesus.wuwacompanion.data.remote.dto.ResonatorDto>,
    ): DataResult<List<Resonator>> =
        safeApiCall { call().map { it.toModel() } }.also { result ->
            if (result is DataResult.Success) _favoriteIds.value = result.data.map { it.id }.toSet()
        }
}
