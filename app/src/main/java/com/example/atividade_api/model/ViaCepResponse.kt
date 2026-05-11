package com.example.atividade_api.model

import com.google.gson.annotations.SerializedName

data class ViaCepResponse(
    @SerializedName("cep")
    val cep: String? = null,
    
    @SerializedName("logradouro")
    val logradouro: String? = null,
    
    @SerializedName("complemento")
    val complemento: String? = null,
    
    @SerializedName("unidade")
    val unidade: String? = null,
    
    @SerializedName("bairro")
    val bairro: String? = null,
    
    @SerializedName("localidade")
    val cidade: String? = null,
    
    @SerializedName("uf")
    val uf: String? = null,
    
    @SerializedName("estado")
    val estado: String? = null,
    
    @SerializedName("regiao")
    val regiao: String? = null,
    
    @SerializedName("ibge")
    val ibge: String? = null,
    
    @SerializedName("gia")
    val gia: String? = null,
    
    @SerializedName("ddd")
    val ddd: String? = null,
    
    @SerializedName("siafi")
    val siafi: String? = null,
    
    @SerializedName("erro")
    val erro: Boolean? = null
)

