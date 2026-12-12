package com.jesus.wuwacompanion.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.jesus.wuwacompanion.R

/**
 * Cinzel (licencia SIL OFL, ver licenses/Cinzel-OFL.txt): serif clásica para títulos,
 * etiquetas y botones. Es una fuente variable; cada peso fija su eje "wght".
 */
@OptIn(ExperimentalTextApi::class)
val Cinzel = FontFamily(
    Font(R.font.cinzel, FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.cinzel, FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.cinzel, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700))),
)

/** Serif del sistema para textos largos: legible en tamaños pequeños. */
private val BodySerif = FontFamily.Serif

private val base = Typography()

private fun TextStyle.title(weight: FontWeight, spacing: Float) =
    copy(fontFamily = Cinzel, fontWeight = weight, letterSpacing = spacing.sp)

private fun TextStyle.body() = copy(fontFamily = BodySerif)

/** Títulos en Cinzel con letras espaciadas y cuerpo en serif, como en la referencia. */
val WuWaTypography = Typography(
    displayLarge = base.displayLarge.title(FontWeight.Bold, 1f),
    displayMedium = base.displayMedium.title(FontWeight.Bold, 1f),
    displaySmall = base.displaySmall.title(FontWeight.Bold, 1f),
    headlineLarge = base.headlineLarge.title(FontWeight.Bold, 1f),
    headlineMedium = base.headlineMedium.title(FontWeight.Bold, 1f),
    headlineSmall = base.headlineSmall.title(FontWeight.SemiBold, 1f),
    titleLarge = base.titleLarge.title(FontWeight.SemiBold, 0.5f),
    titleMedium = base.titleMedium.title(FontWeight.SemiBold, 0.3f),
    titleSmall = base.titleSmall.title(FontWeight.SemiBold, 0.3f),
    bodyLarge = base.bodyLarge.body(),
    bodyMedium = base.bodyMedium.body(),
    bodySmall = base.bodySmall.body(),
    labelLarge = base.labelLarge.title(FontWeight.SemiBold, 2f),
    labelMedium = base.labelMedium.title(FontWeight.SemiBold, 1.5f),
    labelSmall = base.labelSmall.copy(fontFamily = Cinzel, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, letterSpacing = 2.5.sp),
)
