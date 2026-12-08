package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.HewanRequest
import kotlinx.coroutines.flow.first

class RepositoryHewan(
    private val api: ServiceApiTernak,
    private val tokenManager: TokenManager
) {
    private suspend fun bearer() = "Bearer ${tokenManager.token.first().orEmpty()}"

    suspend fun getSemua() = api.getHewan(bearer()).data
    suspend fun getById(id: Int) = api.getHewanById(bearer(), id).data
    suspend fun tambah(hewan: HewanRequest) = api.insertHewan(bearer(), hewan).data
    suspend fun ubah(id: Int, hewan: HewanRequest) = api.updateHewan(bearer(), id, hewan).data
    suspend fun hapus(id: Int) = api.deleteHewan(bearer(), id)
}