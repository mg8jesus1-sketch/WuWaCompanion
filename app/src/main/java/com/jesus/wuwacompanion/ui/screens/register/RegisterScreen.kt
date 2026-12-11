package com.jesus.wuwacompanion.ui.screens.register

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.ui.screens.login.AuthLayout
import com.jesus.wuwacompanion.ui.screens.login.AuthTextField
import com.jesus.wuwacompanion.ui.screens.login.PasswordField
import com.jesus.wuwacompanion.ui.screens.login.SubmitButton
import com.jesus.wuwacompanion.uistate.AuthFormState
import com.jesus.wuwacompanion.uistate.AuthUiState
import com.jesus.wuwacompanion.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    onRegistered: () -> Unit,
    onBack: () -> Unit,
    viewModel: RegisterViewModel = viewModel(factory = RegisterViewModel.Factory),
) {
    val form by viewModel.form.collectAsStateWithLifecycle()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state) { if (state == AuthUiState.Success) onRegistered() }

    RegisterContent(
        form = form,
        state = state,
        onUsernameChange = viewModel::onUsernameChange,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onConfirmChange = viewModel::onConfirmPasswordChange,
        onSubmit = viewModel::register,
        onBack = onBack,
    )
}

@Composable
private fun RegisterContent(
    form: AuthFormState,
    state: AuthUiState,
    onUsernameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
) {
    val loading = state == AuthUiState.Loading
    AuthLayout(title = "Crear cuenta", subtitle = "Registra tu identidad de Resonador") {
        AuthTextField(form.username, onUsernameChange, "Nombre de usuario", Icons.Rounded.Person, form.usernameError, enabled = !loading)
        AuthTextField(form.email, onEmailChange, "Correo", Icons.Rounded.Email, form.emailError, keyboardType = KeyboardType.Email, enabled = !loading)
        PasswordField(form.password, onPasswordChange, "Contraseña", Icons.Rounded.Lock, form.passwordError, enabled = !loading)
        PasswordField(form.confirmPassword, onConfirmChange, "Repite la contraseña", Icons.Rounded.Lock, form.confirmPasswordError, enabled = !loading)
        if (state is AuthUiState.Error) {
            Text(state.message, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
        }
        SubmitButton("Registrarme", loading, onSubmit)
        TextButton(onClick = onBack, enabled = !loading) { Text("Ya tengo cuenta") }
    }
}
