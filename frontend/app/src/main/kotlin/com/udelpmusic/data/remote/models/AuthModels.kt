package com.udelpmusic.data.remote.models

data class LoginRequest(
    val username: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String,
    val displayName: String? = null
)

data class AuthResponse(
    val token: String,
    val userId: Long,
    val username: String,
    val displayName: String
)
