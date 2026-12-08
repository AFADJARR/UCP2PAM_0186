package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.ternakku.repositori.RepositoryAuth


class RegisterViewModel(private val repository: RepositoryAuth) : ViewModel() {
    var uiState by mutableStateOf(AuthUiState())
        private set

    fun ubahInput(baru: AuthUiState) {
        uiState = baru.copy(pesan = null, pesanRes = null)
    }
}