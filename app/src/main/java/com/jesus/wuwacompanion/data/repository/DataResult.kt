package com.jesus.wuwacompanion.data.repository

import com.jesus.wuwacompanion.model.AppError

/** Resultado de una operación de datos: éxito con valor o fallo con un [AppError]. */
sealed interface DataResult<out T> {
    data class Success<T>(val data: T) : DataResult<T>
    data class Failure(val error: AppError) : DataResult<Nothing>
}

inline fun <T, R> DataResult<T>.map(transform: (T) -> R): DataResult<R> = when (this) {
    is DataResult.Success -> DataResult.Success(transform(data))
    is DataResult.Failure -> this
}
