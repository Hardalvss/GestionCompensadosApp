package com.example.gestioncompensadosapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.example.gestioncompensadosapp.ui.screen.admin.EliminarUsuarioScreen
import com.example.gestioncompensadosapp.ui.screenAdmin.*
import com.example.gestioncompensadosapp.viewmodel.*

@Composable
fun AdminNavGraph(
    navController: NavHostController,
    authVM: AuthViewModel,
    usuarioVM: ModificarUsuarioViewmodel,
    agregarVM: AgregarUsuarioViewModel,
    eliminarVM: EliminarUsuarioViewModel,
    solicitudVM: SolicitudViewModel
) {

    NavHost(
        navController = navController,
        startDestination = "home_admin"
    ) {

        // HOME ADMIN
        composable("home_admin") {
            HomeAdminScreen(
                navController = navController,
                authViewModel = authVM
            )
        }

        // LISTAR SOLICITUDES
        composable("admin_listar_solicitudes") {
            ListarSolicitudesScreen(
                navController = navController,
                solicitudViewModel = solicitudVM
            )
        }

        // LISTAR USUARIOS
        composable("admin_listar_usuarios") {
            ListarUsuarioScreen(
                navController = navController,
                detalleVM = usuarioVM
            )
        }

        // AGREGAR USUARIO
        composable("admin_agregar_detalle") {
            AgregarUsuarioScreen(
                navController = navController,
                viewModel = agregarVM
            )
        }

        // MODIFICAR USUARIO
        composable("admin_modificar_usuario/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""

            ModificarUsuarioScreen(
                email = email,
                navController = navController,
                viewModel = usuarioVM
            )
        }

        // ELIMINAR USUARIO
        composable("admin_eliminar_usuario") {
            EliminarUsuarioScreen(
                navController = navController,
                detalleVM = usuarioVM,
                eliminarVM = eliminarVM
            )
        }
    }
}
