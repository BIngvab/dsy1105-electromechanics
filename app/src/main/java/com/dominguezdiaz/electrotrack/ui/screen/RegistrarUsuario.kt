package com.dominguezdiaz.electrotrack.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.dominguezdiaz.electrotrack.data.remote.RegistroRequest
import com.dominguezdiaz.electrotrack.data.remote.RetrofitClient
import com.dominguezdiaz.electrotrack.ui.validation.CampoValidado
import com.dominguezdiaz.electrotrack.ui.validation.Validaciones
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch


@Composable
fun RegistrarUsuario(
    onVolver: () -> Unit

) {

    var rut by remember { mutableStateOf("") }

    var nombre by remember { mutableStateOf("") }

    var contrasena by remember { mutableStateOf("") }

    var mensaje by remember { mutableStateOf("") }

    var errorRut by remember { mutableStateOf<String?>(null) }

    var errorContrasena by remember { mutableStateOf<String?>(null) }

    var cargando by remember { mutableStateOf(false) }

    var registrado by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            text = "ElectroTrack",
            style = MaterialTheme.typography.headlineLarge

        )


        Spacer(Modifier.height(8.dp))

        Text("Registro de trabajador")

        Spacer(Modifier.height(24.dp))


        CampoValidado(
            valor = rut,
            alCambiar = {

                rut = it

                errorRut = null

                mensaje = ""

            },
            etiqueta = "RUT",
            error = errorRut,
            singleLine = true

        )


        Spacer(Modifier.height(12.dp))


        OutlinedTextField(
            value = nombre,
            onValueChange = {

                nombre = it

                mensaje = ""

            },
            label = { Text("Nombre completo") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true

        )


        Spacer(Modifier.height(12.dp))


        CampoValidado(
            valor = contrasena,
            alCambiar = {

                contrasena = it

                errorContrasena = null

                mensaje = ""

            },
            etiqueta = "Contraseña",
            error = errorContrasena,
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()

        )


        Spacer(Modifier.height(24.dp))


        Button(
            onClick = {

                errorRut = Validaciones.validarRut(rut)

                errorContrasena =
                    Validaciones.validarContrasena(contrasena)


                if (
                    errorRut == null &&
                    errorContrasena == null &&
                    nombre.isNotBlank()

                ) {

                    cargando = true


                    scope.launch {

                        try {

                            val respuesta =
                                RetrofitClient.usuarioApi.registrar(
                                    RegistroRequest(
                                        rut = rut.replace(".", "").trim(),
                                        nombre = nombre.trim(),
                                        password = contrasena

                                    )

                                )


                            if (respuesta.isSuccessful) {

                                registrado = true

                                mensaje =
                                    "Registro exitoso. Espera la aprobación del administrador."

                            } else {

                                mensaje = when (respuesta.code()) {

                                    409 -> "El RUT ya está registrado."

                                    400 -> "Revisa los datos ingresados."

                                    else -> "No se pudo completar el registro. Código: ${respuesta.code()}"

                                }

                            }

                        } catch (e: CancellationException) {

                            throw e

                        } catch (e: Exception) {

                            mensaje =
                                "No se pudo conectar con el servidor."

                        } finally {

                            cargando = false

                        }

                    }

                } else {

                    mensaje = "Completa correctamente los campos."

                }

            },
            enabled = !cargando && !registrado,
            modifier = Modifier.fillMaxWidth()

        ) {

            Text(
                if (cargando) "Registrando..."
                else "Registrarse"

            )

        }


        if (mensaje.isNotEmpty()) {

            Spacer(Modifier.height(16.dp))


            Text(
                text = mensaje,
                color = if (registrado)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.error

            )

        }


        Spacer(Modifier.height(12.dp))


        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Volver al inicio de sesión")

        }

    }
}