package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.FavoritesRepository
import com.jesus.wuwacompanion.data.repository.ResonatorRepository
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.ResonatorFilter
import com.jesus.wuwacompanion.uistate.ResonatorFilterOptions
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toMessage
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Lista de resonadores con búsqueda y filtros. Cada cambio de filtro pide los datos
 * a la API (que filtra en el servidor). La búsqueda por texto espera 300 ms.
 */
@OptIn(FlowPreview::class)
class ResonatorListViewModel(
    private val resonatorRepository: ResonatorRepository,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {

    private val _filter = MutableStateFlow(ResonatorFilter())
    val filter: StateFlow<ResonatorFilter> = _filter.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<Resonator>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Resonator>>> = _uiState.asStateFlow()

    private val _options = MutableStateFlow(ResonatorFilterOptions())
    val options: StateFlow<ResonatorFilterOptions> = _options.asStateFlow()

    val favoriteIds: StateFlow<Set<String>> = favoritesRepository.favoriteIds

    private val _messages = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    init {
        viewModelScope.launch {
            _filter
                .debounce { if (it.search.isNotEmpty()) SEARCH_DEBOUNCE_MS else 0L }
                .distinctUntilChanged()
                .collectLatest { fetch(it) }
        }
    }

    fun onSearchChange(text: String) = _filter.update { it.copy(search = text) }
    fun onAttributeSelected(value: String?) = _filter.update { it.copy(attribute = value) }
    fun onWeaponSelected(value: String?) = _filter.update { it.copy(weapon = value) }
    fun onRaritySelected(value: Int?) = _filter.update { it.copy(rarity = value) }
    fun clearFilters() {
        _filter.value = ResonatorFilter()
    }

    fun retry() {
        viewModelScope.launch { fetch(_filter.value) }
    }

    fun toggleFavorite(resonatorId: String) {
        viewModelScope.launch {
            val result = favoritesRepository.toggle(resonatorId)
            if (result is DataResult.Failure) _messages.tryEmit(result.error.toMessage())
        }
    }

    private suspend fun fetch(filter: ResonatorFilter) {
        _uiState.value = UiState.Loading
        val result = resonatorRepository.getResonators(filter)
        // Las opciones de filtro salen de la primera lista completa que devuelve la API.
        if (result is DataResult.Success && !filter.isActive && _options.value.attributes.isEmpty()) {
            val all = result.data
            _options.value = ResonatorFilterOptions(
                attributes = all.map { it.attribute }.distinct().sorted(),
                weapons = all.map { it.weapon }.filter { it != "Unknown" }.distinct().sorted(),
                rarities = all.map { it.rarity }.filter { it > 0 }.distinct().sortedDescending(),
            )
        }
        _uiState.value = result.toUiState()
    }

    companion object {
        private const val SEARCH_DEBOUNCE_MS = 300L

        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                ResonatorListViewModel(c.resonatorRepository, c.favoritesRepository)
            }
        }
    }
}
