package com.jesus.wuwacompanion.di

import android.content.Context
import com.google.gson.Gson
import com.jesus.wuwacompanion.data.local.SessionStorage
import com.jesus.wuwacompanion.data.remote.AuthInterceptor
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.EchoRepository
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.data.repository.ResonatorRepository
import com.jesus.wuwacompanion.data.repository.SafeApiCall
import com.jesus.wuwacompanion.data.repository.WeaponRepository

/**
 * Inyección de dependencias manual: crea una sola instancia de cada objeto
 * y la comparte en toda la app. Lo crea [com.jesus.wuwacompanion.WuWaApplication].
 */
class AppContainer(context: Context) {
    private val gson = Gson()
    private val safeApiCall = SafeApiCall(gson)

    val sessionStorage = SessionStorage(context.applicationContext)

    private val api = NetworkModule.apiService(
        client = NetworkModule.okHttpClient(AuthInterceptor { sessionStorage.cachedToken }),
        gson = gson,
    )

    val authRepository = AuthRepository(api, sessionStorage, safeApiCall)
    val resonatorRepository = ResonatorRepository(api, safeApiCall)
    val weaponRepository = WeaponRepository(api, safeApiCall)
    val echoRepository = EchoRepository(api, safeApiCall)
    val favoritesRepository = FavoritesRepository(api, safeApiCall)
}
