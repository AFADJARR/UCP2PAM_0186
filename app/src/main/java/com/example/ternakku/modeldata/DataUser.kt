package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(val email: String, val password: String)

@Serializable
data class RegisterRequest(val username: String, val email: String, val password: String)

@Serializable
data class User(val id: String, val username: String)

@Serializable
data class LoginResponse(val message: String, val token: String, val user: User)

@Serializable
data class MessageResponse(val message: String)

@Serializable
data class ErrorDetail(val msg: String)

@Serializable
data class ErrorResponse(
    val message: String? = null,
    val errors: List<ErrorDetail> = emptyList()
)