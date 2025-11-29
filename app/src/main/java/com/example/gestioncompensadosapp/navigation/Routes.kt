package com.example.gestioncompensadosapp.navigation

sealed class Routes(val route: String) {

    // Auth
    data object Login : Routes("login")
    data object Redirect : Routes("redirect")

    // User Graph
    data object HomeUser : Routes("home_user")
    data object Perfil : Routes("perfil")
    data object CrearSolicitud : Routes("crear_solicitud")
    data object MisSolicitudes : Routes("mis_solicitudes")

    // Admin Graph
    data object HomeAdmin : Routes("home_admin")
    data object ListarSolicitudesAdmin : Routes("admin_listar_solicitudes")
    data object ListarUsuariosAdmin : Routes("admin_listar_usuarios")
    data object AgregarUsuario : Routes("admin_agregar_detalle")
    data object ModificarUsuario : Routes("admin_modificar_usuario/{email}")
    data object EliminarUsuario : Routes("admin_eliminar_usuario")
}
