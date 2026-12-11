package com.jesus.wuwacompanion.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Destinos de Navigation 3. Cada uno es una clave serializable que se guarda en la pila
 * (sobrevive a la rotación y a la muerte del proceso). Los detalles llevan su id.
 */
@Serializable data object SplashRoute : NavKey
@Serializable data object LoginRoute : NavKey
@Serializable data object RegisterRoute : NavKey
@Serializable data object DashboardRoute : NavKey
@Serializable data object ResonatorListRoute : NavKey
@Serializable data class ResonatorDetailRoute(val resonatorId: String) : NavKey
@Serializable data object WeaponListRoute : NavKey
@Serializable data class WeaponDetailRoute(val weaponId: String) : NavKey
@Serializable data object EchoListRoute : NavKey
@Serializable data object ProfileRoute : NavKey
