package com.example.ternakku.viewmodel


data class AuthUiState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesan: String? = null,
    val pesanRes: Int? = null,
    val berhasil: Boolean = false
)
