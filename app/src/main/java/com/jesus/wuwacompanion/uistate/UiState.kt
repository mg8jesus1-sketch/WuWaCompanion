package com.jesus.wuwacompanion.uistate

import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.model.AppError

/**
 * Estado de una pantalla que carga datos. La pantalla dibuja uno de los tres casos.
 * Una lista vacía es Success: la pantalla decide mostrar el estado "sin resultados".
 */
sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String, val sessionExpired: Boolean = false) : UiState<Nothing>
}

fun <T> DataResult<T>.toUiState(): UiState<T> = when (this) {
    is DataResult.Success -> UiState.Success(data)
    is DataResult.Failure -> UiState.Error(error.toMessage(), sessionExpired = error == AppError.Unauthorized)
}

/** Texto en español para cada tipo de error. */
fun AppError.toMessage(): String = when (this) {
    AppError.Network -> "No se pudo conectar con el servidor. Revisa tu conexión y que la API esté encendida."
    AppError.Unauthorized -> "Tu sesión caducó. Vuelve a iniciar sesión."
    is AppError.Api -> when (httpCode) {
        404 -> "No se encontró el elemento solicitado."
        in 500..599 -> "El servidor tuvo un problema ($httpCode). Inténtalo más tarde."
        else -> message
    }
    is AppError.Unknown -> "Ocurrió un error inesperado${message?.let { ": $it" }.orEmpty()}"
}
