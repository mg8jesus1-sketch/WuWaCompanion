package com.jesus.wuwacompanion.ui.screens.weapondetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.model.Weapon
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.LoadingView
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.components.SectionHeader
import com.jesus.wuwacompanion.ui.components.StatRow
import com.jesus.wuwacompanion.ui.components.WuWaTopBar
import com.jesus.wuwacompanion.ui.theme.rarityColor
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.WeaponDetailViewModel

@Composable
fun WeaponDetailScreen(
    weaponId: String,
    onBack: () -> Unit,
    viewModel: WeaponDetailViewModel = viewModel(key = "weapon-$weaponId", factory = WeaponDetailViewModel.factory(weaponId)),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Column {
        WuWaTopBar((state as? UiState.Success)?.data?.name ?: "Arma", onBack = onBack)
        when (val s = state) {
            UiState.Loading -> LoadingView()
            is UiState.Error -> ErrorView(s.message, viewModel::load)
            is UiState.Success -> WeaponDetailContent(s.data)
        }
    }
}

@Composable
private fun WeaponDetailContent(weapon: Weapon) {
    val accent = rarityColor(weapon.rarity)
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        GlowCard(Modifier.fillMaxWidth(), accent = accent) {
            RemoteImage(weapon.imageUrl, weapon.name, Modifier.fillMaxWidth().height(220.dp).padding(16.dp), contentScale = ContentScale.Fit)
        }
        RarityStars(weapon.rarity, size = 20.dp)
        Text(weapon.name, style = MaterialTheme.typography.headlineSmall)
        SectionHeader("Estadísticas", Modifier.fillMaxWidth())
        GlowCard(Modifier.fillMaxWidth(), accent = accent) {
            Column(Modifier.padding(16.dp)) {
                StatRow("Tipo", weapon.type)
                weapon.stats?.baseAtk?.let { StatRow("ATK base", it.toString()) }
                weapon.stats?.maxAtk?.let { StatRow("ATK máximo", it.toString()) }
                weapon.stats?.subStat?.let { sub ->
                    StatRow(sub, weapon.stats.subStatValue?.let { "%.1f%%".format(it) } ?: "-")
                }
                weapon.signatureResonator?.let { StatRow("Resonador exclusivo", it) }
                if (weapon.availability.isNotBlank()) StatRow("Obtención", weapon.availability)
                if (weapon.version.isNotBlank()) StatRow("Versión", weapon.version)
            }
        }
        if (weapon.description.isNotBlank()) {
            SectionHeader("Descripción", Modifier.fillMaxWidth())
            Text(weapon.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
