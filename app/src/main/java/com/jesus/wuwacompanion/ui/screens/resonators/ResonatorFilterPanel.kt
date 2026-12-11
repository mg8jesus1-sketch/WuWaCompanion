package com.jesus.wuwacompanion.ui.screens.resonators

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.ResonatorFilter
import com.jesus.wuwacompanion.ui.components.FilterRow
import com.jesus.wuwacompanion.ui.components.SearchField
import com.jesus.wuwacompanion.uistate.ResonatorFilterOptions

/** Buscador y filtros por atributo, arma y rareza. Las opciones vienen de la API. */
@Composable
fun ResonatorFilterPanel(
    filter: ResonatorFilter,
    options: ResonatorFilterOptions,
    onSearchChange: (String) -> Unit,
    onAttributeSelected: (String?) -> Unit,
    onWeaponSelected: (String?) -> Unit,
    onRaritySelected: (Int?) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SearchField(filter.search, onSearchChange, "Buscar resonador", Modifier.padding(horizontal = 16.dp))
        FilterRow(options.attributes, filter.attribute, onAttributeSelected, label = { it }, allLabel = "Atributo")
        FilterRow(options.weapons, filter.weapon, onWeaponSelected, label = { it }, allLabel = "Arma")
        FilterRow(options.rarities, filter.rarity, onRaritySelected, label = { "$it★" }, allLabel = "Rareza")
    }
}
