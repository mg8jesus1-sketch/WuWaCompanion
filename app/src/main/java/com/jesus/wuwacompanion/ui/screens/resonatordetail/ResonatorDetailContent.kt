package com.jesus.wuwacompanion.ui.screens.resonatordetail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.Skill
import com.jesus.wuwacompanion.ui.components.AttributeBadge
import com.jesus.wuwacompanion.ui.components.GlowCard
import com.jesus.wuwacompanion.ui.components.RarityStars
import com.jesus.wuwacompanion.ui.components.RemoteImage
import com.jesus.wuwacompanion.ui.components.SectionHeader
import com.jesus.wuwacompanion.ui.components.StatRow
import com.jesus.wuwacompanion.ui.components.WeaponBadge
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.Violet
import com.jesus.wuwacompanion.ui.theme.attributeColor

/** Ficha completa: imagen destacada, datos, cita, descripción y habilidades si existen. */
@Composable
fun ResonatorDetailContent(resonator: Resonator) {
    val accent = attributeColor(resonator.attribute)
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(Modifier.fillMaxWidth().height(420.dp)) {
            RemoteImage(resonator.imageUrl, resonator.name, Modifier.fillMaxSize())
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Night))))
            Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                RarityStars(resonator.rarity, size = 18.dp)
                Text(resonator.name, style = MaterialTheme.typography.displaySmall.copy(letterSpacing = androidx.compose.ui.unit.TextUnit.Unspecified), color = com.jesus.wuwacompanion.ui.theme.TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    AttributeBadge(resonator.attribute)
                    WeaponBadge(resonator.weapon)
                }
            }
        }
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (resonator.quote.isNotBlank()) {
                Text(
                    "“${resonator.quote}”",
                    style = MaterialTheme.typography.bodyLarge,
                    fontStyle = FontStyle.Italic,
                    color = Violet,
                )
            }
            SectionHeader("Datos")
            GlowCard(Modifier.fillMaxWidth(), accent = accent) {
                Column(Modifier.padding(16.dp)) {
                    StatRow("Atributo", resonator.attribute)
                    StatRow("Arma", resonator.weapon)
                    StatRow("Rareza", "${resonator.rarity}★")
                    StatRow("Clase", resonator.resonatorClass)
                    StatRow("Cumpleaños", resonator.birthday)
                    if (resonator.version.isNotBlank()) StatRow("Versión", resonator.version)
                }
            }
            if (resonator.description.isNotBlank()) {
                SectionHeader("Descripción")
                Text(resonator.description, style = MaterialTheme.typography.bodyMedium, color = com.jesus.wuwacompanion.ui.theme.TextSecondary)
            }
            SectionHeader("Habilidades")
            if (resonator.skills.isEmpty()) {
                Text(
                    "La API todavía no tiene habilidades registradas para este resonador.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                resonator.skills.forEach { SkillCard(it) }
            }
        }
    }
}

@Composable
private fun SkillCard(skill: Skill) {
    GlowCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(skill.type.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            Text(skill.name, style = MaterialTheme.typography.titleMedium)
            Text(skill.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
