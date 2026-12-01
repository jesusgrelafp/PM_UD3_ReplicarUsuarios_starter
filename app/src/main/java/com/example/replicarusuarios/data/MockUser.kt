package com.example.replicarusuarios.data

import kotlinx.serialization.Serializable

/**
 * Usuario tal y como se guarda en MockAPI.
 *
 * Se diferencia de [DummyUser] en que el [id] es un `String` y lo asigna MockAPI.
 * Todas las propiedades tienen valor por defecto: así se pueden leer usuarios
 * a los que les faltan campos (por ejemplo, los creados a mano con Postman).
 *
 * Con la configuración habitual de `Json` (sin `encodeDefaults`), las propiedades
 * que conservan su valor por defecto no se envían. Por eso, al crear un usuario,
 * el [id] vacío no viaja en la petición.
 */
@Serializable
data class MockUser(
    val id: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val age: Int = 0,
    val email: String = "",
    val image: String = "",
    val username: String = "",
    val password: String = "",
    val gender: String = "",
    val phone: String = "",
    val height: Double = 0.0,
    val weight: Double = 0.0,
    val company: Company? = null
)

/**
 * Convierte un usuario de DummyJSON en un usuario listo para crearlo en MockAPI.
 * No copia el id, porque MockAPI asigna el suyo.
 */
fun DummyUser.toMockUser(): MockUser = MockUser(
    firstName = firstName,
    lastName = lastName,
    age = age,
    email = email,
    image = image,
    username = username,
    password = password,
    gender = gender,
    phone = phone,
    height = height,
    weight = weight,
    company = company
)