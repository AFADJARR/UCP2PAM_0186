package com.example.ternakku.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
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

@Composable
fun FormInputHewan(
    state: FormUiState,
    onUbah: (FormHewan) -> Unit,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier
) {
    val form = state.form
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
    ) {
        OutlinedTextField(
            value = form.nama,
            onValueChange = { onUbah(form.copy(nama = it)) },
            label = { Text(stringResource(R.string.nama)) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = form.jenis,
            onValueChange = { onUbah(form.copy(jenis = it)) },
            label = { Text(stringResource(R.string.jenis)) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = form.tanggalLahir,
            onValueChange = { onUbah(form.copy(tanggalLahir = it)) },
            label = { Text(stringResource(R.string.tanggal_lahir)) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = form.harga,
            onValueChange = { onUbah(form.copy(harga = it)) },
            label = { Text(stringResource(R.string.harga)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Text(stringResource(R.string.status))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = form.status == "tersedia",
                onClick = { onUbah(form.copy(status = "tersedia")) }
            )
            Text(stringResource(R.string.status_tersedia))
            RadioButton(
                selected = form.status == "terjual",
                onClick = { onUbah(form.copy(status = "terjual")) }
            )
            Text(stringResource(R.string.status_terjual))
        }
        val pesan = state.pesan ?: state.pesanRes?.let { stringResource(it) }
        if (pesan != null) Text(pesan, color = MaterialTheme.colorScheme.error)
        Button(
            onClick = onSimpan,
            enabled = !state.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(if (state.isLoading) R.string.memuat else R.string.simpan))
        }
    }
}