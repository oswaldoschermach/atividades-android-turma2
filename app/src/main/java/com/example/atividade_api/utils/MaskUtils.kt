package com.example.atividade_api.utils

object MaskUtils {
    
    fun formatPhone(phone: String): String {
        val digits = phone.filter { it.isDigit() }
        return when {
            digits.length <= 2 -> digits
            digits.length <= 7 -> "(${digits.take(2)}) ${digits.drop(2)}"
            digits.length <= 10 -> "(${digits.take(2)}) ${digits.substring(2, 6)}-${digits.drop(6)}"
            else -> "(${digits.take(2)}) ${digits.substring(2, 7)}-${digits.substring(7, minOf(11, digits.length))}"
        }
    }
    
    fun formatCep(cep: String): String {
        val digits = cep.filter { it.isDigit() }
        return when {
            digits.length <= 5 -> digits
            else -> "${digits.take(5)}-${digits.substring(5, minOf(8, digits.length))}"
        }
    }
    
    fun formatDate(date: String): String {
        val digits = date.filter { it.isDigit() }
        return when {
            digits.length <= 2 -> digits
            digits.length <= 4 -> "${digits.take(2)}/${digits.drop(2)}"
            else -> "${digits.take(2)}/${digits.substring(2, 4)}/${digits.substring(4, minOf(8, digits.length))}"
        }
    }
    
    fun cleanPhone(phone: String): String {
        return phone.filter { it.isDigit() }
    }
    
    fun cleanCep(cep: String): String {
        return cep.filter { it.isDigit() }
    }
}

