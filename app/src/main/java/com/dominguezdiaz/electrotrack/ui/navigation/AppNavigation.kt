package com.dominguezdiaz.electrotrack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable

import com.dominguezdiaz.electrotrack.ui.screen.InicioSesion
import com.dominguezdiaz.electrotrack.ui.screen.MenuUsuario
import com.dominguezdiaz.electrotrack.ui.screen.MenuAdministrador
import com.dominguezdiaz.electrotrack.ui.screen.RegistrarAsistencia
import com.dominguezdiaz.electrotrack.ui.screen.RevisarAsistencias
import com.dominguezdiaz.electrotrack.ui.screen.AsignarTrabajo
import com.dominguezdiaz.electrotrack.ui.screen.MisTrabajos
import com.dominguezdiaz.electrotrack.ui.screen.GestionarTrabajos
import com.dominguezdiaz.electrotrack.ui.screen.RegistrarInforme
import com.dominguezdiaz.electrotrack.ui.screen.RevisarInformes
import com.dominguezdiaz.electrotrack.ui.screen.ConsultarClima
import com.dominguezdiaz.electrotrack.ui.screen.RegistrarUsuario
import com.dominguezdiaz.electrotrack.ui.screen.GestionarUsuarios
import com.dominguezdiaz.electrotrack.ui.viewmodel.LoginViewModel


object Routes {

    const val LOGIN = "login"
    const val USUARIO = "usuario"
    const val ADMINISTRADOR = "administrador"
    const val ASISTENCIA = "asistencia"
    const val REVISAR_ASISTENCIAS = "revisar_asistencias"
    const val ASIGNAR_TRABAJO = "asignar_trabajo"
    const val MIS_TRABAJOS = "mis_trabajos"
    const val GESTIONAR_TRABAJOS = "gestionar_trabajos"
    const val REGISTRAR_INFORME = "registrar_informe"
    const val REVISAR_INFORMES = "revisar_informes"
    const val CONSULTAR_CLIMA = "consultar_clima"
    const val REGISTRAR_USUARIO = "registrar_usuario"
    const val GESTIONAR_USUARIOS = "gestionar_usuarios"

}


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val loginViewModel: LoginViewModel = viewModel()


    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN

    ) {

        composable(Routes.LOGIN) {

            InicioSesion(

                loginViewModel = loginViewModel,

                onRegistrarUsuario = {

                    navController.navigate(Routes.REGISTRAR_USUARIO)

                },

                onLoginSuccess = { rol ->

                    if (rol == "USUARIO") {

                        navController.navigate(Routes.USUARIO) {

                            popUpTo(Routes.LOGIN) {
                                inclusive = true
                            }

                        }

                    } else if (rol == "ADMINISTRADOR") {

                        navController.navigate(Routes.ADMINISTRADOR) {

                            popUpTo(Routes.LOGIN) {
                                inclusive = true
                            }

                        }

                    }

                }

            )

        }


        composable(Routes.REGISTRAR_USUARIO) {

            RegistrarUsuario(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.GESTIONAR_USUARIOS) {

            val autorizacion = loginViewModel.autorizacion

            if (
                autorizacion != null &&
                loginViewModel.usuarioActual?.rol == "ADMINISTRADOR"
            ) {

                GestionarUsuarios(

                    autorizacion = autorizacion,

                    onVolver = {

                        navController.popBackStack()

                    }

                )

            } else {

                androidx.compose.runtime.LaunchedEffect(Unit) {

                    loginViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {

                        popUpTo(Routes.GESTIONAR_USUARIOS) {
                            inclusive = true
                        }

                        launchSingleTop = true

                    }

                }

            }

        }


        composable(Routes.ASISTENCIA) {

            RegistrarAsistencia(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.REVISAR_ASISTENCIAS) {

            RevisarAsistencias(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.USUARIO) {

            MenuUsuario(

                onCerrarSesion = {

                    loginViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {

                        popUpTo(Routes.USUARIO) {
                            inclusive = true
                        }

                        launchSingleTop = true

                    }

                },

                onRegistrarAsistencia = {

                    navController.navigate(Routes.ASISTENCIA)

                },

                onMisTrabajos = {

                    navController.navigate(Routes.MIS_TRABAJOS)

                },

                onRegistrarInforme = {

                    navController.navigate(Routes.REGISTRAR_INFORME)

                },

                onConsultarClima = {

                    navController.navigate(Routes.CONSULTAR_CLIMA)

                }

            )

        }


        composable(Routes.ADMINISTRADOR) {

            MenuAdministrador(

                onCerrarSesion = {

                    loginViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {

                        popUpTo(Routes.ADMINISTRADOR) {
                            inclusive = true
                        }

                        launchSingleTop = true

                    }

                },

                onRevisarAsistencias = {

                    navController.navigate(Routes.REVISAR_ASISTENCIAS)

                },

                onAsignarTrabajo = {

                    navController.navigate(Routes.ASIGNAR_TRABAJO)

                },

                onGestionarTrabajos = {

                    navController.navigate(Routes.GESTIONAR_TRABAJOS)

                },

                onRevisarInformes = {

                    navController.navigate(Routes.REVISAR_INFORMES)

                },

                onGestionarUsuarios = {

                    navController.navigate(Routes.GESTIONAR_USUARIOS)

                }

            )

        }


        composable(Routes.ASIGNAR_TRABAJO) {

            AsignarTrabajo(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.MIS_TRABAJOS) {

            MisTrabajos(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.GESTIONAR_TRABAJOS) {

            GestionarTrabajos(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.REGISTRAR_INFORME) {

            RegistrarInforme(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.REVISAR_INFORMES) {

            RevisarInformes(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }


        composable(Routes.CONSULTAR_CLIMA) {

            ConsultarClima(

                onVolver = {

                    navController.popBackStack()

                }

            )

        }

    }

}