package com.example.gestioncompensadosapp.ui.screenAdmin

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.viewmodel.ModificarUsuarioViewmodel
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListarUsuarioScreen(
    navController: NavController,
    detalleVM: ModificarUsuarioViewmodel
) {

    val usuarios by detalleVM.usuarios.collectAsState()
    val loading by detalleVM.loading.collectAsState()
    val error by detalleVM.error.collectAsState()

    var query by remember { mutableStateOf("") }

    // Carga inicial
    LaunchedEffect(Unit) {
        detalleVM.listarUsuarios()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Usuarios") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // 🔍 Buscador
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Buscar usuario…") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            when {
                loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                error != null -> {
                    Text(
                        text = error ?: "Error desconocido",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                usuarios.isEmpty() -> {
                    Text(
                        "No hay usuarios registrados.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                else -> {

                    val filtrados = usuarios.filter { usuario ->
                        val texto = query.lowercase()
                        usuario.nombre?.lowercase()?.contains(texto) == true ||
                                usuario.apellido?.lowercase()?.contains(texto) == true ||
                                usuario.email?.lowercase()?.contains(texto) == true ||
                                usuario.rut?.lowercase()?.contains(texto) == true ||
                                usuario.area?.lowercase()?.contains(texto) == true
                    }

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(filtrados) { usuario ->

                            UsuarioCard(
                                usuario = usuario,
                                onClick = {
                                    navController.navigate("admin_modificar_usuario/${usuario.email}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UsuarioCard(
    usuario: UsuarioDetalle,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = usuario.email ?: "(sin correo)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            usuario.nombre?.let { Text("Nombre: $it") }
            usuario.apellido?.let { Text("Apellido: $it") }
            usuario.rut?.let { Text("RUT: $it") }
            usuario.cargo?.let { Text("Cargo: $it") }
            usuario.area?.let { Text("Área: $it") }

            Text("Días disponibles: ${usuario.diasDisponibles ?: 0}")
        }
    }
}
