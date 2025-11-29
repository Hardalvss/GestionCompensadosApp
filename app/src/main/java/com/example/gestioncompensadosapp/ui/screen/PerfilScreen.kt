package com.example.gestioncompensadosapp.ui.screen

import android.R.attr.text
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import com.example.gestioncompensadosapp.viewmodel.UsuarioViewModel

@Composable
fun PerfilScreen(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    usuarioViewModel: UsuarioViewModel = viewModel(),
    modifier: Modifier = Modifier
) {

    val token by authViewModel.jwtToken.collectAsState()

    val perfil by usuarioViewModel.miPerfil.collectAsState()
    val loading by usuarioViewModel.loading.collectAsState()
    val error by usuarioViewModel.error.collectAsState()

    // Cargar perfil
    LaunchedEffect(token) {
        if (!token.isNullOrEmpty()) {
            usuarioViewModel.cargarMiPerfil(token!!)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        // 🔙 Botón atrás
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Título + Avatar
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(70.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Mi Perfil",
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // LOADING
        if (loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return@Column
        }

        // ERROR
        error?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        // PERFIL CARGADO
        perfil?.let { user ->

            PerfilItem("Correo", user.email)
            PerfilItem("Nombre", user.nombre)
            PerfilItem("Apellido", user.apellido)
            PerfilItem("RUT", user.rut)
            PerfilItem("Cargo", user.cargo)
            PerfilItem("Área", user.area)
            PerfilItem("Días disponibles", user.diasDisponibles?.toString())
        }
    }
}

@Composable
fun PerfilItem(titulo: String, valor: String?) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = titulo,   // ✅ CORREGIDO
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = valor ?: "-",   // ✅ CORREGIDO
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

