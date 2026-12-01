package com.dominguezdiaz.electrotrack.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dominguezdiaz.electrotrack.data.remote.RetrofitClient
import com.dominguezdiaz.electrotrack.data.remote.UsuarioDto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch


@Composable
fun GestionarUsuarios(
    autorizacion: String,
    onVolver: () -> Unit

) {

    var usuarios by remember {
        mutableStateOf<List<UsuarioDto>>(emptyList())
    }

    var mensaje by remember { mutableStateOf("") }

    var cargando by remember { mutableStateOf(true) }

    val scope = rememberCoroutineScope()


    suspend fun cargarUsuarios() {

        cargando = true

        mensaje = ""


        try {

            val respuesta =
                RetrofitClient.usuarioApi.listarPendientes(
                    autorizacion
                )


            if (respuesta.isSuccessful) {

                usuarios = respuesta.body() ?: emptyList()

            } else {

                mensaje =
                    "No se pudieron cargar los usuarios. Código: ${respuesta.code()}"

            }

        } catch (e: CancellationException) {

            throw e

        } catch (e: Exception) {

            mensaje = "No se pudo conectar con el servidor."

        } finally {

            cargando = false

        }

    }


    fun gestionarUsuario(
        id: Long,
        aprobar: Boolean

    ) {

        cargando = true

        mensaje = ""


        scope.launch {

            try {

                val respuesta = if (aprobar) {

                    RetrofitClient.usuarioApi.aprobar(
                        autorizacion,
                        id
                    )

                } else {

                    RetrofitClient.usuarioApi.rechazar(
                        autorizacion,
                        id
                    )

                }


                if (respuesta.isSuccessful) {

                    usuarios = usuarios.filter {
                        it.id != id
                    }


                    mensaje = if (aprobar) {

                        "Usuario aprobado correctamente."

                    } else {

                        "Usuario rechazado correctamente."

                    }

                } else {

                    mensaje =
                        "No se pudo actualizar el usuario. Código: ${respuesta.code()}"

                }

            } catch (e: CancellationException) {

                throw e

            } catch (e: Exception) {

                mensaje = "No se pudo conectar con el servidor."

            } finally {

                cargando = false

            }

        }

    }


    LaunchedEffect(autorizacion) {

        cargarUsuarios()

    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            text = "Gestionar usuarios",
            style = MaterialTheme.typography.headlineLarge
        )


        Spacer(Modifier.height(8.dp))

        Text("Solicitudes de registro pendientes")

        Spacer(Modifier.height(24.dp))


        if (cargando) {

            CircularProgressIndicator()

            Spacer(Modifier.height(16.dp))

        }


        if (mensaje.isNotEmpty()) {

            Text(mensaje)

            Spacer(Modifier.height(16.dp))

        }


        if (usuarios.isEmpty() && !cargando && mensaje.isEmpty()) {

            Text("No hay usuarios pendientes.")

        }


        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            items(
                items = usuarios,
                key = { it.id }

            ) { usuario ->

                Card(
                    modifier = Modifier.fillMaxWidth()

                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)

                    ) {

                        Text(
                            text = usuario.nombre,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(Modifier.height(8.dp))

                        Text("RUT: ${usuario.rut}")

                        Text("Rol: ${usuario.rol}")

                        Text("Estado: ${usuario.estado}")

                        Spacer(Modifier.height(16.dp))


                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp)

                        ) {

                            Button(
                                onClick = {

                                    gestionarUsuario(
                                        usuario.id,
                                        true
                                    )

                                },
                                enabled = !cargando,
                                modifier = Modifier.weight(1f)

                            ) {

                                Text("Aprobar")

                            }


                            OutlinedButton(
                                onClick = {

                                    gestionarUsuario(
                                        usuario.id,
                                        false
                                    )

                                },
                                enabled = !cargando,
                                modifier = Modifier.weight(1f)

                            ) {

                                Text("Rechazar")

                            }

                        }

                    }

                }

            }

        }


        Spacer(Modifier.height(12.dp))


        OutlinedButton(
            onClick = {

                scope.launch {

                    cargarUsuarios()

                }

            },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Actualizar solicitudes")

        }


        Spacer(Modifier.height(12.dp))


        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Volver al menú")

        }

    }
}