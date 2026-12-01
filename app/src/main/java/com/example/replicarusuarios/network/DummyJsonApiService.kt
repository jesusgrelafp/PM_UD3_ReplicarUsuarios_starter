package com.example.replicarusuarios.network

/**
 * Servicio Retrofit para obtener usuarios de DummyJSON.
 */
interface DummyJsonApiService {

    // TODO 1: declara el método para obtener usuarios, con sus anotaciones de Retrofit.
    //  - Petición GET al recurso "users".
    //  - Recibe el número máximo de usuarios (limit), cuántos se saltan (skip)
    //    y los campos que se piden (select). Los tres van como parámetros de la URL.
    //  - La respuesta es un Response con un UserResponse en el cuerpo.
}
