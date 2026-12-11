package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Fila deslizable de chips de filtro con la opción "Todos".
 * Seleccionar el chip activo lo desmarca.
 */
@Composable
fun <T> FilterRow(
    options: List<T>,
    selected: T?,
    onSelected: (T?) -> Unit,
    label: (T) -> String,
    modifier: Modifier = Modifier,
    allLabel: String = "Todos",
) {
    if (options.isEmpty()) return
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        item { FilterChip(selected = selected == null, onClick = { onSelected(null) }, label = { Text(allLabel) }) }
        items(options) { option ->
            FilterChip(
                selected = option == selected,
                onClick = { onSelected(if (option == selected) null else option) },
                label = { Text(label(option)) },
            )
        }
    }
}
