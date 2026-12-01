package com.dominguezdiaz.electrotrack.data.remote

import com.dominguezdiaz.electrotrack.network.TrabajoApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import okhttp3.OkHttpClient
import java.net.Proxy
import java.util.concurrent.TimeUnit


object RetrofitClient {

    private val clienteHttp = OkHttpClient.Builder()
        .proxy(Proxy.NO_PROXY)
        .connectTimeout(15, TimeUnit.SECONDS)
        .build()


    private const val BASE_URL_ASISTENCIAS =
        "http://127.0.0.1:8081/"

    private const val BASE_URL_TRABAJOS =
        "http://127.0.0.1:8082/"

    private const val BASE_URL_USUARIOS =
        "http://127.0.0.1:8083/"


    val asistenciaApi: AsistenciaApi by lazy {

        Retrofit.Builder()
            .client(clienteHttp)
            .baseUrl(BASE_URL_ASISTENCIAS)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AsistenciaApi::class.java)

    }


    val trabajoApi: TrabajoApi by lazy {

        Retrofit.Builder()
            .client(clienteHttp)
            .baseUrl(BASE_URL_TRABAJOS)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TrabajoApi::class.java)

    }


    val usuarioApi: UsuarioApi by lazy {

        Retrofit.Builder()
            .client(clienteHttp)
            .baseUrl(BASE_URL_USUARIOS)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UsuarioApi::class.java)

    }
}