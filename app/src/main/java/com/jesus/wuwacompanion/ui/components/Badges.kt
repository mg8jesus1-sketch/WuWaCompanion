package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.attributeColor
import com.jesus.wuwacompanion.ui.theme.rarityColor

/** Estrellas de rareza (4 o 5 estrellas). */
@Composable
fun RarityStars(rarity: Int, modifier: Modifier = Modifier, size: Dp = 14.dp) {
    Row(modifier) {
        repeat(rarity.coerceIn(0, 5)) {
            Icon(Icons.Rounded.Star, contentDescription = null, tint = rarityColor(rarity), modifier = Modifier.size(size))
        }
    }
}

/** Etiqueta con el color del atributo (Aero, Fusion...). */
@Composable
fun AttributeBadge(attribute: String, modifier: Modifier = Modifier) {
    TagChip(text = attribute, color = attributeColor(attribute), modifier = modifier, dot = true)
}

/** Etiqueta pequeña con borde de color. */
@Composable
fun TagChip(text: String, color: Color, modifier: Modifier = Modifier, dot: Boolean = false) {
    Row(
        modifier = modifier
            .border(1.dp, color.copy(alpha = 0.6f), RoundedCornerShape(50))
            .background(color.copy(alpha = 0.12f), RoundedCornerShape(50))
            .padding(horizontal = 8.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (dot) {
            androidx.compose.foundation.layout.Box(
                Modifier
                    .padding(end = 4.dp)
                    .size(6.dp)
                    .background(color, CircleShape),
            )
        }
        Text(text.uppercase(), style = MaterialTheme.typography.labelSmall, color = color)
    }
}
