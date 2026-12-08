package com.example.ternakku.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.viewmodel.LoginViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel

@Composable
fun HalamanLogin(
    onSukses: () -> Unit,
    onRegister: () -> Unit,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState
    LaunchedEffect(state.berhasil) { if (state.berhasil) onSukses() }

    Scaffold(topBar = { TernakTopAppBar(stringResource(R.string.login)) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(dimensionResource(R.dimen.padding_medium))
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            OutlinedTextField(
                value = state.email,
                onValueChange = { viewModel.ubahInput(state.copy(email = it)) },
                label = { Text(stringResource(R.string.email)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.password,
                onValueChange = { viewModel.ubahInput(state.copy(password = it)) },
                label = { Text(stringResource(R.string.password)) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            val pesan = state.pesan ?: state.pesanRes?.let { stringResource(it) }
            if (pesan != null) Text(pesan, color = MaterialTheme.colorScheme.error)
            Button(
                onClick = viewModel::login,
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(if (state.isLoading) R.string.memuat else R.string.login))
            }
            TextButton(onClick = onRegister) {
                Text(stringResource(R.string.belum_punya_akun))
            }
        }
    }
}