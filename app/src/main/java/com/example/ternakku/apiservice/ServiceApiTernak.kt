package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.*
import retrofit2.http.*

interface ServiceApiTernak {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): MessageResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): DataResponse<List<DataHewan>>

    @GET("hewan/{id}")
    suspend fun getHewanById(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): DataResponse<DataHewan>

    @POST("hewan")
    suspend fun insertHewan(
        @Header("Authorization") token: String,
        @Body hewan: HewanRequest
    ): DataResponse<DataHewan>

    @PUT("hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body hewan: HewanRequest
    ): DataResponse<DataHewan>

    @DELETE("hewan/{id}")
    suspend fun deleteHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): MessageResponse
}