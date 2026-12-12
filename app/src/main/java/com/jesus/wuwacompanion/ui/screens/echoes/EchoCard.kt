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
import androidx.compose.material.icons.rounded.Star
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
import com.jesus.wuwacompanion.model.EchoEffect
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.ui.theme.rarityColor

/** Tarjeta de eco. Al pulsarla muestra HP/ATK/DEF, descripción y bonos de conjunto. */
@Composable
fun EchoCard(echo: Echo, modifier: Modifier = Modifier, initiallyExpanded: Boolean = false) {
    var expanded by rememberSaveable(echo.id) { mutableStateOf(initiallyExpanded) }
    GlowCard(modifier.fillMaxWidth().animateContentSize(), accent = rarityColor(echo.rarity), onClick = { expanded = !expanded }) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteImage(echo.imageUrl, echo.name, Modifier.size(if (expanded) 72.dp else 48.dp), contentScale = ContentScale.Fit)
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(echo.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                RarityStars(echo.rarity, size = 12.dp)
                if (expanded) {
                    echo.stats?.let { stats ->
                        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            StatPill("HP", stats.hp)
                            StatPill("ATK", stats.atk)
                            StatPill("DEF", stats.def)
                        }
                    }
                }
            }
            Icon(
                if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = if (expanded) "Contraer" else "Desplegar",
                tint = TextSecondary,
            )
        }
        if (expanded) {
            Column(Modifier.padding(start = 12.dp, end = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (echo.description.isNotBlank()) {
                    Text(echo.description, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
                echo.effects.forEach { EffectLine(it) }
            }
        }
    }
}

@Composable
private fun EffectLine(effect: EchoEffect) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(Icons.Rounded.Star, contentDescription = null, tint = Gold, modifier = Modifier.size(14.dp).padding(top = 2.dp))
        Text(
            "${effect.pieces} piezas: ${effect.description}",
            style = MaterialTheme.typography.bodySmall,
            color = TextPrimary,
            modifier = Modifier.padding(start = 6.dp),
        )
    }
}

@Composable
private fun StatPill(label: String, value: Int?) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        Text(value?.toString() ?: "-", style = MaterialTheme.typography.titleMedium, color = Cyan)
    }
}
