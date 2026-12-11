package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.WeaponRepository
import com.jesus.wuwacompanion.model.Weapon
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

/** Lista de armas con búsqueda por nombre y filtro por tipo, resueltos por la API. */
@OptIn(FlowPreview::class)
class WeaponListViewModel(private val weaponRepository: WeaponRepository) : ViewModel() {

    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()

    private val _selectedType = MutableStateFlow<String?>(null)
    val selectedType: StateFlow<String?> = _selectedType.asStateFlow()

    private val _types = MutableStateFlow<List<String>>(emptyList())
    val types: StateFlow<List<String>> = _types.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<Weapon>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Weapon>>> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(_search.debounce { if (it.isNotEmpty()) 300L else 0L }, _selectedType) { s, t -> s to t }
                .distinctUntilChanged()
                .collectLatest { (s, t) -> fetch(s, t) }
        }
    }

    fun onSearchChange(text: String) {
        _search.value = text
    }

    fun onTypeSelected(type: String?) {
        _selectedType.value = type
    }

    fun retry() {
        viewModelScope.launch { fetch(_search.value, _selectedType.value) }
    }

    private suspend fun fetch(search: String, type: String?) {
        _uiState.value = UiState.Loading
        val result = weaponRepository.getWeapons(search, type)
        if (result is DataResult.Success && search.isBlank() && type == null && _types.value.isEmpty()) {
            _types.value = result.data.map { it.type }.distinct().sorted()
        }
        _uiState.value = result.toUiState()
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { WeaponListViewModel(appContainer().weaponRepository) }
        }
    }
}
