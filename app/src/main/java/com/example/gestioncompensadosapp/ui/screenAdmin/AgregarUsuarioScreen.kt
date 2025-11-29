package com.example.gestioncompensadosapp.ui.screenAdmin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.viewmodel.AgregarUsuarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarUsuarioScreen(
    navController: NavController,
    viewModel: AgregarUsuarioViewModel,
    modifier: Modifier = Modifier
) {

    // Campos del formulario
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var rut by remember { mutableStateOf("") }
    var cargo by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var dias by remember { mutableStateOf("") }

    // ROL
    var rolExpanded by remember { mutableStateOf(false) }
    var rol by remember { mutableStateOf("USER") } // Valor por defecto

    val roles = listOf("USER", "ADMIN")

    val mensaje by viewModel.mensaje.collectAsState()
    val snackbarHost = remember { SnackbarHostState() }

    val scrollState = rememberLazyListState()

    LaunchedEffect(mensaje) {
        if (!mensaje.isNullOrBlank()) {
            snackbarHost.showSnackbar(mensaje!!)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Usuario") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHost) }
    ) { padding ->

        LazyColumn(
            state = scrollState,
            modifier = modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // AUTENTICACIÓN
            item {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation()
                )
            }

            item {
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirmar Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation()
                )
            }

            item {
                if (password != confirmPassword && confirmPassword.isNotEmpty()) {
                    Text(
                        text = "Las contraseñas no coinciden",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // SELECTOR DE ROL
            item {
                ExposedDropdownMenuBox(
                    expanded = rolExpanded,
                    onExpandedChange = { rolExpanded = !rolExpanded }
                ) {
                    OutlinedTextField(
                        value = rol,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Rol del usuario") },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = rolExpanded)
                        }
                    )

                    ExposedDropdownMenu(
                        expanded = rolExpanded,
                        onDismissRequest = { rolExpanded = false }
                    ) {
                        roles.forEach { opcion ->
                            DropdownMenuItem(
                                text = { Text(opcion) },
                                onClick = {
                                    rol = opcion
                                    rolExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            item {
                Divider(thickness = 1.dp)
            }

            // DATOS DEL USUARIO DETALLE
            item {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = apellido,
                    onValueChange = { apellido = it },
                    label = { Text("Apellido") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = rut,
                    onValueChange = { rut = it },
                    label = { Text("RUT") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = cargo,
                    onValueChange = { cargo = it },
                    label = { Text("Cargo") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = area,
                    onValueChange = { area = it },
                    label = { Text("Área") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                OutlinedTextField(
                    value = dias,
                    onValueChange = { dias = it },
                    label = { Text("Días disponibles") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // BOTÓN GUARDAR
            item {
                Button(
                    onClick = {

                        if (password != confirmPassword) {
                            viewModel.setMensaje("Las contraseñas no coinciden")
                            return@Button
                        }

                        // 1. Crear cuenta en AUTH con ROL
                        viewModel.registrarCuenta(
                            email = email,
                            password = password,
                            rol = rol
                        )

                        // 2. Crear detalles
                        val usuario = UsuarioDetalle(
                            email = email,
                            nombre = nombre,
                            apellido = apellido,
                            rut = rut,
                            cargo = cargo,
                            area = area,
                            diasDisponibles = dias.toIntOrNull() ?: 0
                        )

                        viewModel.registrarDetalle(usuario)

                        // Limpiar formulario
                        email = ""
                        password = ""
                        confirmPassword = ""
                        nombre = ""
                        apellido = ""
                        rut = ""
                        cargo = ""
                        area = ""
                        dias = ""
                        rol = "USER"
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = email.isNotBlank() &&
                            password.isNotBlank() &&
                            nombre.isNotBlank()
                ) {
                    Text("Registrar Usuario")
                }
            }
        }
    }
}
