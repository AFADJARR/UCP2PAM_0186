package com.example.ternakku.repositori

import android.app.Application
import android.content.Context
import com.example.ternakku.apiservice.ServiceApiTernak
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class ContainerApp(context: Context) {

    private val baseUrl = "http://10.0.2.2:3000/api/v1/"

    private val json = Json { ignoreUnknownKeys = true }

    private val api: ServiceApiTernak = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(ServiceApiTernak::class.java)

    private val tokenManager = TokenManager(context)

    val repositoryAuth = RepositoryAuth(api, tokenManager)
    val repositoryHewan = RepositoryHewan(api, tokenManager)
}

class AplikasiTernak : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp(this)
    }
}