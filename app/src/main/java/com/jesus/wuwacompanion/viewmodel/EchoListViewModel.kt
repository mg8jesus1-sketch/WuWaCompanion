package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.EchoRepository
import com.jesus.wuwacompanion.model.Echo
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch

/** Lista de ecos con búsqueda. Las estadísticas y efectos se muestran en cada tarjeta. */
@OptIn(FlowPreview::class)
class EchoListViewModel(private val echoRepository: EchoRepository) : ViewModel() {

    private val _search = MutableStateFlow("")
    val search: StateFlow<String> = _search.asStateFlow()

    private val _uiState = MutableStateFlow<UiState<List<Echo>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Echo>>> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _search.debounce { if (it.isNotEmpty()) 300L else 0L }
                .distinctUntilChanged()
                .collectLatest { fetch(it) }
        }
    }

    fun onSearchChange(text: String) {
        _search.value = text
    }

    fun retry() {
        viewModelScope.launch { fetch(_search.value) }
    }

    private suspend fun fetch(search: String) {
        _uiState.value = UiState.Loading
        _uiState.value = echoRepository.getEchoes(search).toUiState()
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { EchoListViewModel(appContainer().echoRepository) }
        }
    }
}
