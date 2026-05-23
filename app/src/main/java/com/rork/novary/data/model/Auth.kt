package com.rork.novary.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AuthRequest(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String,
    val fullName: String
)

@Serializable
data class AuthResponse(
    val accessToken: String = "",
    val refreshToken: String = "",
    val user: User? = null,
    val expiresIn: Int = 3600
)

@Serializable
data class ApiError(
    val message: String = "Une erreur est survenue",
    val code: String = "UNKNOWN_ERROR"
)
