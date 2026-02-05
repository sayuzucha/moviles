package com.example.bloodboond.features.auth.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.auth.domain.entities.LoginRequest
import com.example.bloodboond.features.auth.domain.entities.RegisterRequest
import com.example.bloodboond.features.auth.presentation.viewmodels.AuthViewModel
import com.example.bloodboond.features.auth.presentation.viewmodels.AuthViewModelFactory

@Composable
fun AuthScreen(
    factory: AuthViewModelFactory,
    onLoginSuccess: () -> Unit
) {
    val viewModel: AuthViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(bottom = 16.dp))
        }

        uiState.error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // Login Button
        Button(
            onClick = {
                viewModel.login(LoginRequest("test@email.com", "123456"))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Register Button
        Button(
            onClick = {
                viewModel.register(
                    RegisterRequest(
                        nombre = "Nombre",
                        email = "email@test.com",
                        password = "123456",
                        tipoSangre = "A+",
                        telefono = "1234567890"
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register")
        }

        // Navegar cuando hay usuario
        uiState.user?.let { onLoginSuccess() }
    }
}
