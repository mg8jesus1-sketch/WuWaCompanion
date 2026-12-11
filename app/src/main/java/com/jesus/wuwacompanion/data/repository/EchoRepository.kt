package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.data.remote.WuWaApiService
import com.jesus.wuwacompanion.data.remote.dto.toModel
import com.jesus.wuwacompanion.model.Echo

class EchoRepository(
    private val api: WuWaApiService,
    private val safeApiCall: SafeApiCall,
) {
    suspend fun getEchoes(search: String = "", rarity: Int? = null): DataResult<List<Echo>> =
        safeApiCall {
            api.getEchoes(search = search.trim().ifBlank { null }, rarity = rarity)
                .results.orEmpty().map { it.toModel() }
        }
}
