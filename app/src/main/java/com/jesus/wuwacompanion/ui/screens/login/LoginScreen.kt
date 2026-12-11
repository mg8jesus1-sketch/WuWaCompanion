package com.jesus.wuwacompanion.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.components.GlowCard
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
private fun LoginContent(
    form: AuthFormState,
    state: AuthUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onGoToRegister: () -> Unit,
) {
    val loading = state == AuthUiState.Loading
    AuthLayout(title = "Iniciar sesión", subtitle = "Accede a tu archivo de resonancia") {
        AuthTextField(form.email, onEmailChange, "Correo", Icons.Rounded.Email, form.emailError, keyboardType = KeyboardType.Email, enabled = !loading)
        PasswordField(form.password, onPasswordChange, "Contraseña", Icons.Rounded.Lock, form.passwordError, enabled = !loading)
        if (state is AuthUiState.Error) {
            Text(state.message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
        }
        SubmitButton("Entrar", loading, onSubmit)
        TextButton(onClick = onGoToRegister, enabled = !loading) { Text("¿No tienes cuenta? Regístrate") }
    }
}

/** Estructura común de Login y Registro: cabecera y tarjeta con el formulario. */
@Composable
fun AuthLayout(title: String, subtitle: String, content: @Composable () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("WUWA", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
        Text("COMPANION", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Column(Modifier.height(32.dp)) {}
        GlowCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(title, style = MaterialTheme.typography.headlineSmall)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                content()
            }
        }
    }
}

@Composable
fun SubmitButton(label: String, loading: Boolean, onClick: () -> Unit) {
    Button(onClick = onClick, enabled = !loading, modifier = Modifier.fillMaxWidth().height(48.dp)) {
        if (loading) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp) else Text(label.uppercase())
    }
}
