package com.example.atividade_api.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.atividade_api.model.Contact
import com.example.atividade_api.repository.CepResult
import com.example.atividade_api.repository.ContactRepository
import com.example.atividade_api.repository.ViaCepRepository
import com.example.atividade_api.utils.MaskUtils
import com.example.atividade_api.utils.ValidationUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ContactFormUiState(
    val id: Long = 0,
    val nome: String = "",
    val email: String = "",
    val telefone: String = "",
    val nascimento: String = "",
    val cep: String = "",
    val bairro: String = "",
    val logradouro: String = "",
    val numero: String = "",
    val estado: String = "",
    val cidade: String = "",
    
    val nomeError: String? = null,
    val emailError: String? = null,
    val telefoneError: String? = null,
    val nascimentoError: String? = null,
    val cepError: String? = null,
    val numeroError: String? = null,
    
    val isLoading: Boolean = false,
    val isCepLoading: Boolean = false,
    val isSaved: Boolean = false,
    val error: String? = null,
    val cepMessage: String? = null,
    val isEditing: Boolean = false
)

class ContactFormViewModel(
    private val contactRepository: ContactRepository,
    private val viaCepRepository: ViaCepRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ContactFormUiState())
    val uiState: StateFlow<ContactFormUiState> = _uiState.asStateFlow()
    
    fun loadContact(contactId: Long) {
        if (contactId <= 0) return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                val contact = contactRepository.getById(contactId)
                if (contact != null) {
                    _uiState.value = _uiState.value.copy(
                        id = contact.id,
                        nome = contact.nome,
                        email = contact.email,
                        telefone = MaskUtils.formatPhone(contact.telefone),
                        nascimento = MaskUtils.formatDate(contact.nascimento),
                        cep = MaskUtils.formatCep(contact.cep),
                        bairro = contact.bairro,
                        logradouro = contact.logradouro,
                        numero = contact.numero,
                        estado = contact.estado,
                        cidade = contact.cidade,
                        isLoading = false,
                        isEditing = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Contato não encontrado"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Erro ao carregar contato: ${e.message}"
                )
            }
        }
    }
    
    fun updateNome(value: String) {
        _uiState.value = _uiState.value.copy(
            nome = value,
            nomeError = null
        )
    }
    
    fun updateEmail(value: String) {
        _uiState.value = _uiState.value.copy(
            email = value,
            emailError = null
        )
    }
    
    fun updateTelefone(value: String) {
        val formatted = MaskUtils.formatPhone(value)
        _uiState.value = _uiState.value.copy(
            telefone = formatted,
            telefoneError = null
        )
    }
    
    fun updateNascimento(value: String) {
        val formatted = MaskUtils.formatDate(value)
        _uiState.value = _uiState.value.copy(
            nascimento = formatted,
            nascimentoError = null
        )
    }
    
    fun updateCep(value: String) {
        val formatted = MaskUtils.formatCep(value)
        _uiState.value = _uiState.value.copy(
            cep = formatted,
            cepError = null,
            cepMessage = null
        )
        
        val cleanCep = MaskUtils.cleanCep(formatted)
        if (cleanCep.length == 8) {
            searchCep(cleanCep)
        }
    }
    
    private fun searchCep(cep: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isCepLoading = true, cepMessage = null)
            
            when (val result = viaCepRepository.getCepInfo(cep)) {
                is CepResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isCepLoading = false,
                        bairro = result.data.bairro ?: "",
                        logradouro = result.data.logradouro ?: "",
                        estado = result.data.uf ?: "",
                        cidade = result.data.cidade ?: "",
                        cepMessage = "CEP encontrado!"
                    )
                }
                is CepResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isCepLoading = false,
                        cepError = result.message
                    )
                }
                CepResult.Loading -> {
                    // Already handling loading state
                }
            }
        }
    }
    
    fun updateBairro(value: String) {
        _uiState.value = _uiState.value.copy(bairro = value)
    }
    
    fun updateLogradouro(value: String) {
        _uiState.value = _uiState.value.copy(logradouro = value)
    }
    
    fun updateNumero(value: String) {
        _uiState.value = _uiState.value.copy(
            numero = value,
            numeroError = null
        )
    }
    
    fun updateEstado(value: String) {
        _uiState.value = _uiState.value.copy(estado = value)
    }
    
    fun updateCidade(value: String) {
        _uiState.value = _uiState.value.copy(cidade = value)
    }
    
    fun saveContact() {
        val state = _uiState.value
        
        val nomeError = ValidationUtils.validateName(state.nome)
        val emailError = ValidationUtils.validateEmail(state.email)
        val telefoneError = ValidationUtils.validatePhone(state.telefone)
        val nascimentoError = ValidationUtils.validateDate(state.nascimento)
        val cepError = ValidationUtils.validateCep(state.cep)
        val numeroError = ValidationUtils.validateNumero(state.numero)
        
        if (listOf(nomeError, emailError, telefoneError, nascimentoError, cepError, numeroError).any { it != null }) {
            _uiState.value = _uiState.value.copy(
                nomeError = nomeError,
                emailError = emailError,
                telefoneError = telefoneError,
                nascimentoError = nascimentoError,
                cepError = cepError,
                numeroError = numeroError
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                val contact = Contact(
                    id = state.id,
                    nome = state.nome.trim(),
                    email = state.email.trim(),
                    telefone = MaskUtils.cleanPhone(state.telefone),
                    nascimento = state.nascimento.filter { it.isDigit() },
                    cep = MaskUtils.cleanCep(state.cep),
                    bairro = state.bairro.trim(),
                    logradouro = state.logradouro.trim(),
                    numero = state.numero.trim(),
                    estado = state.estado.trim(),
                    cidade = state.cidade.trim()
                )
                
                if (state.isEditing) {
                    contactRepository.update(contact)
                } else {
                    contactRepository.insert(contact)
                }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isSaved = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Erro ao salvar contato: ${e.message}"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    class Factory(
        private val contactRepository: ContactRepository,
        private val viaCepRepository: ViaCepRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ContactFormViewModel::class.java)) {
                return ContactFormViewModel(contactRepository, viaCepRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

