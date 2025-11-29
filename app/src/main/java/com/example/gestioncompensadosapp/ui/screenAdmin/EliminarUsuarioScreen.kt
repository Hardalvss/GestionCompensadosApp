package com.example.gestioncompensadosapp.ui.screen.admin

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
import com.example.gestioncompensadosapp.viewmodel.EliminarUsuarioViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EliminarUsuarioScreen(
    navController: NavController,
    detalleVM: ModificarUsuarioViewmodel,
    eliminarVM: EliminarUsuarioViewModel
) {

    val usuarios by detalleVM.usuarios.collectAsState()
    val loading by detalleVM.loading.collectAsState()
    val error by detalleVM.error.collectAsState()

    val loadingEliminar by eliminarVM.loading.collectAsState()
    val errorEliminar by eliminarVM.error.collectAsState()
    val eliminado by eliminarVM.estado.collectAsState()

    var usuarioSeleccionado by remember { mutableStateOf<String?>(null) }
    var confirmando by remember { mutableStateOf(false) }

    // Carga inicial
    LaunchedEffect(Unit) {
        detalleVM.listarUsuarios()
    }

    // Si se eliminó correctamente → volver
    LaunchedEffect(eliminado) {
        if (eliminado == true) {
            eliminarVM.resetEstado()
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eliminar Usuario") },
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

            Text(
                "Selecciona un usuario para eliminarlo:",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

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
                        color = MaterialTheme.colorScheme.error
                    )
                }

                usuarios.isEmpty() -> {
                    Text("No hay usuarios disponibles.")
                }

                else -> {

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(usuarios) { usuario ->

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        usuarioSeleccionado = usuario.email
                                        confirmando = true
                                    },
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Column(Modifier.padding(16.dp)) {

                                    Text(
                                        usuario.email ?: "",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )

                                    usuario.nombre?.let { Text("Nombre: $it") }
                                    usuario.apellido?.let { Text("Apellido: $it") }
                                    usuario.rut?.let { Text("RUT: $it") }
                                    usuario.area?.let { Text("Área: $it") }

                                    Text("Días disponibles: ${usuario.diasDisponibles ?: 0}")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Dialogo de confirmación
        if (confirmando && usuarioSeleccionado != null) {
            AlertDialog(
                onDismissRequest = { confirmando = false },
                title = { Text("¿Eliminar usuario?") },
                text = { Text("Esta acción es permanente y no se puede deshacer.") },

                confirmButton = {
                    TextButton(
                        onClick = {
                            eliminarVM.eliminarUsuario(usuarioSeleccionado!!)
                            confirmando = false
                        }
                    ) {
                        Text("Eliminar", color = MaterialTheme.colorScheme.error)
                    }
                },

                dismissButton = {
                    TextButton(
                        onClick = { confirmando = false }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}
