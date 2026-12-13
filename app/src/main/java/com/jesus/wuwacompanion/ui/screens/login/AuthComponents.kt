package com.jesus.wuwacompanion.ui.screens.login

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.jesus.wuwacompanion.ui.theme.Gold
import com.jesus.wuwacompanion.ui.theme.Night
import com.jesus.wuwacompanion.ui.theme.NightOutline
import com.jesus.wuwacompanion.ui.theme.TextSecondary

/** Campos translúcidos con borde fino e iconos dorados, como en la referencia. */
@Composable
internal fun authFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    unfocusedContainerColor = Night.copy(alpha = 0.65f),
    focusedContainerColor = Night.copy(alpha = 0.8f),
    disabledContainerColor = Night.copy(alpha = 0.5f),
    unfocusedBorderColor = NightOutline,
    focusedBorderColor = Gold.copy(alpha = 0.8f),
    unfocusedLeadingIconColor = Gold,
    focusedLeadingIconColor = Gold,
    unfocusedLabelColor = TextSecondary,
    focusedLabelColor = Gold,
    cursorColor = Gold,
)

/** Campo de texto del formulario con icono y mensaje de error. Lo usan Login y Registro. */
@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    error: String?,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    enabled: Boolean = true,
    imeAction: ImeAction = ImeAction.Default,
    colors: TextFieldColors = authFieldColors(),
    shape: Shape = MaterialTheme.shapes.large,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        singleLine = true,
        enabled = enabled,
        shape = shape,
        colors = colors,
        modifier = modifier.fillMaxWidth(),
    )
}

/**
 * Campo de contraseña con botón para mostrarla u ocultarla.
 * Usa el campo seguro de Material 3 y envía cada cambio al ViewModel con [onValueChange].
 */
@Composable
fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    error: String?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onDone: (() -> Unit)? = null,
    colors: TextFieldColors = authFieldColors(),
    shape: Shape = MaterialTheme.shapes.large,
) {
    val state = rememberTextFieldState(value)
    val currentOnChange by rememberUpdatedState(onValueChange)
    var visible by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }.collect { currentOnChange(it) }
    }

    OutlinedSecureTextField(
        state = state,
        label = { Text(label) },
        leadingIcon = { Icon(icon, contentDescription = null) },
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    if (visible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                    contentDescription = if (visible) "Ocultar contraseña" else "Mostrar contraseña",
                )
            }
        },
        textObfuscationMode = if (visible) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped,
        isError = error != null,
        supportingText = error?.let { { Text(it) } },
        enabled = enabled,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = if (onDone != null) ImeAction.Done else ImeAction.Default,
        ),
        onKeyboardAction = onDone?.let { done -> KeyboardActionHandler { done() } },
        shape = shape,
        colors = colors,
        modifier = modifier.fillMaxWidth(),
    )
}
