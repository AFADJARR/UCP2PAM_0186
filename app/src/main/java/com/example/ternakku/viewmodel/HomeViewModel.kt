package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.repositori.*
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val daftar: List<DataHewan>) : HomeUiState
    data class Error(val pesan: String?) : HomeUiState
    data object SesiBerakhir : HomeUiState
}

class HomeViewModel(
    private val repositoryHewan: RepositoryHewan,
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {
    var uiState: HomeUiState by mutableStateOf(HomeUiState.Loading)
        private set

    var kataCari by mutableStateOf("")
        private set

    fun ubahCari(teks: String) {
        kataCari = teks
    }

    fun saring(daftar: List<DataHewan>) = daftar.filter {
        it.nama.contains(kataCari, ignoreCase = true) ||
                it.jenis.contains(kataCari, ignoreCase = true)
    }

    fun muat() {
        viewModelScope.launch {
            uiState = HomeUiState.Loading
            uiState = try {
                HomeUiState.Success(repositoryHewan.getSemua())
            } catch (e: Exception) {
                if (e.sesiBerakhir()) HomeUiState.SesiBerakhir
                else HomeUiState.Error(e.pesanServer())
            }
        }
    }

    fun logout(selesai: () -> Unit) {
        viewModelScope.launch {
            repositoryAuth.logout()
            selesai()
        }
    }
}