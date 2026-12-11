package com.jesus.wuwacompanion.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

/** Secciones de la barra de navegación inferior. */
enum class TopLevelDestination(val route: NavKey, val label: String, val icon: ImageVector) {
    Home(DashboardRoute, "Inicio", Icons.Rounded.Home),
    Resonators(ResonatorListRoute, "Resonadores", Icons.Rounded.Groups),
    Weapons(WeaponListRoute, "Armas", Icons.Rounded.Shield),
    Echoes(EchoListRoute, "Ecos", Icons.Rounded.GraphicEq),
    Profile(ProfileRoute, "Perfil", Icons.Rounded.Person),
    ;

    companion object {
        fun of(route: NavKey?): TopLevelDestination? = entries.firstOrNull { it.route == route }
    }
}
