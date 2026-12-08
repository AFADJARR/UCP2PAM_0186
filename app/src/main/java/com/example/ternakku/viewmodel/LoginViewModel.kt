package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.R
import com.example.ternakku.repositori.RepositoryAuth
import com.example.ternakku.repositori.pesanServer
import kotlinx.coroutines.launch

data class AuthUiState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesan: String? = null,
    val pesanRes: Int? = null,
    val berhasil: Boolean = false
)

class LoginViewModel(private val repository: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    fun ubahInput(baru: AuthUiState) {
        uiState = baru.copy(pesan = null, pesanRes = null)
    }

    fun login() {
        if (uiState.email.isBlank() || uiState.password.isBlank()) {
            uiState = uiState.copy(pesanRes = R.string.input_tidak_valid)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, pesan = null, pesanRes = null)
            uiState = try {
                repository.login(uiState.email.trim(), uiState.password)
                uiState.copy(isLoading = false, berhasil = true)
            } catch (e: Exception) {
                val server = e.pesanServer()
                uiState.copy(
                    isLoading = false,
                    pesan = server,
                    pesanRes = if (server == null) R.string.gagal_koneksi else null
                )
            }
        }
    }
}