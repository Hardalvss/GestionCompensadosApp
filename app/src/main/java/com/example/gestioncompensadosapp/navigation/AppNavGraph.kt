package com.example.gestioncompensadosapp.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.compose.ui.Modifier
import com.example.gestioncompensadosapp.ui.screen.*
import com.example.gestioncompensadosapp.ui.screen.admin.EliminarUsuarioScreen
import com.example.gestioncompensadosapp.ui.screenAdmin.*
import com.example.gestioncompensadosapp.viewmodel.*

@Composable
fun AppNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel = viewModel(),
    modifier: Modifier = Modifier
) {

    // 🔥 ViewModels únicos en toda la app
    val usuarioVM: ModificarUsuarioViewmodel = viewModel()
    val agregarVM: AgregarUsuarioViewModel = viewModel()
    val eliminarVM: EliminarUsuarioViewModel = viewModel()
    val solicitudVM: SolicitudViewModel = viewModel()

    val rol by authViewModel.rol.collectAsState(initial = null)

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {

        // -------------------------
        // LOGIN
        // -------------------------
        composable("login") {
            LoginScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }

        // -------------------------
        // REDIRECT (después de login)
        // -------------------------
        composable("redirect") {

            when (rol) {

                null -> Text("Cargando rol...")

                "ADMIN", "admin" -> {
                    navController.navigate("admin_graph") {
                        popUpTo("login") { inclusive = true }
                    }
                }

                "USER", "user" -> {
                    navController.navigate("user_graph") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            }
        }

        // -----------------------------------------
        // USUARIO NORMAL
        // -----------------------------------------
        navigation(
            startDestination = "home_user",
            route = "user_graph"
        ) {

            composable("home_user") {
                HomeScreen(
                    navController = navController
                )
            }


            composable("perfil") {
                PerfilScreen(
                    navController = navController,
                    authViewModel = authViewModel
                )
            }

            composable("mis_solicitudes") {
                SolicitudScreen(
                    navController = navController,
                    solicitudViewModel = solicitudVM
                )
            }

            composable("crear_solicitud") {
                CrearSolicitudScreen(
                    navController = navController,
                    solicitudViewModel = solicitudVM
                )
            }
        }

        // -----------------------------------------
        // ADMIN
        // -----------------------------------------
        navigation(
            startDestination = "home_admin",
            route = "admin_graph"
        ) {

            // HOME ADMIN
            composable("home_admin") {
                HomeAdminScreen(
                    navController = navController,
                    authViewModel = authViewModel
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

            // MODIFICAR USUARIO POR EMAIL
            composable("admin_modificar_usuario/{email}") { backStack ->
                val email = backStack.arguments?.getString("email") ?: ""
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
}
