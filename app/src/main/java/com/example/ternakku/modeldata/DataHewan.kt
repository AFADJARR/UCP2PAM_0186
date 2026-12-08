package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataHewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String
)

@Serializable
data class HewanRequest(
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

@Serializable
data class DataResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T
)