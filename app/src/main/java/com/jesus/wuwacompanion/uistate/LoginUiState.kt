package com.jesus.wuwacompanion.uistate

/**
 * Todo lo que pinta la pantalla de Login en un único objeto.
 * Reutiliza [AuthFormState] (campos y errores) y [AuthUiState] (envío) para no duplicar modelos;
 * añade solo lo propio del Login: la casilla "Recordar sesión" y los avisos informativos.
 */
data class LoginUiState(
    val form: AuthFormState = AuthFormState(),
    val submit: AuthUiState = AuthUiState.Idle,
    val rememberMe: Boolean = true,
    val notice: LoginNotice? = null,
) {
    val isLoading: Boolean get() = submit == AuthUiState.Loading
}

/**
 * Funciones visibles en el diseño que la API todavía no ofrece.
 * La pantalla muestra un aviso honesto en lugar de simular una respuesta.
 */
enum class LoginNotice {
    /** La API no tiene endpoint de recuperación de contraseña. */
    ForgotPassword,

    /** La API no tiene endpoint para validar un token de Google ni hay cliente OAuth configurado. */
    GoogleSignIn,
}
