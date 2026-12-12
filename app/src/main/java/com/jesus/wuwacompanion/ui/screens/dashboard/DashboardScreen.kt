package com.jesus.wuwacompanion.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.navigation.TopLevelDestination
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.LoadingView
import com.jesus.wuwacompanion.ui.components.SectionHeader
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.Violet
import com.jesus.wuwacompanion.uistate.DashboardData
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.DashboardViewModel
import androidx.compose.ui.graphics.Color

@Composable
fun DashboardScreen(
    onOpenResonator: (String) -> Unit,
    onOpenSection: (TopLevelDestination) -> Unit,
    viewModel: DashboardViewModel = viewModel(factory = DashboardViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    when (val s = state) {
        UiState.Loading -> LoadingView()
        is UiState.Error -> ErrorView(s.message, onRetry = viewModel::load)
        is UiState.Success -> DashboardContent(s.data, onOpenResonator, onOpenSection)
    }
}

@Composable
internal fun DashboardContent(
    data: DashboardData,
    onOpenResonator: (String) -> Unit,
    onOpenSection: (TopLevelDestination) -> Unit,
) {
    LazyColumn(contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item { HeroHeader(username = data.username, imageUrl = data.featured.firstOrNull()?.imageUrl) }
        item {
            Row(Modifier.padding(horizontal = 16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatTile("Resonadores", data.resonatorCount, Icons.Rounded.AutoAwesome, Violet, TopLevelDestination.Resonators, onOpenSection, Modifier.weight(1f))
                StatTile("Armas", data.weaponCount, Icons.Rounded.Shield, Cyan, TopLevelDestination.Weapons, onOpenSection, Modifier.weight(1f))
                StatTile("Ecos", data.echoCount, Icons.Rounded.GraphicEq, Color(0xFF4DE3C2), TopLevelDestination.Echoes, onOpenSection, Modifier.weight(1f))
            }
        }
        if (data.featured.isNotEmpty()) {
            item {
                SectionHeader(
                    "Resonadores destacados",
                    Modifier.padding(horizontal = 16.dp),
                    actionLabel = "Ver todos",
                    onAction = { onOpenSection(TopLevelDestination.Resonators) },
                )
            }
            item {
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(data.featured, key = { it.id }) { resonator ->
                        FeaturedResonatorCard(resonator, onClick = { onOpenResonator(resonator.id) }, modifier = Modifier.width(132.dp))
                    }
                }
            }
        }
        if (data.attributes.isNotEmpty()) {
            item { SectionHeader("Atributos", Modifier.padding(horizontal = 16.dp)) }
            items(data.attributes, key = { it.id }) { attribute ->
                AttributeRow(attribute, Modifier.padding(horizontal = 16.dp))
            }
        }
    }
}
