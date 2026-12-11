package com.jesus.wuwacompanion.data

import com.google.gson.Gson
import com.jesus.wuwacompanion.data.remote.WuWaApiService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/** Crea el servicio Retrofit real contra una URL de prueba. */
internal fun testApi(baseUrl: String, client: OkHttpClient = OkHttpClient()): WuWaApiService =
    Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create(Gson()))
        .build()
        .create(WuWaApiService::class.java)
