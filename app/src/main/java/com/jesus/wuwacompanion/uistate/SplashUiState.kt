package com.jesus.wuwacompanion.uistate

/** Resultado de comprobar la sesión al abrir la app. */
sealed interface SplashUiState {
    data object Loading : SplashUiState
    data object GoToLogin : SplashUiState
    data object GoToHome : SplashUiState
    data class Error(val message: String) : SplashUiState
}
