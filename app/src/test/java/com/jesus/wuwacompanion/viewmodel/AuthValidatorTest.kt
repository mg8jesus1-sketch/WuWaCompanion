package com.jesus.wuwacompanion.viewmodel

import com.jesus.wuwacompanion.uistate.AuthFormState
import com.jesus.wuwacompanion.viewmodel.AuthValidator.hasErrors
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidatorTest {
    @Test
    fun `registro valido no tiene errores`() {
        val form = AuthFormState(username = "rover", email = "a@b.com", password = "secreto1", confirmPassword = "secreto1")
        assertFalse(AuthValidator.validateRegister(form).hasErrors())
    }

    @Test
    fun `registro aplica las reglas de la API`() {
        val result = AuthValidator.validateRegister(AuthFormState(username = "ab", email = "malo", password = "123", confirmPassword = "x"))
        assertEquals("Mínimo 3 caracteres", result.usernameError)
        assertEquals("Introduce un correo válido", result.emailError)
        assertEquals("Mínimo 6 caracteres", result.passwordError)
        assertEquals("Las contraseñas no coinciden", result.confirmPasswordError)
    }

    @Test
    fun `login exige correo y contrasena`() {
        assertTrue(AuthValidator.validateLogin(AuthFormState()).hasErrors())
        assertFalse(AuthValidator.validateLogin(AuthFormState(email = "a@b.com", password = "x")).hasErrors())
    }
}
