package com.jesus.wuwacompanion.ui.screens.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.RuinsBackdrop
import com.jesus.wuwacompanion.ui.components.TitleLockup
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.uistate.AuthFormState
import com.jesus.wuwacompanion.uistate.AuthUiState
import com.jesus.wuwacompanion.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onLoggedIn: () -> Unit,
    onGoToRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory),
) {
    val form by viewModel.form.collectAsStateWithLifecycle()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state) { if (state == AuthUiState.Success) onLoggedIn() }

    LoginContent(
        form = form,
        state = state,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onSubmit = viewModel::login,
        onGoToRegister = onGoToRegister,
    )
}

@Composable
internal fun LoginContent(
    form: AuthFormState,
    state: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onGoToRegister: () -> Unit,
) {
    val loading = state == AuthUiState.Loading
    AuthLayout {
        AuthTextField(form.email, onEmailChange, "Correo", Icons.Rounded.Email, form.emailError, keyboardType = KeyboardType.Email, enabled = !loading)
        PasswordField(form.password, onPasswordChange, "Contraseña", Icons.Rounded.Lock, form.passwordError, enabled = !loading)
        if (state is AuthUiState.Error) {
            Text(state.message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
        }
        SubmitButton("Iniciar sesión", loading, onSubmit)
        FooterLink("¿No tienes una cuenta?", "Regístrate", enabled = !loading, onClick = onGoToRegister)
    }
}

/**
 * Estructura común de Login y Registro: ilustración de ruinas de fondo, título
 * "Mareas del API" y el formulario debajo, sin tarjeta, como en la referencia.
 */
@Composable
fun AuthLayout(heading: String? = null, content: @Composable () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        RuinsBackdrop()
        Column(
            Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Spacer(Modifier.height(160.dp))
            TitleLockup()
            if (heading != null) {
                Text(heading.uppercase(), style = MaterialTheme.typography.labelLarge, color = Gold)
            }
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

/** Botón principal dorado con flecha. */
@Composable
fun SubmitButton(label: String, loading: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(50)
    Button(
        onClick = onClick,
        enabled = !loading,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Night,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = Night.copy(alpha = 0.6f),
        ),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
        modifier = Modifier.fillMaxWidth().height(52.dp),
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(Brush.horizontalGradient(listOf(Color(0xFFE9D3A6), Gold.copy(alpha = 0.85f), Color(0xFFD9B97E))), shape),
            contentAlignment = Alignment.Center,
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp, color = Night)
            } else {
                Text(label, style = MaterialTheme.typography.titleMedium, color = Night)
                Icon(
                    Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Night,
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 16.dp),
                )
            }
        }
    }
}

/** Enlace inferior del tipo "¿No tienes una cuenta? Regístrate >". */
@Composable
fun FooterLink(prompt: String, action: String, enabled: Boolean, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(prompt, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif), color = TextSecondary)
        TextButton(onClick = onClick, enabled = enabled) {
            Text(action, style = MaterialTheme.typography.titleSmall, color = Gold)
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = Gold, modifier = Modifier.size(18.dp))
        }
    }
}
