package com.example.atividade_api.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.atividade_api.model.Contact
import com.example.atividade_api.repository.ContactRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ContactListUiState(
    val contacts: List<Contact> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)

class ContactListViewModel(
    private val contactRepository: ContactRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ContactListUiState())
    val uiState: StateFlow<ContactListUiState> = _uiState.asStateFlow()
    
    init {
        loadContacts()
    }
    
    private fun loadContacts() {
        viewModelScope.launch {
            contactRepository.allContacts.collect { contacts ->
                _uiState.value = ContactListUiState(
                    contacts = contacts,
                    isLoading = false
                )
            }
        }
    }
    
    fun deleteContact(contact: Contact) {
        viewModelScope.launch {
            try {
                contactRepository.delete(contact)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Erro ao excluir contato: ${e.message}"
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    class Factory(
        private val contactRepository: ContactRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ContactListViewModel::class.java)) {
                return ContactListViewModel(contactRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

