package com.jesus.wuwacompanion.ui.screens.resonators

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.ResonatorFilter
import com.jesus.wuwacompanion.ui.components.EmptyView
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.LoadingView
import com.jesus.wuwacompanion.ui.components.ResonatorCard
import com.jesus.wuwacompanion.ui.components.WuWaTopBar
import com.jesus.wuwacompanion.uistate.ResonatorFilterOptions
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.ResonatorListViewModel

@Composable
fun ResonatorListScreen(
    onOpenResonator: (String) -> Unit,
    viewModel: ResonatorListViewModel = viewModel(factory = ResonatorListViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val filter by viewModel.filter.collectAsStateWithLifecycle()
    val options by viewModel.options.collectAsStateWithLifecycle()
    val favorites by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(Unit) { viewModel.messages.collect { snackbar.showSnackbar(it) } }

    Box(Modifier.fillMaxSize()) {
        Column {
            WuWaTopBar("Resonadores")
            ResonatorFilterPanel(
                filter = filter,
                options = options,
                onSearchChange = viewModel::onSearchChange,
                onAttributeSelected = viewModel::onAttributeSelected,
                onWeaponSelected = viewModel::onWeaponSelected,
                onRaritySelected = viewModel::onRaritySelected,
            )
            ResonatorListBody(
                state = state,
                filter = filter,
                favorites = favorites,
                onOpen = onOpenResonator,
                onToggleFavorite = viewModel::toggleFavorite,
                onRetry = viewModel::retry,
                onClearFilters = viewModel::clearFilters,
            )
        }
        SnackbarHost(snackbar, Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun ResonatorListBody(
    state: UiState<List<Resonator>>,
    filter: ResonatorFilter,
    favorites: Set<String>,
    onOpen: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRetry: () -> Unit,
    onClearFilters: () -> Unit,
) {
    when (state) {
        UiState.Loading -> LoadingView()
        is UiState.Error -> ErrorView(state.message, onRetry)
        is UiState.Success -> if (state.data.isEmpty()) {
            EmptyView(
                message = "Ningún resonador coincide con la búsqueda.",
                actionLabel = if (filter.isActive) "Limpiar filtros" else null,
                onAction = onClearFilters,
            )
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(150.dp),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(state.data, key = { it.id }) { resonator ->
                    ResonatorCard(
                        resonator = resonator,
                        isFavorite = resonator.id in favorites,
                        onClick = { onOpen(resonator.id) },
                        onToggleFavorite = { onToggleFavorite(resonator.id) },
                    )
                }
            }
        }
    }
}
