package com.jesus.wuwacompanion.data.remote.dto

import com.jesus.wuwacompanion.model.User

/** Cuerpo de POST /auth/register. */
data class RegisterRequestDto(val username: String, val email: String, val password: String)

/** Cuerpo de POST /auth/login. */
data class LoginRequestDto(val email: String, val password: String)

/** Respuesta de login y registro. */
data class AuthResponseDto(val token: String, val user: UserDto)

/** Usuario público (GET /auth/me). */
data class UserDto(val id: String, val username: String, val email: String, val createdAt: String?)

fun UserDto.toModel() = User(id, username, email, createdAt.orEmpty())
