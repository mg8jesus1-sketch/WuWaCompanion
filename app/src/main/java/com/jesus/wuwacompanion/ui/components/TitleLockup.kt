package com.jesus.wuwacompanion.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary

/** Título de la app: "MAREAS DEL API", ornamento dorado y "Ruinas y Resonancias". */
@Composable
fun TitleLockup(modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "MAREAS DEL API",
            style = MaterialTheme.typography.displaySmall.copy(
                brush = Brush.verticalGradient(listOf(TextPrimary, Color(0xFFC9CDE0))),
                letterSpacing = 1.sp,
            ),
        )
        Row(Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(96.dp).height(1.dp).background(Brush.horizontalGradient(listOf(Color.Transparent, Gold))))
            Icon(Icons.Rounded.Diamond, contentDescription = null, tint = Gold, modifier = Modifier.padding(horizontal = 8.dp).size(14.dp))
            Box(Modifier.width(96.dp).height(1.dp).background(Brush.horizontalGradient(listOf(Gold, Color.Transparent))))
        }
        Text(
            "Ruinas y Resonancias",
            style = TextStyle(fontFamily = FontFamily.Serif, fontSize = 18.sp, letterSpacing = 3.sp),
            color = TextSecondary,
        )
    }
}
