package com.dominguezdiaz.electrotrack.data.remote

import retrofit2.Response
import retrofit2.http.*


data class LoginRequest(
    val rut: String,
    val password: String

)


data class RegistroRequest(
    val rut: String,
    val nombre: String,
    val password: String

)


data class UsuarioDto(
    val id: Long,
    val rut: String,
    val nombre: String,
    val rol: String,
    val estado: String

)


interface UsuarioApi {

    @POST("api/usuarios/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<UsuarioDto>


    @POST("api/usuarios/registro")
    suspend fun registrar(
        @Body request: RegistroRequest
    ): Response<UsuarioDto>


    @GET("api/usuarios/pendientes")
    suspend fun listarPendientes(
        @Header("Authorization") autorizacion: String
    ): Response<List<UsuarioDto>>


    @PUT("api/usuarios/{id}/aprobar")
    suspend fun aprobar(
        @Header("Authorization") autorizacion: String,
        @Path("id") id: Long
    ): Response<UsuarioDto>


    @PUT("api/usuarios/{id}/rechazar")
    suspend fun rechazar(
        @Header("Authorization") autorizacion: String,
        @Path("id") id: Long
    ): Response<UsuarioDto>
}
