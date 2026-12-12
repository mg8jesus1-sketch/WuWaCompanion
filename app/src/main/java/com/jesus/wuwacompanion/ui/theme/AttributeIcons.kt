package com.jesus.wuwacompanion.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cyclone
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.ui.graphics.vector.ImageVector

/** Icono de Material para cada atributo. Es solo presentación, no viene de la API. */
fun attributeIcon(attribute: String): ImageVector = when (attribute.lowercase()) {
    "aero" -> Icons.Rounded.Air
    "electro" -> Icons.Rounded.Bolt
    "fusion" -> Icons.Rounded.LocalFireDepartment
    "glacio" -> Icons.Rounded.AcUnit
    "havoc" -> Icons.Rounded.Cyclone
    "spectro" -> Icons.Rounded.WbSunny
    else -> Icons.Rounded.AutoAwesome
}
