package com.jesus.wuwacompanion.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.jesus.wuwacompanion.data.repository.AuthRepository
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.EchoRepository
import com.jesus.wuwacompanion.data.repository.ResonatorRepository
import com.jesus.wuwacompanion.data.repository.WeaponRepository
import com.jesus.wuwacompanion.uistate.DashboardData
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.uistate.toUiState
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** Carga en paralelo los datos del menú principal. */
class DashboardViewModel(
    private val authRepository: AuthRepository,
    private val resonatorRepository: ResonatorRepository,
    private val weaponRepository: WeaponRepository,
    private val echoRepository: EchoRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<DashboardData>>(UiState.Loading)
    val uiState: StateFlow<UiState<DashboardData>> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val resonators = async { resonatorRepository.getResonators() }
            val weapons = async { weaponRepository.getWeapons() }
            val echoes = async { echoRepository.getEchoes() }
            val attributes = async { resonatorRepository.getAttributes() }
            val username = authRepository.currentUser.first()?.username.orEmpty()

            val results = listOf(resonators.await(), weapons.await(), echoes.await(), attributes.await())
            val failure = results.firstOrNull { it is DataResult.Failure } as DataResult.Failure?
            _uiState.value = if (failure != null) {
                failure.toUiState()
            } else {
                val allResonators = (resonators.await() as DataResult.Success).data
                UiState.Success(
                    DashboardData(
                        username = username,
                        featured = allResonators.filter { it.rarity == 5 }.sortedByDescending { it.version }.take(8),
                        resonatorCount = allResonators.size,
                        weaponCount = (weapons.await() as DataResult.Success).data.size,
                        echoCount = (echoes.await() as DataResult.Success).data.size,
                        attributes = (attributes.await() as DataResult.Success).data,
                    ),
                )
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val c = appContainer()
                DashboardViewModel(c.authRepository, c.resonatorRepository, c.weaponRepository, c.echoRepository)
            }
        }
    }
}
