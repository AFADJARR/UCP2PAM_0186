package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.R
import com.example.ternakku.repositori.RepositoryHewan
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: RepositoryHewan
) : ViewModel() {
    private val id: Int = checkNotNull(savedStateHandle["id"])

    var uiState by mutableStateOf(FormUiState(isLoading = true))
        private set

    init {
        viewModelScope.launch {
            uiState = try {
                val h = repository.getById(id)
                FormUiState(
                    form = FormHewan(
                        h.nama, h.jenis, h.tanggal_lahir.orEmpty(),
                        h.harga.toString(), h.status
                    )
                )
            } catch (e: Exception) {
                uiState.gagal(e)
            }
        }
    }

    fun ubahForm(form: FormHewan) {
        uiState = uiState.copy(form = form, pesan = null, pesanRes = null)
    }

    fun simpan() {
        val request = uiState.form.keRequest()
        if (request == null) {
            uiState = uiState.copy(pesanRes = R.string.aturan_ternak)
            return
        }
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true)
            uiState = try {
                repository.ubah(id, request)
                uiState.copy(isLoading = false, selesai = true)
            } catch (e: Exception) {
                uiState.gagal(e)
            }
        }
    }
}