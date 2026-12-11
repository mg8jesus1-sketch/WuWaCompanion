package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.data.remote.WuWaApiService
import com.jesus.wuwacompanion.data.remote.dto.toModel
import com.jesus.wuwacompanion.model.Weapon

class WeaponRepository(
    private val api: WuWaApiService,
    private val safeApiCall: SafeApiCall,
) {
    suspend fun getWeapons(search: String = "", type: String? = null): DataResult<List<Weapon>> =
        safeApiCall {
            api.getWeapons(search = search.trim().ifBlank { null }, type = type)
                .results.orEmpty().map { it.toModel() }
        }

    suspend fun getWeapon(id: String): DataResult<Weapon> =
        safeApiCall { api.getWeapon(id).toModel() }
}
