package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.R
import com.example.ternakku.repositori.RepositoryAuth
import com.example.ternakku.repositori.pesanServer
import kotlinx.coroutines.launch

class RegisterViewModel(private val repository: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    fun ubahInput(baru: AuthUiState) {
        uiState = baru.copy(pesan = null, pesanRes = null)
    }

    fun register() {
        val s = uiState
        if (s.username.length < 3 || s.username.any { it.isWhitespace() } ||
            !s.email.contains("@") || s.password.length < 8
        ) {
            uiState = s.copy(pesanRes = R.string.aturan_register)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, pesan = null, pesanRes = null)
            uiState = try {
                repository.register(s.username, s.email.trim(), s.password)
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