package com.example.ternakku.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.viewmodel.*

@Composable
fun HalamanHome(
    onTambah: () -> Unit,
    onDetail: (Int) -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    LaunchedEffect(Unit) { viewModel.muat() }
    LaunchedEffect(state) {
        if (state is HomeUiState.SesiBerakhir) viewModel.logout(onLogout)
    }

    Scaffold(
        topBar = {
            TernakTopAppBar(
                title = stringResource(R.string.daftar_ternak),
                actions = {
                    IconButton(onClick = { viewModel.logout(onLogout) }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, stringResource(R.string.logout))
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, stringResource(R.string.tambah_ternak))
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_medium))
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            OutlinedTextField(
                value = viewModel.kataCari,
                onValueChange = viewModel::ubahCari,
                label = { Text(stringResource(R.string.cari)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            when (state) {
                is HomeUiState.Success -> {
                    val daftar = viewModel.saring(state.daftar)
                    if (daftar.isEmpty()) {
                        Text(stringResource(R.string.data_kosong))
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(
                                dimensionResource(R.dimen.padding_small)
                            )
                        ) {
                            items(daftar, key = { it.id }) { hewan ->
                                KartuHewan(hewan, onClick = { onDetail(hewan.id) })
                            }
                        }
                    }
                }
                is HomeUiState.Error -> {
                    Text(state.pesan ?: stringResource(R.string.gagal_memuat))
                    Button(onClick = viewModel::muat) {
                        Text(stringResource(R.string.coba_lagi))
                    }
                }
                else -> Text(stringResource(R.string.memuat))
            }
        }
    }
}

@Composable
fun KartuHewan(hewan: DataHewan, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(dimensionResource(R.dimen.elevasi_kartu)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))) {
            Text(hewan.nama, style = MaterialTheme.typography.titleMedium)
            Text(hewan.jenis)
            Text(stringResource(R.string.format_harga, hewan.harga))
            Text(hewan.status)
        }
    }
}