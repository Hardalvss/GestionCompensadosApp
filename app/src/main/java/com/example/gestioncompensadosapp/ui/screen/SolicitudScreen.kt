package com.example.gestioncompensadosapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import com.example.gestioncompensadosapp.viewmodel.SolicitudViewModel
import com.example.gestioncompensadosapp.utils.JwtUtils
import com.example.gestioncompensadosapp.ui.components.SolicitudCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolicitudScreen(
    navController: NavController,
    solicitudViewModel: SolicitudViewModel,
    modifier: Modifier = Modifier
) {
    val authViewModel: AuthViewModel = viewModel()

    val token by authViewModel.jwtToken.collectAsState()

    val solicitudes by solicitudViewModel.misSolicitudes.collectAsState()
    val loading by solicitudViewModel.loading.collectAsState()
    val error by solicitudViewModel.error.collectAsState()

    var rol by remember { mutableStateOf<String?>(null) }
    var email by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(token) {
        if (!token.isNullOrEmpty()) {
            rol = JwtUtils.getRoleFromToken(token!!)
            email = JwtUtils.getEmailFromToken(token!!)

            if (!email.isNullOrEmpty()) {
                solicitudViewModel.cargarMisSolicitudes(email!!)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Solicitudes") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            when {
                loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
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

                else -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        items(solicitudes) { solicitud ->

                            SolicitudCard(solicitud)

                            if (rol == "ADMIN") {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {

                                    Button(
                                        onClick = {
                                            solicitudViewModel.aprobar(solicitud.id!!)
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Aprobar")
                                    }

                                    Button(
                                        onClick = {
                                            solicitudViewModel.rechazar(solicitud.id!!)
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.error
                                        )
                                    ) {
                                        Text("Rechazar")
                                    }
                                }
                            }

                        }
                    }
                }
            }
        }
    }
}
