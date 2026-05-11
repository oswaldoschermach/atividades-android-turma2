package com.example.atividade_api.repository

import com.example.atividade_api.database.ContactDao
import com.example.atividade_api.model.Contact
import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {
    
    val allContacts: Flow<List<Contact>> = contactDao.getAll()
    
    suspend fun getById(id: Long): Contact? {
        return contactDao.getById(id)
    }
    
    suspend fun insert(contact: Contact): Long {
        return contactDao.insert(contact)
    }
    
    suspend fun update(contact: Contact) {
        contactDao.update(contact)
    }
    
    suspend fun delete(contact: Contact) {
        contactDao.delete(contact)
    }
    
    suspend fun deleteById(id: Long) {
        contactDao.deleteById(id)
    }
}

