package com.example.ternakku.viewmodel

import com.example.ternakku.modeldata.DataHewan

data class DetailUiState(
    val hewan: DataHewan? = null,
    val isLoading: Boolean = true,
    val gagal: Boolean = false,
    val pesan: String? = null,
    val terhapus: Boolean = false
)
