package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.attributeColor
import com.jesus.wuwacompanion.ui.theme.attributeIcon

/** Estrellas doradas de rareza. */
@Composable
fun RarityStars(rarity: Int, modifier: Modifier = Modifier, size: Dp = 14.dp) {
    Row(modifier) {
        repeat(rarity.coerceIn(0, 5)) {
            Icon(Icons.Rounded.Star, contentDescription = null, tint = Gold, modifier = Modifier.size(size))
        }
    }
}

/** Etiqueta con el icono y el color del atributo (Aero, Fusion...). */
@Composable
fun AttributeBadge(attribute: String, modifier: Modifier = Modifier) {
    TagChip(text = attribute, color = attributeColor(attribute), modifier = modifier, icon = attributeIcon(attribute))
}

/** Etiqueta dorada para el tipo de arma. */
@Composable
fun WeaponBadge(weapon: String, modifier: Modifier = Modifier) {
    TagChip(text = weapon, color = Gold, modifier = modifier, icon = Icons.Rounded.Star)
}

/** Etiqueta en forma de píldora con borde de color e icono opcional. */
@Composable
fun TagChip(text: String, color: Color, modifier: Modifier = Modifier, icon: ImageVector? = null) {
    Row(
        modifier = modifier
            .border(1.dp, color.copy(alpha = 0.8f), RoundedCornerShape(50))
            .background(color.copy(alpha = 0.16f), RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.padding(end = 4.dp).size(12.dp))
        }
        Text(text.uppercase(), style = MaterialTheme.typography.labelSmall, color = color)
    }
}
