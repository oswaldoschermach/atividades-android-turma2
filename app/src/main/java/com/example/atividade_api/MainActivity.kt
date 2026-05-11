package com.example.atividade_api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.atividade_api.database.AppDatabase
import com.example.atividade_api.navigation.AppNavigation
import com.example.atividade_api.network.RetrofitClient
import com.example.atividade_api.repository.ContactRepository
import com.example.atividade_api.repository.ViaCepRepository
import com.example.atividade_api.ui.theme.AtividadeapiTheme

class MainActivity : ComponentActivity() {
    
    private lateinit var contactRepository: ContactRepository
    private lateinit var viaCepRepository: ViaCepRepository
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val database = AppDatabase.getDatabase(applicationContext)
        contactRepository = ContactRepository(database.contactDao())
        viaCepRepository = ViaCepRepository(RetrofitClient.viaCepService)
        
        enableEdgeToEdge()
        setContent {
            AtividadeapiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        contactRepository = contactRepository,
                        viaCepRepository = viaCepRepository
                    )
                }
            }
        }
    }
}
