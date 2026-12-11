package com.jesus.wuwacompanion.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.User
import com.jesus.wuwacompanion.ui.components.AttributeBadge
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.components.StatRow
import com.jesus.wuwacompanion.ui.theme.attributeColor

@Composable
fun UserHeader(user: User?, modifier: Modifier = Modifier) {
    GlowCard(modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(56.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Text(user?.username?.take(1)?.uppercase() ?: "?", style = MaterialTheme.typography.headlineSmall)
            }
            Column(Modifier.padding(start = 16.dp)) {
                Text(user?.username ?: "—", style = MaterialTheme.typography.titleLarge)
                Text(user?.email.orEmpty(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun FavoriteRow(resonator: Resonator, onOpen: () -> Unit, onRemove: () -> Unit, modifier: Modifier = Modifier) {
    GlowCard(modifier.fillMaxWidth(), accent = attributeColor(resonator.attribute), onClick = onOpen) {
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteImage(resonator.imageUrl, resonator.name, Modifier.size(48.dp).clip(CircleShape))
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(resonator.name, style = MaterialTheme.typography.titleMedium)
                AttributeBadge(resonator.attribute)
            }
            IconButton(onClick = onRemove) { Icon(Icons.Rounded.Close, contentDescription = "Quitar de favoritos") }
        }
    }
}

@Composable
fun SettingsCard(apiUrl: String, appVersion: String, modifier: Modifier = Modifier) {
    GlowCard(modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            StatRow("Servidor", apiUrl)
            StatRow("Versión de la app", appVersion)
            StatRow("Tema", "Oscuro")
        }
    }
}
