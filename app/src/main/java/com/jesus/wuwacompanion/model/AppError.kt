package com.jesus.wuwacompanion.model

/** Errores que la UI sabe mostrar. Los produce la capa de datos a partir de HTTP o de red. */
sealed interface AppError {
    /** Sin conexión, servidor apagado o BASE_URL incorrecta. */
    data object Network : AppError

    /** Token ausente, inválido o caducado: hay que volver a iniciar sesión. */
    data object Unauthorized : AppError

    /** Error devuelto por la API con su código y mensaje. */
    data class Api(val httpCode: Int, val code: String, val message: String) : AppError

    /** Cualquier otro fallo inesperado. */
    data class Unknown(val message: String?) : AppError
}
