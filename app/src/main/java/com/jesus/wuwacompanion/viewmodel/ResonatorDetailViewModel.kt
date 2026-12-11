package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.data.repository.ResonatorRepository
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toMessage
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ResonatorDetailViewModel(
    private val resonatorId: String,
    private val resonatorRepository: ResonatorRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Resonator>>(UiState.Loading)
    val uiState: StateFlow<UiState<Resonator>> = _uiState.asStateFlow()

    val isFavorite: StateFlow<Boolean> = favoritesRepository.favoriteIds
        .map { resonatorId in it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), resonatorId in favoritesRepository.favoriteIds.value)

    private val _messages = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = UiState.Loading
        viewModelScope.launch { _uiState.value = resonatorRepository.getResonator(resonatorId).toUiState() }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val result = favoritesRepository.toggle(resonatorId)
            if (result is DataResult.Failure) _messages.tryEmit(result.error.toMessage())
        }
    }

    companion object {
        fun factory(resonatorId: String) = viewModelFactory {
            initializer {
                val c = appContainer()
                ResonatorDetailViewModel(resonatorId, c.resonatorRepository, c.favoritesRepository)
            }
        }
    }
}
