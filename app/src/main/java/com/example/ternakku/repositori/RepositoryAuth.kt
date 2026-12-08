package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.*
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json
import retrofit2.HttpException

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

fun Throwable.pesanServer(): String? {
    if (this !is HttpException) return null
    return runCatching {
        val isi = response()?.errorBody()?.string().orEmpty()
        val error = Json { ignoreUnknownKeys = true }
            .decodeFromString<ErrorResponse>(isi)
        error.message ?: error.errors.firstOrNull()?.msg
    }.getOrNull()
}

fun Throwable.sesiBerakhir(): Boolean =
    this is HttpException && (code() == 401 || code() == 403)