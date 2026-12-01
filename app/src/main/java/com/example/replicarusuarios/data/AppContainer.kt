package com.example.replicarusuarios.data

import com.example.replicarusuarios.network.DummyJsonApiService
import com.example.replicarusuarios.network.MockApiService
import kotlinx.serialization.json.Json
import retrofit2.Retrofit

/**
 * Contenedor de dependencias de la aplicación.
 */
interface AppContainer {

    /** Repositorio de usuarios, que trabaja con DummyJSON y MockAPI. */
    val usersRepository: UsersRepository
}

/**
 * Implementación por defecto de [AppContainer].
 */
class DefaultAppContainer : AppContainer {

    /** URL base de DummyJSON. */
    private val baseUrlDummyJson = "https://dummyjson.com/"

    /**
     * URL base de tu proyecto de MockAPI. Cópiala de mockapi.io y termínala en "/".
     * No uses la de otra persona: la app borra todos los usuarios del recurso.
     */
    private val baseUrlMockApi = "https://TU_ID.mockapi.io/api/v1/"

    // TODO 4: sustituye cada TODO(...) por su implementación. Mantén by lazy.
    //  Imports que suelen faltar:
    //  import retrofit2.converter.kotlinx.serialization.asConverterFactory
    //  import okhttp3.MediaType.Companion.toMediaType

    // Configura Json para ignorar los campos que no usa la app.
    private val json: Json by lazy {
        TODO("Configurar Json")
    }

    // Retrofit con la URL de DummyJSON y el conversor JSON.
    private val retrofitDummyJson: Retrofit by lazy {
        TODO("Crear el Retrofit de DummyJSON")
    }

    // Servicio creado a partir de retrofitDummyJson.
    private val retrofitDummyJsonService: DummyJsonApiService by lazy {
        TODO("Crear el servicio de DummyJSON")
    }

    // Retrofit con la URL de MockAPI y el conversor JSON.
    private val retrofitMockApi: Retrofit by lazy {
        TODO("Crear el Retrofit de MockAPI")
    }

    // Servicio creado a partir de retrofitMockApi.
    private val retrofitMockApiService: MockApiService by lazy {
        TODO("Crear el servicio de MockAPI")
    }

    // Repositorio que recibe los dos servicios.
    override val usersRepository: UsersRepository by lazy {
        TODO("Crear el repositorio de usuarios")
    }
}
