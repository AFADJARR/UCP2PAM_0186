package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.repositori.AplikasiTernak

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasi().container.repositoryAuth) }
        initializer { RegisterViewModel(aplikasi().container.repositoryAuth) }
        initializer { HomeViewModel( aplikasi().container.repositoryHewan, aplikasi().container.repositoryAuth) }
        initializer { EntryViewModel(aplikasi().container.repositoryHewan) }
        initializer { EditViewModel(createSavedStateHandle(), aplikasi().container.repositoryHewan) }
        initializer { DetailViewModel(createSavedStateHandle(), aplikasi().container.repositoryHewan)
        }
    }
}

fun CreationExtras.aplikasi(): AplikasiTernak = this[APPLICATION_KEY] as AplikasiTernak