package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.WeaponRepository
import com.jesus.wuwacompanion.model.Weapon
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeaponDetailViewModel(
    private val weaponId: String,
    private val weaponRepository: WeaponRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Weapon>>(UiState.Loading)
    val uiState: StateFlow<UiState<Weapon>> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = UiState.Loading
        viewModelScope.launch { _uiState.value = weaponRepository.getWeapon(weaponId).toUiState() }
    }

    companion object {
        fun factory(weaponId: String) = viewModelFactory {
            initializer { WeaponDetailViewModel(weaponId, appContainer().weaponRepository) }
        }
    }
}
