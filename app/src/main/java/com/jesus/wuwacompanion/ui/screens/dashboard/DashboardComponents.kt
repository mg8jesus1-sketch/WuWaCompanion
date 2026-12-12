package com.jesus.wuwacompanion.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Attribute
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.navigation.TopLevelDestination
import com.jesus.wuwacompanion.ui.components.AttributeBadge
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.ui.theme.attributeColor
import com.jesus.wuwacompanion.ui.theme.attributeIcon

/** Cabecera con saludo e imagen de un resonador destacado que se funde con el fondo. */
@Composable
fun HeroHeader(username: String, imageUrl: String?, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().height(220.dp)) {
        RemoteImage(imageUrl, contentDescription = null, modifier = Modifier.fillMaxHeight().fillMaxWidth(0.62f).align(Alignment.TopEnd))
        Box(
            Modifier.fillMaxSize().background(
                Brush.horizontalGradient(0f to Night, 0.45f to Night.copy(alpha = 0.7f), 1f to Color.Transparent),
            ),
        )
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0.6f to Color.Transparent, 1f to Night)))
        Column(Modifier.align(Alignment.CenterStart).padding(start = 20.dp)) {
            Text("BIENVENIDO,", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            Text(username.ifBlank { "Rover" }, style = MaterialTheme.typography.headlineLarge, color = TextPrimary)
            Ornament(Modifier.padding(top = 6.dp))
        }
    }
}

/** Contador con icono que abre su sección. */
@Composable
fun StatTile(
    label: String,
    count: Int,
    icon: ImageVector,
    accent: Color,
    destination: TopLevelDestination,
    onOpen: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    GlowCard(modifier = modifier, accent = accent, onClick = { onOpen(destination) }) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
                Text(count.toString(), style = MaterialTheme.typography.headlineSmall, color = TextPrimary, modifier = Modifier.padding(start = 8.dp))
            }
            Text(label, style = MaterialTheme.typography.bodySmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

/** Tarjeta vertical con imagen completa y nombre y estrellas sobre ella. */
@Composable
fun FeaturedResonatorCard(resonator: Resonator, onClick: () -> Unit, modifier: Modifier = Modifier) {
    GlowCard(modifier = modifier, accent = attributeColor(resonator.attribute), onClick = onClick) {
        Box(Modifier.fillMaxWidth().aspectRatio(0.66f)) {
            RemoteImage(resonator.imageUrl, resonator.name, Modifier.fillMaxSize())
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0.55f to Color.Transparent, 1f to Night)))
            Column(Modifier.align(Alignment.BottomStart).padding(8.dp)) {
                Text(resonator.name, style = MaterialTheme.typography.titleSmall, color = TextPrimary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                RarityStars(resonator.rarity, size = 11.dp)
            }
        }
    }
}

/** Fila de atributo: icono en círculo luminoso, etiqueta y descripción. */
@Composable
fun AttributeRow(attribute: Attribute, modifier: Modifier = Modifier) {
    val color = attributeColor(attribute.name)
    GlowCard(modifier = modifier.fillMaxWidth(), accent = color) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(44.dp)
                    .background(color.copy(alpha = 0.08f), CircleShape)
                    .border(1.dp, color.copy(alpha = 0.7f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(attributeIcon(attribute.name), contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            }
            Column(Modifier.padding(start = 12.dp)) {
                AttributeBadge(attribute.name)
                Text(
                    attribute.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

/** Línea decorativa con un rombo central, bajo el saludo. */
@Composable
private fun Ornament(modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.width(48.dp).height(1.dp).background(Gold.copy(alpha = 0.7f)))
        Icon(Icons.Rounded.Diamond, contentDescription = null, tint = Gold, modifier = Modifier.padding(horizontal = 6.dp).size(12.dp))
        Box(Modifier.width(48.dp).height(1.dp).background(Gold.copy(alpha = 0.7f)))
    }
}
