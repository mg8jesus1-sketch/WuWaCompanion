package com.jesus.wuwacompanion.ui.screens.weapons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.EmptyView
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.FilterRow
import com.jesus.wuwacompanion.ui.components.LoadingView
import com.jesus.wuwacompanion.ui.components.SearchField
import com.jesus.wuwacompanion.ui.components.WuWaTopBar
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.WeaponListViewModel

@Composable
fun WeaponListScreen(
    onOpenWeapon: (String) -> Unit,
    viewModel: WeaponListViewModel = viewModel(factory = WeaponListViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val search by viewModel.search.collectAsStateWithLifecycle()
    val types by viewModel.types.collectAsStateWithLifecycle()
    val selectedType by viewModel.selectedType.collectAsStateWithLifecycle()

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        WuWaTopBar("Armas")
        SearchField(search, viewModel::onSearchChange, "Buscar arma", Modifier.padding(horizontal = 16.dp))
        FilterRow(types, selectedType, viewModel::onTypeSelected, label = { it }, allLabel = "Todas")
        when (val s = state) {
            UiState.Loading -> LoadingView()
            is UiState.Error -> ErrorView(s.message, viewModel::retry)
            is UiState.Success -> if (s.data.isEmpty()) {
                EmptyView("Ninguna arma coincide con la búsqueda.")
            } else {
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(s.data, key = { it.id }) { weapon ->
                        WeaponCard(weapon, onClick = { onOpenWeapon(weapon.id) })
                    }
                }
            }
        }
    }
}
