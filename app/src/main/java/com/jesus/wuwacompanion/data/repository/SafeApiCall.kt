package com.jesus.wuwacompanion.data.repository

import com.google.gson.Gson
import com.jesus.wuwacompanion.data.remote.dto.ErrorResponseDto
import com.jesus.wuwacompanion.model.AppError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

/**
 * Ejecuta una llamada Retrofit en Dispatchers.IO y convierte cualquier excepción
 * en un [AppError]. Es el único sitio donde se interpretan errores HTTP y de red.
 */
class SafeApiCall(private val gson: Gson) {

    suspend operator fun <T> invoke(block: suspend () -> T): DataResult<T> = withContext(Dispatchers.IO) {
        try {
            DataResult.Success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: HttpException) {
            DataResult.Failure(e.toAppError())
        } catch (e: IOException) {
            DataResult.Failure(AppError.Network)
        } catch (e: Exception) {
            DataResult.Failure(AppError.Unknown(e.message))
        }
    }

    private fun HttpException.toAppError(): AppError {
        val body = runCatching {
            response()?.errorBody()?.charStream()?.use { gson.fromJson(it, ErrorResponseDto::class.java) }?.error
        }.getOrNull()
        val code = body?.code ?: "HTTP_${code()}"
        if (code() == 401 && code == "UNAUTHORIZED") return AppError.Unauthorized
        return AppError.Api(httpCode = code(), code = code, message = body?.message ?: "Error HTTP ${code()}")
    }
}
