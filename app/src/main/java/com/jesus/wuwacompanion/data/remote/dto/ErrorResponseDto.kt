package com.jesus.wuwacompanion.data.remote.dto

/** Cuerpo de error de la API: { "error": { "code": "...", "message": "..." } }. */
data class ErrorResponseDto(val error: ErrorBodyDto?)

data class ErrorBodyDto(val code: String?, val message: String?)
