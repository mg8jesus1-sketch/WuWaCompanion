package com.jesus.wuwacompanion.di

import com.google.gson.Gson
import com.jesus.wuwacompanion.BuildConfig
import com.jesus.wuwacompanion.data.remote.AuthInterceptor
import com.jesus.wuwacompanion.data.remote.WuWaApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/** Construye el cliente HTTP y Retrofit. Toda la configuración de red vive aquí. */
object NetworkModule {

    fun okHttpClient(authInterceptor: AuthInterceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BASIC
                    else HttpLoggingInterceptor.Level.NONE
                },
            )
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .build()

    fun apiService(client: OkHttpClient, gson: Gson, baseUrl: String = BuildConfig.BASE_URL): WuWaApiService =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(WuWaApiService::class.java)
}
