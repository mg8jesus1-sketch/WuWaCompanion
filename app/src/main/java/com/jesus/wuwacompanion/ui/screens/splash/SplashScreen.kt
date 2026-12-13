package com.jesus.wuwacompanion.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.jesus.wuwacompanion.R
import com.jesus.wuwacompanion.ui.theme.Night
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.ErrorView
import com.jesus.wuwacompanion.ui.components.TitleLockup
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.uistate.SplashUiState
import com.jesus.wuwacompanion.viewmodel.SplashViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Tiempos de la secuencia de entrada, en milisegundos desde que aparece la pantalla. */
private object SplashTimeline {
    const val BACKGROUND_FADE_IN = 300
    const val TITLE_DELAY = 300L
    const val TITLE_FADE_IN = 700
    const val TITLE_SCALE = 900
    const val FADE_OUT_START = 2000L
    const val FADE_OUT = 500
}

/**
 * Splash con la secuencia: fondo (0 s), título con fade y escala suave (0.3 s), pausa,
 * fade out de toda la pantalla (2.0 s) y navegación al terminar (2.5 s).
 * Si la comprobación de sesión tarda más de 2 s, la pausa se alarga hasta tener respuesta.
 * La navegación sustituye la pila, así que "atrás" nunca vuelve a la Splash.
 */
@Composable
fun SplashScreen(
    onGoToLogin: () -> Unit,
    onGoToHome: () -> Unit,
    viewModel: SplashViewModel = viewModel(factory = SplashViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val backgroundAlpha = remember { Animatable(0f) }
    val titleAlpha = remember { Animatable(0f) }
    val titleScale = remember { Animatable(0.94f) }
    val screenAlpha = remember { Animatable(1f) }
    var introDone by remember { mutableStateOf(false) }
    var navigated by rememberSaveable { mutableStateOf(false) }

    // 1. Fade in y 2. hold
    LaunchedEffect(Unit) {
        val start = System.currentTimeMillis()
        launch { backgroundAlpha.animateTo(1f, tween(SplashTimeline.BACKGROUND_FADE_IN, easing = LinearEasing)) }
        delay(SplashTimeline.TITLE_DELAY)
        launch { titleAlpha.animateTo(1f, tween(SplashTimeline.TITLE_FADE_IN, easing = FastOutSlowInEasing)) }
        launch { titleScale.animateTo(1f, tween(SplashTimeline.TITLE_SCALE, easing = FastOutSlowInEasing)) }
        delay((SplashTimeline.FADE_OUT_START - (System.currentTimeMillis() - start)).coerceAtLeast(0L))
        introDone = true
    }

    // 3. Fade out y 4. navegación, una sola vez y solo cuando la sesión ya está comprobada
    LaunchedEffect(introDone, state) {
        val destination = when (state) {
            SplashUiState.GoToLogin -> onGoToLogin
            SplashUiState.GoToHome -> onGoToHome
            else -> null
        }
        if (introDone && destination != null && !navigated) {
            screenAlpha.animateTo(0f, tween(SplashTimeline.FADE_OUT, easing = LinearEasing))
            navigated = true
            destination()
        }
    }

    val current = state
    if (current is SplashUiState.Error && introDone) {
        ErrorView(message = current.message, onRetry = viewModel::checkSession)
        return
    }

    Box(Modifier.fillMaxSize().graphicsLayer { alpha = screenAlpha.value }) {
        Box(Modifier.fillMaxSize().graphicsLayer { alpha = backgroundAlpha.value }) { SplashBackground() }
        TitleLockup(
            Modifier
                .align(BiasAlignment(0f, 0.5f))
                .graphicsLayer {
                    alpha = titleAlpha.value
                    scaleX = titleScale.value
                    scaleY = titleScale.value
                },
        )
        SplashFooter(
            Modifier
                .align(Alignment.BottomCenter)
                .graphicsLayer { alpha = titleAlpha.value },
        )
    }
}

/**
 * Póster de res/drawable-nodpi/splash_background.png a pantalla completa, con un velo
 * oscuro en la mitad inferior para que el título y el pie se lean bien.
 */
@Composable
private fun SplashBackground() {
    Box(Modifier.fillMaxSize().background(Night)) {
        Image(
            painter = painterResource(R.drawable.splash_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Night.copy(alpha = 0.35f),
                        0.35f to Color.Transparent,
                        0.62f to Night.copy(alpha = 0.55f),
                        1f to Night.copy(alpha = 0.92f),
                    ),
                ),
        )
    }
}

@Composable
private fun SplashFooter(modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 28.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        Column(Modifier.weight(1f)) {
            Text("WUWA COMPANION", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            Text("API REST propia", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Text(
            "Las mareas resuenan,\ny las historias no terminan.",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            textAlign = TextAlign.End,
        )
    }
}
