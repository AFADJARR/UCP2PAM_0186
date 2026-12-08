package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.*
import kotlinx.coroutines.flow.Flow

class RepositoryAuth(
    private val api: ServiceApiTernak,
    private val tokenManager: TokenManager
) {
    val token: Flow<String?> = tokenManager.token

    suspend fun login(email: String, password: String) {
        val hasil = api.login(LoginRequest(email, password))
        tokenManager.simpanToken(hasil.token)
    }

    suspend fun register(username: String, email: String, password: String) {
        api.register(RegisterRequest(username, email, password))
    }

    suspend fun logout() = tokenManager.hapusToken()
}

