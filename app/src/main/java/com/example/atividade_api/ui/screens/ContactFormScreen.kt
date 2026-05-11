package com.example.atividade_api.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.atividade_api.ui.components.AppButton
import com.example.atividade_api.ui.components.AppTextField
import com.example.atividade_api.ui.components.DatePickerField
import com.example.atividade_api.ui.components.LoadingView
import com.example.atividade_api.viewmodel.ContactFormViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactFormScreen(
    viewModel: ContactFormViewModel,
    contactId: Long,
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scrollState = rememberScrollState()
    
    LaunchedEffect(contactId) {
        if (contactId > 0) {
            viewModel.loadContact(contactId)
        }
    }
    
    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            onNavigateBack()
        }
    }
    
    LaunchedEffect(uiState.error) {
        uiState.error?.let { error ->
            snackbarHostState.showSnackbar(error)
            viewModel.clearError()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (uiState.isEditing) "Editar Contato" else "Novo Contato",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading && uiState.isEditing && uiState.nome.isEmpty()) {
                LoadingView()
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Informações Pessoais",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    
                    AppTextField(
                        value = uiState.nome,
                        onValueChange = viewModel::updateNome,
                        label = "Nome completo",
                        error = uiState.nomeError,
                        capitalization = KeyboardCapitalization.Words
                    )
                    
                    AppTextField(
                        value = uiState.email,
                        onValueChange = viewModel::updateEmail,
                        label = "E-mail",
                        error = uiState.emailError,
                        keyboardType = KeyboardType.Email,
                        capitalization = KeyboardCapitalization.None
                    )
                    
                    AppTextField(
                        value = uiState.telefone,
                        onValueChange = viewModel::updateTelefone,
                        label = "Telefone",
                        error = uiState.telefoneError,
                        keyboardType = KeyboardType.Phone,
                        maxLength = 15
                    )
                    
                    DatePickerField(
                        value = uiState.nascimento,
                        onDateSelected = viewModel::updateNascimento,
                        label = "Data de nascimento",
                        error = uiState.nascimentoError
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Endereço",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    
                    AppTextField(
                        value = uiState.cep,
                        onValueChange = viewModel::updateCep,
                        label = "CEP",
                        error = uiState.cepError,
                        keyboardType = KeyboardType.Number,
                        maxLength = 9,
                        supportingText = uiState.cepMessage,
                        trailingIcon = {
                            if (uiState.isCepLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.dp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Buscar CEP",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    )
                    
                    AppTextField(
                        value = uiState.logradouro,
                        onValueChange = viewModel::updateLogradouro,
                        label = "Logradouro",
                        readOnly = uiState.isCepLoading
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppTextField(
                            value = uiState.numero,
                            onValueChange = viewModel::updateNumero,
                            label = "Número",
                            error = uiState.numeroError,
                            keyboardType = KeyboardType.Text,
                            modifier = Modifier.weight(1f)
                        )
                        
                        AppTextField(
                            value = uiState.bairro,
                            onValueChange = viewModel::updateBairro,
                            label = "Bairro",
                            readOnly = uiState.isCepLoading,
                            modifier = Modifier.weight(2f)
                        )
                    }
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppTextField(
                            value = uiState.cidade,
                            onValueChange = viewModel::updateCidade,
                            label = "Cidade",
                            readOnly = uiState.isCepLoading,
                            modifier = Modifier.weight(2f)
                        )
                        
                        AppTextField(
                            value = uiState.estado,
                            onValueChange = viewModel::updateEstado,
                            label = "UF",
                            readOnly = uiState.isCepLoading,
                            modifier = Modifier.weight(1f),
                            imeAction = ImeAction.Done
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    AppButton(
                        text = if (uiState.isEditing) "Atualizar Contato" else "Salvar Contato",
                        onClick = viewModel::saveContact,
                        isLoading = uiState.isLoading
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

