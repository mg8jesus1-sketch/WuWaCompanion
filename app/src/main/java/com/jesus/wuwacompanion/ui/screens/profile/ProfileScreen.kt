package com.jesus.wuwacompanion.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.SectionHeader
import com.jesus.wuwacompanion.ui.components.WuWaTopBar
import com.jesus.wuwacompanion.uistate.UiState
import com.jesus.wuwacompanion.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    onOpenResonator: (String) -> Unit,
    onLoggedOut: () -> Unit,
    viewModel: ProfileViewModel = viewModel(factory = ProfileViewModel.Factory),
) {
    val user by viewModel.user.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()

    LazyColumn(contentPadding = PaddingValues(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { WuWaTopBar("Perfil") }
        item { UserHeader(user, Modifier.padding(horizontal = 16.dp)) }
        item { SectionHeader("Favoritos", Modifier.padding(horizontal = 16.dp)) }
        when (val s = favorites) {
            UiState.Loading -> item { CircularProgressIndicator(Modifier.padding(16.dp)) }
            is UiState.Error -> item {
                Text(s.message, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(horizontal = 16.dp))
                TextButton(onClick = viewModel::loadFavorites, modifier = Modifier.padding(horizontal = 8.dp)) { Text("Reintentar") }
            }
            is UiState.Success -> if (s.data.isEmpty()) {
                item {
                    Text(
                        "Aún no tienes favoritos. Pulsa el corazón en cualquier resonador.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
            } else {
                items(s.data, key = { it.id }) { resonator ->
                    FavoriteRow(
                        resonator = resonator,
                        onOpen = { onOpenResonator(resonator.id) },
                        onRemove = { viewModel.removeFavorite(resonator.id) },
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                }
            }
        }
        item { SectionHeader("Configuración", Modifier.padding(horizontal = 16.dp)) }
        item { SettingsCard(apiUrl = viewModel.apiUrl, appVersion = viewModel.appVersion, modifier = Modifier.padding(horizontal = 16.dp)) }
        item {
            OutlinedButton(
                onClick = { viewModel.logout(onLoggedOut) },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            ) {
                Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                Text("Cerrar sesión")
            }
        }
    }
}
