package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.uistate.SplashUiState
import com.jesus.wuwacompanion.uistate.toMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Decide si la app arranca en Login o en el Dashboard validando el token guardado. */
class SplashViewModel(
    private val authRepository: AuthRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        checkSession()
    }

    fun checkSession() {
        _uiState.value = SplashUiState.Loading
        viewModelScope.launch {
            // La duración mínima la marca la animación de la pantalla, no el ViewModel.
            val result = authRepository.restoreSession()
            _uiState.value = when (result) {
                is DataResult.Success -> if (result.data == null) {
                    SplashUiState.GoToLogin
                } else {
                    favoritesRepository.refresh()
                    SplashUiState.GoToHome
                }
                is DataResult.Failure -> SplashUiState.Error(result.error.toMessage())
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                SplashViewModel(c.authRepository, c.favoritesRepository)
            }
        }
    }
}
