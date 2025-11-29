package com.example.gestioncompensadosapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val rol by authViewModel.rol.collectAsState()
    val loginError by authViewModel.loginError.collectAsState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf("") }

    /**
     * 🚀 NAVEGAR SOLO CUANDO EL ROL YA ESTÁ LISTO
     * Esto evita quedarse pegado en "Cargando rol..."
     */
    LaunchedEffect(rol) {
        if (!rol.isNullOrEmpty()) {
            navController.navigate("redirect") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Iniciar Sesion",
            style = MaterialTheme.typography.headlineSmall
        )

        // EMAIL
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        // PASSWORD
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contrasena") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        // Error local (campos vacíos)
        if (localError.isNotEmpty()) {
            Text(localError, color = MaterialTheme.colorScheme.error)
        }

        // Error del backend
        loginError?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        // BOTÓN LOGIN
        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    localError = "Complete todos los campos"
                } else {
                    localError = ""
                    authViewModel.login(email, password)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ingresar")
        }

        // IR A REGISTER
        TextButton(
            onClick = { navController.navigate("register") }
        ) {
            Text("Crear cuenta")
        }
    }
}
