package com.jesus.wuwacompanion.ui.screens.login

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jesus.wuwacompanion.R
import com.jesus.wuwacompanion.ui.components.RuinsBackdrop
import com.jesus.wuwacompanion.ui.components.TitleLockup
import com.jesus.wuwacompanion.ui.theme.ErrorRed
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.IceBlue
import com.jesus.wuwacompanion.ui.theme.LavenderLink
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.NightSurface
import com.jesus.wuwacompanion.ui.theme.TextPrimary
import com.jesus.wuwacompanion.ui.theme.TextSecondary
import com.jesus.wuwacompanion.ui.theme.TideBlue
import com.jesus.wuwacompanion.ui.theme.TideViolet
import com.jesus.wuwacompanion.uistate.AuthUiState
import com.jesus.wuwacompanion.uistate.LoginNotice
import com.jesus.wuwacompanion.uistate.LoginUiState
import com.jesus.wuwacompanion.viewmodel.LoginViewModel

/**
 * Pantalla de Login "Mareas del API".
 * Conecta el [LoginViewModel] con la UI y navega cuando el login termina con éxito.
 */
@Composable
fun LoginScreen(
    onLoggedIn: () -> Unit,
    onGoToRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.submit) { if (state.submit == AuthUiState.Success) onLoggedIn() }

    LoginContent(
        state = state,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onRememberMeChange = viewModel::onRememberMeChange,
        onSubmit = viewModel::login,
        onForgotPassword = viewModel::onForgotPassword,
        onGoogleSignIn = viewModel::onGoogleSignIn,
        onGoToRegister = onGoToRegister,
    )

    state.notice?.let { LoginNoticeDialog(it, onDismiss = viewModel::dismissNotice) }
}

/** Contenido sin ViewModel: fondo ilustrado, título y formulario. */
@Composable
internal fun LoginContent(
    state: LoginUiState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRememberMeChange: (Boolean) -> Unit,
    onSubmit: () -> Unit,
    onForgotPassword: () -> Unit,
    onGoogleSignIn: () -> Unit,
    onGoToRegister: () -> Unit,
) {
    val form = state.form
    val loading = state.isLoading
    val fieldShape = RoundedCornerShape(14.dp)

    BoxWithConstraints(Modifier.fillMaxSize().background(Night)) {
        val artHeight = maxHeight * 0.62f
        LoginBackground(Modifier.fillMaxWidth().height(artHeight))

        Column(
            Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 26.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Spacer(Modifier.height((artHeight - 210.dp).coerceAtLeast(56.dp)))
            TitleLockup()
            Spacer(Modifier.height(10.dp))

            AuthTextField(
                value = form.email,
                onValueChange = onEmailChange,
                label = "Correo electrónico",
                icon = Icons.Outlined.Email,
                error = form.emailError,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
                enabled = !loading,
                colors = loginFieldColors(),
                shape = fieldShape,
            )
            PasswordField(
                value = form.password,
                onValueChange = onPasswordChange,
                label = "Contraseña",
                icon = Icons.Outlined.Lock,
                error = form.passwordError,
                enabled = !loading,
                onDone = onSubmit,
                colors = loginFieldColors(),
                shape = fieldShape,
            )

            RememberAndForgotRow(
                rememberMe = state.rememberMe,
                enabled = !loading,
                onRememberMeChange = onRememberMeChange,
                onForgotPassword = onForgotPassword,
            )

            if (state.submit is AuthUiState.Error) {
                Text(
                    state.submit.message,
                    color = ErrorRed,
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            TideGradientButton("Iniciar sesión", loading = loading, onClick = onSubmit)
            OrDivider()
            GoogleOutlineButton(enabled = !loading, onClick = onGoogleSignIn)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "¿No tienes una cuenta?",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                    color = TextSecondary,
                )
                TextButton(onClick = onGoToRegister, enabled = !loading) {
                    Text("Regístrate", style = MaterialTheme.typography.titleSmall, color = LavenderLink)
                    Icon(
                        Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = LavenderLink,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

/**
 * Ilustración de fondo (res/drawable-nodpi/login_background.png) en la parte superior,
 * con un velo oscuro que se funde con el fondo para que el formulario se lea bien.
 */
@Composable
private fun LoginBackground(modifier: Modifier = Modifier) {
    Box(modifier) {
        Image(
            painter = painterResource(R.drawable.login_background),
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
                        0f to Night.copy(alpha = 0.45f),
                        0.18f to Night.copy(alpha = 0.10f),
                        0.55f to Night.copy(alpha = 0.35f),
                        0.85f to Night.copy(alpha = 0.85f),
                        1f to Night,
                    ),
                ),
        )
    }
}

/** Campos translúcidos con contorno azul hielo, violeta al enfocarlos e iconos blancos. */
@Composable
private fun loginFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    unfocusedContainerColor = NightSurface.copy(alpha = 0.55f),
    focusedContainerColor = NightSurface.copy(alpha = 0.70f),
    disabledContainerColor = NightSurface.copy(alpha = 0.40f),
    errorContainerColor = NightSurface.copy(alpha = 0.60f),
    unfocusedBorderColor = IceBlue.copy(alpha = 0.40f),
    focusedBorderColor = LavenderLink.copy(alpha = 0.85f),
    disabledBorderColor = IceBlue.copy(alpha = 0.20f),
    unfocusedLeadingIconColor = TextPrimary.copy(alpha = 0.85f),
    focusedLeadingIconColor = TextPrimary,
    unfocusedTrailingIconColor = TextPrimary.copy(alpha = 0.70f),
    focusedTrailingIconColor = TextPrimary,
    unfocusedLabelColor = TextSecondary,
    focusedLabelColor = LavenderLink,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    cursorColor = LavenderLink,
)

/** Casilla "Recordar sesión" y enlace "¿Olvidaste tu contraseña?" en la misma fila. */
@Composable
private fun RememberAndForgotRow(
    rememberMe: Boolean,
    enabled: Boolean,
    onRememberMeChange: (Boolean) -> Unit,
    onForgotPassword: () -> Unit,
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = rememberMe,
            onCheckedChange = onRememberMeChange,
            enabled = enabled,
            colors = CheckboxDefaults.colors(
                checkedColor = TideViolet,
                uncheckedColor = IceBlue.copy(alpha = 0.6f),
                checkmarkColor = TextPrimary,
            ),
        )
        Text(
            "Recordar sesión",
            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
            color = TextSecondary,
            modifier = Modifier.weight(1f),
        )
        TextButton(onClick = onForgotPassword, enabled = enabled, contentPadding = PaddingValues(horizontal = 4.dp)) {
            Text(
                "¿Olvidaste tu contraseña?",
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                color = LavenderLink,
            )
        }
    }
}

/** Botón principal con degradado azul-violeta suave, sin brillo. Muestra un indicador al cargar. */
@Composable
private fun TideGradientButton(label: String, loading: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(50)
    Button(
        onClick = onClick,
        enabled = !loading,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = TextPrimary,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = TextPrimary.copy(alpha = 0.7f),
        ),
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier.fillMaxWidth().height(52.dp),
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(listOf(TideBlue, TideViolet)),
                    shape,
                    alpha = if (loading) 0.7f else 1f,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (loading) {
                CircularProgressIndicator(Modifier.size(22.dp), strokeWidth = 2.dp, color = TextPrimary)
            } else {
                Text(label, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Icon(
                    Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = TextPrimary,
                    modifier = Modifier.align(Alignment.CenterEnd).padding(end = 18.dp),
                )
            }
        }
    }
}

/** Separador "o continúa con" con líneas finas a los lados. */
@Composable
private fun OrDivider() {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f).height(1.dp).background(Brush.horizontalGradient(listOf(Color.Transparent, IceBlue.copy(alpha = 0.35f)))))
        Text(
            "o continúa con",
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = 12.dp),
        )
        Box(Modifier.weight(1f).height(1.dp).background(Brush.horizontalGradient(listOf(IceBlue.copy(alpha = 0.35f), Color.Transparent))))
    }
}

/** Botón "Continuar con Google" con contorno fino. */
@Composable
private fun GoogleOutlineButton(enabled: Boolean, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, IceBlue.copy(alpha = 0.45f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = NightSurface.copy(alpha = 0.55f),
            contentColor = TextPrimary,
        ),
        modifier = Modifier.fillMaxWidth().height(50.dp),
    ) {
        Text("G", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        Spacer(Modifier.width(12.dp))
        Text("Continuar con Google", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
    }
}

/** Aviso para las funciones del diseño que el backend todavía no ofrece. No simula nada. */
@Composable
private fun LoginNoticeDialog(notice: LoginNotice, onDismiss: () -> Unit) {
    val (title, body) = when (notice) {
        LoginNotice.ForgotPassword ->
            "Recuperar contraseña" to
                "La API actual no tiene un servicio de recuperación de contraseña, así que todavía no se puede " +
                "restablecer desde la app. Si no recuerdas tu contraseña, crea una cuenta nueva con otro correo."
        LoginNotice.GoogleSignIn ->
            "Inicio con Google" to
                "Esta opción aún no está disponible: la API no tiene un endpoint para validar cuentas de Google " +
                "y la app no tiene configurado un cliente OAuth. Usa tu correo y contraseña."
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onClick = onDismiss) { Text("Entendido", color = LavenderLink) } },
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        text = { Text(body, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif)) },
        containerColor = NightSurface,
    )
}

/**
 * Estructura que usa la pantalla de Registro: ilustración de ruinas, título y formulario.
 * Se mantiene igual para no cambiar el aspecto del Registro.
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

/** Botón principal dorado con flecha (Registro). */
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
        contentPadding = PaddingValues(0.dp),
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

/** Enlace inferior del tipo "¿Ya tienes una cuenta? Inicia sesión >" (Registro). */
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
