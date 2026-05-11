package com.example.atividade_api.navigation

sealed class Routes(val route: String) {
    object ContactList : Routes("contact_list")
    object ContactForm : Routes("contact_form/{contactId}") {
        fun createRoute(contactId: Long = 0) = "contact_form/$contactId"
    }
}

