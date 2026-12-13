package com.jesus.wuwacompanion.uistate

/** Estado del envío de los formularios de login y registro. */
sealed interface AuthUiState {
    data object Idle : AuthUiState
    data object Loading : AuthUiState
    data object Success : AuthUiState
    data class Error(val message: String) : AuthUiState
}
