package com.jesus.wuwacompanion.ui.screens.splash

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.theme.Cyan
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.uistate.SplashUiState
import com.jesus.wuwacompanion.viewmodel.SplashViewModel

/** Pantalla de arranque: comprueba la sesión y navega a Login o al Dashboard. */
@Composable
fun SplashScreen(
    onGoToLogin: () -> Unit,
    onGoToHome: () -> Unit,
    viewModel: SplashViewModel = viewModel(factory = SplashViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        when (state) {
            SplashUiState.GoToLogin -> onGoToLogin()
            SplashUiState.GoToHome -> onGoToHome()
            else -> Unit
        }
    }

    when (val s = state) {
        is SplashUiState.Error -> ErrorView(message = s.message, onRetry = viewModel::checkSession)
        else -> SplashContent()
    }
}

@Composable
private fun SplashContent() {
    val transition = rememberInfiniteTransition(label = "pulse")
    val pulse by transition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulse",
    )
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Canvas(Modifier.size(120.dp)) {
                drawCircle(Cyan.copy(alpha = 0.25f * pulse), radius = size.minDimension / 2 * pulse)
                drawCircle(Cyan, radius = size.minDimension / 2.6f, style = Stroke(width = 3.dp.toPx()))
                drawCircle(Gold, radius = size.minDimension / 4.5f * pulse, style = Stroke(width = 2.dp.toPx()))
            }
            Text("WUWA COMPANION", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Conectando con la red de resonancia…",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 24.dp),
            )
        }
    }
}
