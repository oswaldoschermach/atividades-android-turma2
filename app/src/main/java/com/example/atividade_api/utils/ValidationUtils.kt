package com.example.atividade_api.utils

import android.util.Patterns

object ValidationUtils {
    
    fun validateName(name: String): String? {
        return when {
            name.isBlank() -> "Nome é obrigatório"
            name.length < 2 -> "Nome deve ter pelo menos 2 caracteres"
            else -> null
        }
    }
    
    fun validateEmail(email: String): String? {
        return when {
            email.isBlank() -> "E-mail é obrigatório"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "E-mail inválido"
            else -> null
        }
    }
    
    fun validatePhone(phone: String): String? {
        val digits = phone.filter { it.isDigit() }
        return when {
            digits.isBlank() -> "Telefone é obrigatório"
            digits.length < 10 -> "Telefone deve ter pelo menos 10 dígitos"
            digits.length > 11 -> "Telefone deve ter no máximo 11 dígitos"
            else -> null
        }
    }
    
    fun validateCep(cep: String): String? {
        val digits = cep.filter { it.isDigit() }
        return when {
            digits.isBlank() -> "CEP é obrigatório"
            digits.length != 8 -> "CEP deve ter 8 dígitos"
            else -> null
        }
    }
    
    fun validateNumero(numero: String): String? {
        return when {
            numero.isBlank() -> "Número é obrigatório"
            else -> null
        }
    }
    
    fun validateDate(date: String): String? {
        val digits = date.filter { it.isDigit() }
        return when {
            digits.isBlank() -> "Data de nascimento é obrigatória"
            digits.length != 8 -> "Data deve estar no formato DD/MM/AAAA"
            else -> {
                try {
                    val day = digits.substring(0, 2).toInt()
                    val month = digits.substring(2, 4).toInt()
                    val year = digits.substring(4, 8).toInt()
                    
                    when {
                        day < 1 || day > 31 -> "Dia inválido"
                        month < 1 || month > 12 -> "Mês inválido"
                        year < 1900 || year > 2026 -> "Ano inválido"
                        else -> null
                    }
                } catch (e: Exception) {
                    "Data inválida"
                }
            }
        }
    }
}

