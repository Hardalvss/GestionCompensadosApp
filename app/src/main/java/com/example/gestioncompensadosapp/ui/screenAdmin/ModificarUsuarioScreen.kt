package com.example.gestioncompensadosapp.ui.screenAdmin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.data.model.UsuarioDetalle
import com.example.gestioncompensadosapp.viewmodel.ModificarUsuarioViewmodel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModificarUsuarioScreen(
    email: String,
    navController: NavController,
    viewModel: ModificarUsuarioViewmodel
) {

    // Estados del ViewModel
    val usuario by viewModel.usuario.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    val mensaje by viewModel.mensaje.collectAsState()
    val actualizado by viewModel.actualizado.collectAsState()

    // Cargar usuario APENAS entremos
    LaunchedEffect(email) {
        viewModel.obtenerUsuario(email)
    }

    // Volver atrás al actualizar correctamente
    LaunchedEffect(actualizado) {
        if (actualizado) {
            navController.popBackStack()
            viewModel.resetEstado()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Modificar Usuario") },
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

            // =========================
            // LOADING
            // =========================
            if (loading) {
                LoadingUI()
                return@Column
            }

            // =========================
            // ERROR
            // =========================
            if (error != null) {
                ErrorUI(error!!)
                return@Column
            }

            // =========================
            // FORMULARIO
            // =========================
            usuario?.let { user ->
                ModificarUsuarioForm(
                    usuario = user,
                    errorUpdate = mensaje,
                    loadingUpdate = loading,
                    onGuardar = { datos ->
                        viewModel.actualizarUsuario(email, datos)
                    }
                )
            }
        }
    }
}


@Composable
private fun LoadingUI() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(Modifier.height(10.dp))
        Text("Cargando usuario…")
    }
}

@Composable
private fun ErrorUI(msg: String) {
    Text(
        text = msg,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
private fun ModificarUsuarioForm(
    usuario: UsuarioDetalle,
    loadingUpdate: Boolean,
    errorUpdate: String?,
    onGuardar: (UsuarioDetalle) -> Unit
) {

    var nombre by remember { mutableStateOf(usuario.nombre ?: "") }
    var apellido by remember { mutableStateOf(usuario.apellido ?: "") }
    var rut by remember { mutableStateOf(usuario.rut ?: "") }
    var cargo by remember { mutableStateOf(usuario.cargo ?: "") }
    var area by remember { mutableStateOf(usuario.area ?: "") }
    var dias by remember { mutableStateOf(usuario.diasDisponibles?.toString() ?: "0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        // Email bloqueado
        OutlinedTextField(
            value = usuario.email ?: "",
            onValueChange = {},
            readOnly = true,
            enabled = false,
            label = { Text("Email (No editable)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = apellido,
            onValueChange = { apellido = it },
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rut,
            onValueChange = { rut = it },
            label = { Text("RUT") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cargo,
            onValueChange = { cargo = it },
            label = { Text("Cargo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = area,
            onValueChange = { area = it },
            label = { Text("Área") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = dias,
            onValueChange = { dias = it },
            label = { Text("Días disponibles") },
            modifier = Modifier.fillMaxWidth()
        )

        // Error update
        errorUpdate?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = {
                onGuardar(
                    UsuarioDetalle(
                        nombre = nombre,
                        apellido = apellido,
                        email = usuario.email,
                        rut = rut,
                        cargo = cargo,
                        area = area,
                        diasDisponibles = dias.toIntOrNull() ?: 0
                    )
                )
            },
            enabled = !loadingUpdate,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (loadingUpdate) "Guardando..." else "Guardar Cambios")
        }
    }
}
