package com.example.atividade_api.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val email: String,
    val telefone: String,
    val nascimento: String,
    val cep: String,
    val bairro: String,
    val logradouro: String,
    val numero: String,
    val estado: String,
    val cidade: String
)

