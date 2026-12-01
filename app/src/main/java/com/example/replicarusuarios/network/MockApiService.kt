package com.example.replicarusuarios.network

/**
 * Servicio Retrofit para leer, crear y borrar usuarios en MockAPI.
 */
interface MockApiService {

    // TODO 2: declara los tres métodos, con sus anotaciones de Retrofit.
    //  Todos trabajan sobre el recurso "users" y devuelven un Response.
    //  -----------------------------------------------------------
    //  Leer: obtiene todos los usuarios guardados. El cuerpo es una lista de MockUser.
    //  -----------------------------------------------------------
    //  Crear: envía un MockUser en el cuerpo de la petición.
    //  La respuesta contiene el usuario creado, con su id.
    //  -----------------------------------------------------------
    //  Borrar: elimina un usuario. Su id (String) forma parte de la ruta.
    //  No necesitamos ningún dato en el cuerpo de la respuesta.
}
