package com.example.ternakku.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.viewmodel.DetailViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

@Composable
fun HalamanDetail(
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    var tampilDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(state.terhapus) { if (state.terhapus) onBack() }

    Scaffold(
        topBar = { TernakTopAppBar(stringResource(R.string.detail_ternak), onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_medium))
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            if (state.isLoading) Text(stringResource(R.string.memuat))
            if (state.gagal) {
                Text(
                    state.pesan ?: stringResource(R.string.gagal_koneksi),
                    color = MaterialTheme.colorScheme.error
                )
            }
            state.hewan?.let { h ->
                listOf(
                    R.string.nama to h.nama,
                    R.string.jenis to h.jenis,
                    R.string.tanggal_lahir to (h.tanggal_lahir ?: "-"),
                    R.string.harga to stringResource(R.string.format_harga, h.harga),
                    R.string.status to h.status
                ).forEach { (label, nilai) ->
                    Text(stringResource(R.string.format_baris, stringResource(label), nilai))
                }
                Button(onClick = { onEdit(h.id) }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.edit))
                }
                OutlinedButton(
                    onClick = { tampilDialog = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.hapus))
                }
            }
        }
    }

    if (tampilDialog) {
        AlertDialog(
            onDismissRequest = { tampilDialog = false },
            text = { Text(stringResource(R.string.konfirmasi_hapus)) },
            confirmButton = {
                TextButton(onClick = {
                    tampilDialog = false
                    viewModel.hapus()
                }) { Text(stringResource(R.string.hapus)) }
            },
            dismissButton = {
                TextButton(onClick = { tampilDialog = false }) {
                    Text(stringResource(R.string.batal))
                }
            }
        )
    }
}