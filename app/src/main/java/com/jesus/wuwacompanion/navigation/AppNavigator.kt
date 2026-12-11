package com.jesus.wuwacompanion.navigation

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

/**
 * Operaciones sobre la pila de Navigation 3. La pila es la única fuente de verdad
 * de la navegación; las pantallas solo llaman a estos métodos.
 */
class AppNavigator(val backStack: NavBackStack<NavKey>) {

    val current: NavKey? get() = backStack.lastOrNull()

    fun navigate(route: NavKey) {
        backStack.add(route)
    }

    fun goBack() {
        if (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
    }

    /** Sustituye toda la pila (por ejemplo, tras login o logout). */
    fun resetTo(route: NavKey) {
        backStack.clear()
        backStack.add(route)
    }

    /** Cambia de sección inferior: Inicio queda siempre en la base de la pila. */
    fun switchTab(destination: TopLevelDestination) {
        backStack.clear()
        backStack.add(DashboardRoute)
        if (destination.route != DashboardRoute) backStack.add(destination.route)
    }
}
