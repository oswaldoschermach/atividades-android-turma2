package com.example.atividade_api.repository

import com.example.atividade_api.model.ViaCepResponse
import com.example.atividade_api.network.ViaCepService

sealed class CepResult {
    data class Success(val data: ViaCepResponse) : CepResult()
    data class Error(val message: String) : CepResult()
    object Loading : CepResult()
}

class ViaCepRepository(private val viaCepService: ViaCepService) {
    
    suspend fun getCepInfo(cep: String): CepResult {
        return try {
            val cleanCep = cep.replace("-", "").replace(".", "").trim()
            
            if (cleanCep.length != 8) {
                return CepResult.Error("CEP deve conter 8 dígitos")
            }
            
            if (!cleanCep.all { it.isDigit() }) {
                return CepResult.Error("CEP deve conter apenas números")
            }
            
            val response = viaCepService.getCepInfo(cleanCep)
            
            if (response.erro == true) {
                CepResult.Error("CEP não encontrado")
            } else {
                CepResult.Success(response)
            }
        } catch (e: Exception) {
            CepResult.Error("Erro ao buscar CEP: ${e.message ?: "Erro desconhecido"}")
        }
    }
}

