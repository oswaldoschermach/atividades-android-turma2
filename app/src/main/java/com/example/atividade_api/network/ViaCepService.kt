package com.example.atividade_api.network

import com.example.atividade_api.model.ViaCepResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ViaCepService {
    
    @GET("ws/{cep}/json/")
    suspend fun getCepInfo(@Path("cep") cep: String): ViaCepResponse
}

