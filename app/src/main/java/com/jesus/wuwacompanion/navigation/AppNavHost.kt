package com.jesus.wuwacompanion.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.CyanDim
import com.jesus.wuwacompanion.ui.theme.NightOutline
import com.jesus.wuwacompanion.ui.theme.NightSurface
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.jesus.wuwacompanion.ui.components.WuWaBackground
import com.jesus.wuwacompanion.ui.screens.dashboard.DashboardScreen
import com.jesus.wuwacompanion.ui.screens.echoes.EchoListScreen
import com.jesus.wuwacompanion.ui.screens.login.LoginScreen
import com.jesus.wuwacompanion.ui.screens.profile.ProfileScreen
import com.jesus.wuwacompanion.ui.screens.register.RegisterScreen
import com.jesus.wuwacompanion.ui.screens.resonatordetail.ResonatorDetailScreen
import com.jesus.wuwacompanion.ui.screens.resonators.ResonatorListScreen
import com.jesus.wuwacompanion.ui.screens.splash.SplashScreen
import com.jesus.wuwacompanion.ui.screens.weapondetail.WeaponDetailScreen
import com.jesus.wuwacompanion.ui.screens.weapons.WeaponListScreen

/**
 * Raíz de la navegación con Navigation 3. Muestra la barra inferior solo en las
 * secciones principales y asocia cada clave de ruta con su pantalla.
 * Cada entrada tiene su propio ViewModelStore gracias al decorador de lifecycle.
 */
@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(SplashRoute)
    val navigator = remember(backStack) { AppNavigator(backStack) }
    val currentTab = TopLevelDestination.of(backStack.lastOrNull())

    WuWaBackground {
        Scaffold(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground,
            bottomBar = {
                if (currentTab != null) WuWaBottomBar(currentTab, navigator::switchTab)
            },
        ) { padding ->
            NavDisplay(
                backStack = backStack,
                modifier = Modifier.padding(padding),
                onBack = navigator::goBack,
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
                entryProvider = entryProvider {
                    entry<SplashRoute> {
                        SplashScreen(
                            onGoToLogin = { navigator.resetTo(LoginRoute) },
                            onGoToHome = { navigator.resetTo(DashboardRoute) },
                        )
                    }
                    entry<LoginRoute>(metadata = FadeAfterSplash) {
                        LoginScreen(
                            onLoggedIn = { navigator.resetTo(DashboardRoute) },
                            onGoToRegister = { navigator.navigate(RegisterRoute) },
                        )
                    }
                    entry<RegisterRoute> {
                        RegisterScreen(
                            onRegistered = { navigator.resetTo(DashboardRoute) },
                            onBack = navigator::goBack,
                        )
                    }
                    entry<DashboardRoute>(metadata = FadeAfterSplash) {
                        DashboardScreen(
                            onOpenResonator = { navigator.navigate(ResonatorDetailRoute(it)) },
                            onOpenSection = navigator::switchTab,
                        )
                    }
                    entry<ResonatorListRoute> {
                        ResonatorListScreen(onOpenResonator = { navigator.navigate(ResonatorDetailRoute(it)) })
                    }
                    entry<ResonatorDetailRoute> { key ->
                        ResonatorDetailScreen(
                            resonatorId = key.resonatorId,
                            onBack = navigator::goBack,
                        )
                    }
                    entry<WeaponListRoute> {
                        WeaponListScreen(onOpenWeapon = { navigator.navigate(WeaponDetailRoute(it)) })
                    }
                    entry<WeaponDetailRoute> { key ->
                        WeaponDetailScreen(weaponId = key.weaponId, onBack = navigator::goBack)
                    }
                    entry<EchoListRoute> { EchoListScreen() }
                    entry<ProfileRoute> {
                        ProfileScreen(
                            onOpenResonator = { navigator.navigate(ResonatorDetailRoute(it)) },
                            onLoggedOut = { navigator.resetTo(LoginRoute) },
                        )
                    }
                },
            )
        }
    }
}

/**
 * Login e Inicio entran con un fundido simple. Así, tras el fade out de la Splash,
 * la pantalla principal aparece sin deslizamientos.
 */
private val FadeAfterSplash: Map<String, Any> = NavDisplay.transitionSpec {
    fadeIn(tween(400)) togetherWith fadeOut(tween(200))
}

@Composable
private fun WuWaBottomBar(current: TopLevelDestination, onSelect: (TopLevelDestination) -> Unit) {
    NavigationBar(
        containerColor = NightSurface,
        modifier = Modifier.drawBehind {
            drawLine(
                color = NightOutline,
                start = Offset(0f, 0f),
                end = Offset(size.width, 0f),
                strokeWidth = 1.dp.toPx(),
            )
        },
    ) {
        TopLevelDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = destination == current,
                onClick = { if (destination != current) onSelect(destination) },
                icon = { Icon(destination.icon, contentDescription = destination.label) },
                label = { Text(destination.label, style = MaterialTheme.typography.labelSmall, maxLines = 1) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = TextPrimary,
                    selectedTextColor = Cyan,
                    indicatorColor = CyanDim,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary,
                ),
            )
        }
    }
}
