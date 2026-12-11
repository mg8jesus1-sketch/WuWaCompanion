package com.jesus.wuwacompanion.ui.screens.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Attribute
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.navigation.TopLevelDestination
import com.jesus.wuwacompanion.ui.components.AttributeBadge
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.theme.attributeColor

/** Contador que abre su sección al pulsarlo. */
@Composable
fun StatTile(
    label: String,
    count: Int,
    destination: TopLevelDestination,
    onOpen: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    GlowCard(modifier = modifier, onClick = { onOpen(destination) }) {
        Column(Modifier.padding(12.dp)) {
            Text(count.toString(), style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
            Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
fun FeaturedResonatorCard(resonator: Resonator, onClick: () -> Unit, modifier: Modifier = Modifier) {
    GlowCard(modifier = modifier, accent = attributeColor(resonator.attribute), onClick = onClick) {
        RemoteImage(resonator.imageUrl, resonator.name, Modifier.fillMaxWidth().aspectRatio(0.8f))
        Column(Modifier.padding(10.dp)) {
            Text(resonator.name, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            RarityStars(resonator.rarity, size = 12.dp)
        }
    }
}

@Composable
fun AttributeRow(attribute: Attribute, modifier: Modifier = Modifier) {
    GlowCard(modifier = modifier.fillMaxWidth(), accent = attributeColor(attribute.name)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteImage(attribute.imageUrl, attribute.name, Modifier.size(40.dp), contentScale = ContentScale.Fit)
            Column(Modifier.padding(start = 12.dp)) {
                AttributeBadge(attribute.name)
                Text(
                    attribute.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}
