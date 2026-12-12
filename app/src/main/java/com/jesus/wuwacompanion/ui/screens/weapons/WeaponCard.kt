package com.jesus.wuwacompanion.ui.screens.weapons

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Weapon
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.ui.theme.rarityColor

/** Fila de arma: imagen, nombre, rareza y tipo, ATK máximo y flecha. */
@Composable
fun WeaponCard(weapon: Weapon, onClick: () -> Unit, modifier: Modifier = Modifier) {
    GlowCard(modifier.fillMaxWidth(), accent = rarityColor(weapon.rarity), onClick = onClick) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteImage(weapon.imageUrl, weapon.name, Modifier.size(64.dp), contentScale = ContentScale.Fit)
            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                Text(weapon.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RarityStars(weapon.rarity, size = 12.dp)
                    Text(weapon.type, style = MaterialTheme.typography.bodySmall, color = TextSecondary, modifier = Modifier.padding(start = 8.dp))
                }
            }
            weapon.stats?.maxAtk?.let {
                Column(horizontalAlignment = Alignment.End) {
                    Text("ATK", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    Text(it.toString(), style = MaterialTheme.typography.titleLarge, color = Cyan)
                }
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = TextSecondary, modifier = Modifier.padding(start = 4.dp))
        }
    }
}
