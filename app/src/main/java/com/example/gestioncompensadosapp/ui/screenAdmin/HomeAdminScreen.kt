package com.example.gestioncompensadosapp.ui.screenAdmin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gestioncompensadosapp.viewmodel.AuthViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.scale

@Composable
fun HomeAdminScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Título principal
        Text(
            text = "Panel de Administrador",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center
        )

        // ---------------------------
        // 🔵 SOLICITUDES
        // ---------------------------
        SectionTitle("Solicitudes")

        AnimatedAdminButton(
            text = "Listar Solicitudes",
            icon = Icons.Default.List,
            onClick = { navController.navigate("admin_listar_solicitudes") }
        )

        // ---------------------------
        // 🟢 GESTIÓN DE USUARIOS
        // ---------------------------
        SectionTitle("Gestión de Usuarios")

        AnimatedAdminButton(
            text = "Registrar Usuario",
            icon = Icons.Default.PersonAdd,
            onClick = { navController.navigate("admin_agregar_detalle") }
        )

        AnimatedAdminButton(
            text = "Listar Usuarios",
            icon = Icons.Default.Groups,
            onClick = { navController.navigate("admin_listar_usuarios") }
        )

        AnimatedAdminButton(
            text = "Eliminar Usuario",
            icon = Icons.Default.Delete,
            onClick = { navController.navigate("admin_eliminar_usuario") }
        )

        Spacer(modifier = Modifier.height(40.dp))

        // ---------------------------
        // 🔴 CERRAR SESIÓN (CORREGIDO)
        // ---------------------------
        AnimatedAdminButton(
            text = "Cerrar Sesion",
            icon = Icons.Default.ExitToApp,
            onClick = {
                authViewModel.logout()
                navController.navigate("login") {
                    popUpTo(0) { inclusive = true }   // 🔥 Logout REAL Y SEGURO
                }
            }
        )
    }
}

@Composable
fun AnimatedAdminButton(
    text: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        label = ""
    )

    Button(
        onClick = {
            pressed = true
            onClick()
            pressed = false
        },
        interactionSource = remember { MutableInteractionSource() },
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .scale(scale),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null)
            Text(text)
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 4.dp),
        textAlign = TextAlign.Start
    )
}
