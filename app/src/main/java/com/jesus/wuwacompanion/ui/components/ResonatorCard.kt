package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.attributeColor

/** Tarjeta vertical de resonador: imagen destacada, nombre, rareza y atributo. */
@Composable
fun ResonatorCard(
    resonator: Resonator,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    GlowCard(modifier = modifier, accent = attributeColor(resonator.attribute), onClick = onClick) {
        Box(Modifier.fillMaxWidth().aspectRatio(0.75f)) {
            RemoteImage(resonator.imageUrl, resonator.name, Modifier.fillMaxSize())
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent, Night.copy(alpha = 0.97f)))),
            )
            FavoriteButton(isFavorite, onToggleFavorite, Modifier.align(Alignment.TopEnd))
            Column(Modifier.align(Alignment.BottomStart).padding(10.dp)) {
                RarityStars(resonator.rarity, size = 12.dp)
                Text(
                    resonator.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = com.jesus.wuwacompanion.ui.theme.TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    AttributeBadge(resonator.attribute)
                    if (resonator.weapon != "Unknown") WeaponBadge(resonator.weapon)
                }
            }
        }
    }
}
