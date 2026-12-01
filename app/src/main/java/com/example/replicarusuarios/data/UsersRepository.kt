package com.example.replicarusuarios.data

import com.example.replicarusuarios.network.DummyJsonApiService
import com.example.replicarusuarios.network.MockApiService
import retrofit2.Response

/**
 * Operaciones sobre los usuarios de la aplicación.
 */
interface UsersRepository {

    /** Obtiene de DummyJSON los usuarios que se van a replicar. */
    suspend fun getSourceUsers(): Response<UserResponse>

    /** Obtiene los usuarios guardados en MockAPI. */
    suspend fun getReplicatedUsers(): Response<List<MockUser>>

    /** Crea un usuario en MockAPI. */
    suspend fun createUser(user: MockUser): Response<MockUser>

    /** Borra un usuario de MockAPI. */
    suspend fun deleteUser(id: String): Response<Unit>
}

/**
 * Implementación de [UsersRepository] con dos fuentes de datos remotas.
 *
 * @property dummyApi Servicio de DummyJSON.
 * @property mockApi Servicio de MockAPI.
 */
class NetworkUsersRepository(
    private val dummyApi: DummyJsonApiService,
    private val mockApi: MockApiService
) : UsersRepository {

    // TODO 3: sustituye cada TODO(...) por la llamada al servicio que corresponda.

    // Pide los 60 primeros usuarios (skip = 0) con estos campos:
    // id,firstName,lastName,age,email,image,username,password,gender,phone,height,weight,company
    override suspend fun getSourceUsers(): Response<UserResponse> =
        TODO("Pedir los usuarios a DummyJSON")

    // Pide a MockAPI los usuarios guardados.
    override suspend fun getReplicatedUsers(): Response<List<MockUser>> =
        TODO("Pedir los usuarios a MockAPI")

    // Crea el usuario en MockAPI.
    override suspend fun createUser(user: MockUser): Response<MockUser> =
        TODO("Crear el usuario en MockAPI")

    // Borra de MockAPI el usuario con ese id.
    override suspend fun deleteUser(id: String): Response<Unit> =
        TODO("Borrar el usuario de MockAPI")
}
