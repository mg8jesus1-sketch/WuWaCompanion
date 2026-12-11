package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.uistate.AuthFormState
import com.jesus.wuwacompanion.uistate.AuthUiState
import com.jesus.wuwacompanion.uistate.toMessage
import com.jesus.wuwacompanion.viewmodel.AuthValidator.hasErrors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authRepository: AuthRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    private val _form = MutableStateFlow(AuthFormState())
    val form: StateFlow<AuthFormState> = _form.asStateFlow()

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun onUsernameChange(value: String) = _form.update { it.copy(username = value, usernameError = null) }
    fun onEmailChange(value: String) = _form.update { it.copy(email = value, emailError = null) }
    fun onPasswordChange(value: String) = _form.update { it.copy(password = value, passwordError = null) }
    fun onConfirmPasswordChange(value: String) =
        _form.update { it.copy(confirmPassword = value, confirmPasswordError = null) }

    fun register() {
        val validated = AuthValidator.validateRegister(_form.value)
        _form.value = validated
        if (validated.hasErrors() || _uiState.value == AuthUiState.Loading) return

        _uiState.value = AuthUiState.Loading
        viewModelScope.launch {
            val result = authRepository.register(validated.username, validated.email, validated.password)
            _uiState.value = when (result) {
                is DataResult.Success -> {
                    favoritesRepository.clear()
                    AuthUiState.Success
                }
                is DataResult.Failure -> AuthUiState.Error(result.error.toMessage())
            }
        }
    }

    fun dismissError() {
        if (_uiState.value is AuthUiState.Error) _uiState.value = AuthUiState.Idle
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                RegisterViewModel(c.authRepository, c.favoritesRepository)
            }
        }
    }
}
