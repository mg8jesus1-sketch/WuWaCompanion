package com.jesus.wuwacompanion.data.remote

import com.jesus.wuwacompanion.data.remote.dto.AttributeDto
import com.jesus.wuwacompanion.data.remote.dto.AuthResponseDto
import com.jesus.wuwacompanion.data.remote.dto.EchoDto
import com.jesus.wuwacompanion.data.remote.dto.ListResponseDto
import com.jesus.wuwacompanion.data.remote.dto.LoginRequestDto
import com.jesus.wuwacompanion.data.remote.dto.RegisterRequestDto
import com.jesus.wuwacompanion.data.remote.dto.ResonatorDto
import com.jesus.wuwacompanion.data.remote.dto.UserDto
import com.jesus.wuwacompanion.data.remote.dto.WeaponDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Endpoints reales de wuwa-api (ver docs/integracion-android.md en ese repo).
 * Las rutas son relativas a BuildConfig.BASE_URL, que termina en "/api/".
 * Los parámetros null no se envían.
 */
interface WuWaApiService {

    @GET("resonators")
    suspend fun getResonators(
        @Query("search") search: String? = null,
        @Query("attribute") attribute: String? = null,
        @Query("weapon") weapon: String? = null,
        @Query("rarity") rarity: Int? = null,
    ): ListResponseDto<ResonatorDto>

    @GET("resonators/{id}")
    suspend fun getResonator(@Path("id") id: String): ResonatorDto

    @GET("weapons")
    suspend fun getWeapons(
        @Query("search") search: String? = null,
        @Query("type") type: String? = null,
        @Query("rarity") rarity: Int? = null,
    ): ListResponseDto<WeaponDto>

    @GET("weapons/{id}")
    suspend fun getWeapon(@Path("id") id: String): WeaponDto

    @GET("echoes")
    suspend fun getEchoes(
        @Query("search") search: String? = null,
        @Query("rarity") rarity: Int? = null,
    ): ListResponseDto<EchoDto>

    @GET("attributes")
    suspend fun getAttributes(): ListResponseDto<AttributeDto>

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequestDto): AuthResponseDto

    @POST("auth/login")
    suspend fun login(@Body body: LoginRequestDto): AuthResponseDto

    @GET("auth/me")
    suspend fun me(): UserDto

    @GET("me/favorites")
    suspend fun getFavorites(): ListResponseDto<ResonatorDto>

    @PUT("me/favorites/{id}")
    suspend fun addFavorite(@Path("id") resonatorId: String): ListResponseDto<ResonatorDto>

    @DELETE("me/favorites/{id}")
    suspend fun removeFavorite(@Path("id") resonatorId: String): ListResponseDto<ResonatorDto>
}
