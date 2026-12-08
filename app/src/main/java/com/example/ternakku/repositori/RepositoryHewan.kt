package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak

class RepositoryHewan(
    private val api: ServiceApiTernak,
    private val tokenManager: TokenManager
)