package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.BuildConfig
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.User
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Perfil: datos del usuario, favoritos, información de la API y cierre de sesión. */
class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    val user: StateFlow<User?> = authRepository.currentUser
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    private val _favorites = MutableStateFlow<UiState<List<Resonator>>>(UiState.Loading)
    val favorites: StateFlow<UiState<List<Resonator>>> = _favorites.asStateFlow()

    val apiUrl: String = BuildConfig.BASE_URL
    val appVersion: String = BuildConfig.VERSION_NAME

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        _favorites.value = UiState.Loading
        viewModelScope.launch { _favorites.value = favoritesRepository.refresh().toUiState() }
    }

    fun removeFavorite(resonatorId: String) {
        viewModelScope.launch {
            val result = favoritesRepository.toggle(resonatorId)
            _favorites.value = result.toUiState()
        }
    }

    /** Borra la sesión local; la pantalla navega a Login con [onDone]. */
    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()
            favoritesRepository.clear()
            onDone()
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                ProfileViewModel(c.authRepository, c.favoritesRepository)
            }
        }
    }
}
