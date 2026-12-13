package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.data.local.SessionStorage
import com.jesus.wuwacompanion.data.local.StoredSession
import com.jesus.wuwacompanion.data.remote.WuWaApiService
import com.jesus.wuwacompanion.data.remote.dto.AuthResponseDto
import com.jesus.wuwacompanion.data.remote.dto.LoginRequestDto
import com.jesus.wuwacompanion.data.remote.dto.RegisterRequestDto
import com.jesus.wuwacompanion.data.remote.dto.toModel
import com.jesus.wuwacompanion.model.AppError
import com.jesus.wuwacompanion.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Registro, login, validación de sesión y cierre de sesión. Guarda el token en DataStore. */
class AuthRepository(
    private val api: WuWaApiService,
    private val sessionStorage: SessionStorage,
    private val safeApiCall: SafeApiCall,
) {
    val currentUser: Flow<User?> = sessionStorage.session.map { session ->
        session?.let { User(it.userId, it.username, it.email, createdAt = "") }
    }

    /** Preferencia guardada de "Recordar sesión", para inicializar la casilla del Login. */
    val rememberMe: Flow<Boolean> = sessionStorage.rememberMe

    /**
     * POST /auth/login. Con [remember] = true el token se guarda en DataStore;
     * si no, solo vive en memoria hasta cerrar la app.
     */
    suspend fun login(email: String, password: String, remember: Boolean = true): DataResult<User> =
        safeApiCall { api.login(LoginRequestDto(email.trim(), password)) }.persist(remember)

    suspend fun register(username: String, email: String, password: String): DataResult<User> =
        safeApiCall { api.register(RegisterRequestDto(username.trim(), email.trim(), password)) }.persist()

    /**
     * Comprueba con GET /auth/me que el token guardado sigue siendo válido.
     * Devuelve null si no hay sesión o si el token caducó (y lo borra).
     * Si no hay red, conserva la sesión para permitir reintentar más tarde.
     */
    suspend fun restoreSession(): DataResult<User?> {
        if (sessionStorage.current() == null) return DataResult.Success(null)
        return when (val result = safeApiCall { api.me().toModel() }) {
            is DataResult.Success -> result
            is DataResult.Failure -> if (result.error == AppError.Unauthorized) {
                sessionStorage.clear()
                DataResult.Success(null)
            } else {
                result
            }
        }
    }

    suspend fun logout() = sessionStorage.clear()

    private suspend fun DataResult<AuthResponseDto>.persist(remember: Boolean = true): DataResult<User> = when (this) {
        is DataResult.Success -> {
            val user = data.user.toModel()
            sessionStorage.save(StoredSession(data.token, user.id, user.username, user.email), remember)
            DataResult.Success(user)
        }
        is DataResult.Failure -> this
    }
}
