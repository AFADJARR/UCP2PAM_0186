package com.example.ternakku.viewmodel

import com.example.ternakku.modeldata.DataHewan


sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val daftar: List<DataHewan>) : HomeUiState
    data class Error(val pesan: String?) : HomeUiState
    data object SesiBerakhir : HomeUiState
}
