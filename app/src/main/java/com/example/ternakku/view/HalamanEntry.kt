package com.example.ternakku.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.viewmodel.*

@Composable
fun HalamanEntry(
    onBack: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    LaunchedEffect(state.selesai) { if (state.selesai) onBack() }

    Scaffold(
        topBar = { TernakTopAppBar(stringResource(R.string.tambah_ternak), onBack) }
    ) { padding ->
        FormInputHewan(state, viewModel::ubahForm, viewModel::simpan, Modifier.padding(padding))
    }
}
