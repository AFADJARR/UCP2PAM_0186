package com.example.ternakku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.R
import com.example.ternakku.modeldata.HewanRequest
import com.example.ternakku.repositori.RepositoryHewan
import com.example.ternakku.repositori.pesanServer
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

data class FormHewan(
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
)

data class FormUiState(
    val form: FormHewan = FormHewan(),
    val isLoading: Boolean = false,
    val pesan: String? = null,
    val pesanRes: Int? = null,
    val selesai: Boolean = false
)

private fun tanggalValid(teks: String): Boolean {
    if (!Regex("""\d{4}-\d{2}-\d{2}""").matches(teks)) return false
    val format = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
    return runCatching { format.parse(teks) }.isSuccess
}

fun FormHewan.keRequest(): HewanRequest? {
    val angka = harga.toIntOrNull() ?: return null
    if (nama.isBlank() || jenis.isBlank() || angka <= 0) return null
    if (tanggalLahir.isNotBlank() && !tanggalValid(tanggalLahir)) return null
    return HewanRequest(
        nama.trim(), jenis.trim(), tanggalLahir.ifBlank { null }, angka, status
    )
}

fun FormUiState.gagal(e: Exception): FormUiState {
    val server = e.pesanServer()
    return copy(
        isLoading = false,
        pesan = server,
        pesanRes = if (server == null) R.string.gagal_koneksi else null
    )
}

class EntryViewModel(private val repository: RepositoryHewan) : ViewModel() {
    var uiState by mutableStateOf(FormUiState())
        private set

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
                repository.tambah(request)
                uiState.copy(isLoading = false, selesai = true)
            } catch (e: Exception) {
                uiState.gagal(e)
            }
        }
    }
}