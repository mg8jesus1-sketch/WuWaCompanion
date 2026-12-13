package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.uistate.AuthUiState
import com.jesus.wuwacompanion.uistate.LoginNotice
import com.jesus.wuwacompanion.uistate.LoginUiState
import com.jesus.wuwacompanion.uistate.toMessage
import com.jesus.wuwacompanion.viewmodel.AuthValidator.hasErrors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Lógica del Login:
 * - valida correo y contraseña con las mismas reglas que la API,
 * - llama a POST /api/auth/login a través de [AuthRepository],
 * - guarda la sesión en disco o solo en memoria según "Recordar sesión",
 * - expone avisos para las funciones que el backend aún no tiene.
 */
class LoginViewModel(
    private val authRepository: AuthRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    init {
        // La casilla arranca con la última elección guardada.
        viewModelScope.launch {
            val saved = authRepository.rememberMe.first()
            _uiState.update { it.copy(rememberMe = saved) }
        }
    }

    fun onEmailChange(value: String) = _uiState.update {
        it.copy(form = it.form.copy(email = value, emailError = null), submit = it.submit.clearedError())
    }

    fun onPasswordChange(value: String) = _uiState.update {
        it.copy(form = it.form.copy(password = value, passwordError = null), submit = it.submit.clearedError())
    }

    fun onRememberMeChange(value: Boolean) = _uiState.update { it.copy(rememberMe = value) }

    fun login() {
        val current = _uiState.value
        if (current.isLoading) return
        val validated = AuthValidator.validateLogin(current.form)
        if (validated.hasErrors()) {
            _uiState.update { it.copy(form = validated) }
            return
        }

        _uiState.update { it.copy(form = validated, submit = AuthUiState.Loading) }
        viewModelScope.launch {
            val result = authRepository.login(validated.email, validated.password, current.rememberMe)
            val submit = when (result) {
                is DataResult.Success -> {
                    favoritesRepository.refresh()
                    AuthUiState.Success
                }
                is DataResult.Failure -> AuthUiState.Error(result.error.toMessage())
            }
            _uiState.update { it.copy(submit = submit) }
        }
    }

    fun onForgotPassword() = _uiState.update { it.copy(notice = LoginNotice.ForgotPassword) }

    fun onGoogleSignIn() = _uiState.update { it.copy(notice = LoginNotice.GoogleSignIn) }

    fun dismissNotice() = _uiState.update { it.copy(notice = null) }

    fun dismissError() = _uiState.update { it.copy(submit = it.submit.clearedError()) }

    private fun AuthUiState.clearedError() = if (this is AuthUiState.Error) AuthUiState.Idle else this

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                LoginViewModel(c.authRepository, c.favoritesRepository)
            }
        }
    }
}
