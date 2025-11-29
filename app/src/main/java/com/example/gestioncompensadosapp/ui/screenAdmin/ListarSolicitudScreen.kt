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
import com.example.gestioncompensadosapp.data.model.Solicitud
import com.example.gestioncompensadosapp.viewmodel.SolicitudViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListarSolicitudesScreen(
    navController: NavController,
    solicitudViewModel: SolicitudViewModel
) {

    var solicitudExpandida by remember { mutableStateOf<Long?>(null) }

    // cargar solicitudes al entrar
    LaunchedEffect(Unit) {
        solicitudViewModel.listarTodas()
    }

    val solicitudes by solicitudViewModel.todas.collectAsState()
    val loading by solicitudViewModel.loading.collectAsState()
    val error by solicitudViewModel.error.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Solicitudes del Sistema") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            if (loading) {
                CircularProgressIndicator()
                return@Column
            }

            if (error != null) {
                Text("Error: $error", color = MaterialTheme.colorScheme.error)
            }

            if (solicitudes.isEmpty()) {
                Text("No hay solicitudes registradas.")
                return@Column
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(solicitudes) { solicitud ->

                    SolicitudCardAdmin(
                        solicitud = solicitud,
                        expandida = solicitudExpandida == solicitud.id,
                        onExpand = { solicitudExpandida = if (solicitudExpandida == solicitud.id) null else solicitud.id },
                        onAprobar = {
                            solicitud.id?.let { solicitudViewModel.aprobar(it) }
                        },
                        onRechazar = {
                            solicitud.id?.let { solicitudViewModel.rechazar(it) }
                        },
                        onEliminar = {
                            solicitud.id?.let { solicitudViewModel.eliminar(it) }
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun SolicitudCardAdmin(
    solicitud: Solicitud,
    expandida: Boolean,
    onExpand: () -> Unit,
    onAprobar: () -> Unit,
    onRechazar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onExpand() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text("ID: ${solicitud.id}", fontWeight = FontWeight.Bold)
            Text("Usuario: ${solicitud.emailUsuario}")
            Text("Tipo: ${solicitud.tipo}")
            Text("Estado: ${solicitud.estado}")

            if (expandida) {
                Spacer(modifier = Modifier.height(10.dp))

                Divider()

                Spacer(modifier = Modifier.height(10.dp))

                // Detalles
                Text("Motivo: ${solicitud.motivo ?: "—"}")
                Text("Fecha inicio: ${solicitud.fechaInicio ?: "—"}")
                Text("Fecha fin: ${solicitud.fechaFin ?: "—"}")
                Text("Horas: ${solicitud.horas ?: "—"}")
                Text("Días solicitados: ${solicitud.diasSolicitados}")

                Spacer(modifier = Modifier.height(12.dp))

                // Botones
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Button(onClick = onAprobar) {
                        Text("Aprobar")
                    }
                    Button(
                        onClick = onRechazar,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Rechazar")
                    }
                    Button(
                        onClick = onEliminar,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Eliminar")
                    }
                }
            }
        }
    }
}
