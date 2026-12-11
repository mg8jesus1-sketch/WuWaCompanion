package com.jesus.wuwacompanion.ui.screens.echoes

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Echo
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.theme.rarityColor

/** Tarjeta de eco que se despliega para mostrar estadísticas y bonos de conjunto. */
@Composable
fun EchoCard(echo: Echo, modifier: Modifier = Modifier) {
    var expanded by rememberSaveable(echo.id) { mutableStateOf(false) }
    GlowCard(modifier.fillMaxWidth().animateContentSize(), accent = rarityColor(echo.rarity), onClick = { expanded = !expanded }) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteImage(echo.imageUrl, echo.name, Modifier.size(64.dp), contentScale = ContentScale.Fit)
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(echo.name, style = MaterialTheme.typography.titleMedium)
                RarityStars(echo.rarity, size = 12.dp)
            }
            Icon(if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, contentDescription = null)
        }
        echo.stats?.let { stats ->
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                StatPill("HP", stats.hp)
                StatPill("ATK", stats.atk)
                StatPill("DEF", stats.def)
            }
        }
        if (expanded) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (echo.description.isNotBlank()) {
                    Text(echo.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                echo.effects.forEach { effect ->
                    Text("${effect.pieces} piezas", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    Text(effect.description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        } else {
            Column(Modifier.padding(6.dp)) {}
        }
    }
}

@Composable
private fun StatPill(label: String, value: Int?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value?.toString() ?: "-", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    }
}
