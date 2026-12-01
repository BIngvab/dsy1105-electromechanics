package com.dominguezdiaz.electrotrack.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.dominguezdiaz.electrotrack.data.remote.LoginRequest
import com.dominguezdiaz.electrotrack.data.remote.RetrofitClient
import com.dominguezdiaz.electrotrack.data.remote.UsuarioDto
import kotlinx.coroutines.CancellationException
import okhttp3.Credentials


class LoginViewModel : ViewModel() {

    var usuarioActual: UsuarioDto? = null
        private set

    var autorizacion: String? = null
        private set


    suspend fun validarLogin(
        rut: String,
        contrasena: String

    ): String {

        cerrarSesion()

        val rutNormalizado = rut.replace(".", "").trim()


        return try {

            val respuesta = RetrofitClient.usuarioApi.login(
                LoginRequest(
                    rut = rutNormalizado,
                    password = contrasena

                )

            )


            if (respuesta.isSuccessful) {

                val usuario = respuesta.body()

                usuarioActual = usuario


                when (usuario?.rol) {

                    "ADMINISTRADOR" -> {

                        autorizacion = Credentials.basic(
                            rutNormalizado,
                            contrasena
                        )

                        "ADMINISTRADOR"

                    }

                    "TRABAJADOR" -> "USUARIO"

                    else -> "ERROR"

                }

            } else {

                when (respuesta.code()) {

                    401 -> "ERROR"

                    403 -> "NO_ACTIVO"

                    else -> "ERROR"

                }
            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            "ERROR_CONEXION"

        }
    }


    fun cerrarSesion() {

        usuarioActual = null

        autorizacion = null

    }
}