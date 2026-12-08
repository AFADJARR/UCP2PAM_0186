package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.repositori.RepositoryHewan
import com.example.ternakku.repositori.pesanServer
import kotlinx.coroutines.launch

data class DetailUiState(
    val hewan: DataHewan? = null,
    val isLoading: Boolean = true,
    val gagal: Boolean = false,
    val pesan: String? = null,
    val terhapus: Boolean = false
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: RepositoryHewan
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle["id"])

    var uiState by mutableStateOf(DetailUiState())
        private set

    fun muat() {
        viewModelScope.launch {
            uiState = try {
                DetailUiState(hewan = repository.getById(id), isLoading = false)
            } catch (e: Exception) {
                DetailUiState(isLoading = false, gagal = true, pesan = e.pesanServer())
            }
        }
    }

    fun hapus() {
        viewModelScope.launch {
            uiState = try {
                repository.hapus(id)
                uiState.copy(terhapus = true)
            } catch (e: Exception) {
                uiState.copy(gagal = true, pesan = e.pesanServer())
            }
        }
    }
}