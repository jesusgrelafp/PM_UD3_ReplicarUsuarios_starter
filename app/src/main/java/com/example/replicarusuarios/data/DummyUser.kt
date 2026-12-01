package com.example.replicarusuarios.data

import kotlinx.serialization.Serializable

/**
 * Representa un usuario con información personal, de contacto y datos físicos,
 * además de la empresa a la que pertenece.
 *
 * @property id Identificador único del usuario.
 * @property firstName Nombre del usuario.
 * @property lastName Apellido del usuario.
 * @property age Edad del usuario.
 * @property email Correo electrónico del usuario.
 * @property image URL de la imagen de perfil del usuario.
 * @property username Nombre de usuario utilizado para iniciar sesión.
 * @property password Contraseña asociada al usuario.
 * @property gender Género del usuario.
 * @property phone Número de teléfono del usuario.
 * @property height Altura del usuario en centímetros.
 * @property weight Peso del usuario en kilogramos.
 * @property company Información de la empresa a la que pertenece el usuario.
 */
@Serializable
data class DummyUser(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val age: Int,
    val email: String,
    val image: String,
    val username: String,
    val password: String,
    val gender: String,
    val phone: String,
    val height: Double,
    val weight: Double,
    val company: Company
)
