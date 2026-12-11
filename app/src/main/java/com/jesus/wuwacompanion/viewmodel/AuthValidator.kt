package com.jesus.wuwacompanion.viewmodel

import com.jesus.wuwacompanion.uistate.AuthFormState

/** Validación local con las mismas reglas que aplica la API (ver README de wuwa-api). */
object AuthValidator {
    private val EMAIL_REGEX = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")

    fun validateLogin(form: AuthFormState): AuthFormState = form.copy(
        emailError = if (!EMAIL_REGEX.matches(form.email.trim())) "Introduce un correo válido" else null,
        passwordError = if (form.password.isEmpty()) "Introduce tu contraseña" else null,
    )

    fun validateRegister(form: AuthFormState): AuthFormState = form.copy(
        usernameError = if (form.username.trim().length < 3) "Mínimo 3 caracteres" else null,
        emailError = if (!EMAIL_REGEX.matches(form.email.trim())) "Introduce un correo válido" else null,
        passwordError = if (form.password.length < 6) "Mínimo 6 caracteres" else null,
        confirmPasswordError = if (form.confirmPassword != form.password) "Las contraseñas no coinciden" else null,
    )

    fun AuthFormState.hasErrors() =
        listOf(usernameError, emailError, passwordError, confirmPasswordError).any { it != null }
}
