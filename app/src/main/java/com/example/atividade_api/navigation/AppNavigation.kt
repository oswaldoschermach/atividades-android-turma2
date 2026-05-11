package com.example.atividade_api.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.atividade_api.repository.ContactRepository
import com.example.atividade_api.repository.ViaCepRepository
import com.example.atividade_api.ui.screens.ContactFormScreen
import com.example.atividade_api.ui.screens.ContactListScreen
import com.example.atividade_api.viewmodel.ContactFormViewModel
import com.example.atividade_api.viewmodel.ContactListViewModel

@Composable
fun AppNavigation(
    contactRepository: ContactRepository,
    viaCepRepository: ViaCepRepository
) {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Routes.ContactList.route
    ) {
        composable(Routes.ContactList.route) {
            val viewModel: ContactListViewModel = viewModel(
                factory = ContactListViewModel.Factory(contactRepository)
            )
            
            ContactListScreen(
                viewModel = viewModel,
                onAddContact = {
                    navController.navigate(Routes.ContactForm.createRoute())
                },
                onEditContact = { contact ->
                    navController.navigate(Routes.ContactForm.createRoute(contact.id))
                }
            )
        }
        
        composable(
            route = Routes.ContactForm.route,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: 0L
            
            val viewModel: ContactFormViewModel = viewModel(
                factory = ContactFormViewModel.Factory(contactRepository, viaCepRepository)
            )
            
            ContactFormScreen(
                viewModel = viewModel,
                contactId = contactId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

