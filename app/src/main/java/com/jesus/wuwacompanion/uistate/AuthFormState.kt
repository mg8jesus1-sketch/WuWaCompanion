package com.jesus.wuwacompanion.uistate

/** Campos de los formularios de login y registro y sus errores de validación local. */
data class AuthFormState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val usernameError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
)
