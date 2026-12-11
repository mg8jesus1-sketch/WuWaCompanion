package com.jesus.wuwacompanion.ui.screens.resonatordetail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.FavoriteButton
import com.jesus.wuwacompanion.ui.components.LoadingView
import com.jesus.wuwacompanion.ui.components.WuWaTopBar
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.ResonatorDetailViewModel

@Composable
fun ResonatorDetailScreen(
    resonatorId: String,
    onBack: () -> Unit,
    viewModel: ResonatorDetailViewModel = viewModel(
        key = "resonator-$resonatorId",
        factory = ResonatorDetailViewModel.factory(resonatorId),
    ),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavorite.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(Unit) { viewModel.messages.collect { snackbar.showSnackbar(it) } }

    Box(Modifier.fillMaxSize()) {
        Column {
            WuWaTopBar(
                title = (state as? UiState.Success)?.data?.name ?: "Resonador",
                onBack = onBack,
                actions = {
                    if (state is UiState.Success) FavoriteButton(isFavorite, viewModel::toggleFavorite)
                },
            )
            when (val s = state) {
                UiState.Loading -> LoadingView()
                is UiState.Error -> ErrorView(s.message, onRetry = viewModel::load)
                is UiState.Success -> ResonatorDetailContent(s.data)
            }
        }
        SnackbarHost(snackbar, Modifier.align(Alignment.BottomCenter))
    }
}
