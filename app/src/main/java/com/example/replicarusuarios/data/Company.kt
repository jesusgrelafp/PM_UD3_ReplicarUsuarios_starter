package com.example.replicarusuarios.data

import kotlinx.serialization.Serializable

/**
 * Representa la información de una empresa asociada a un usuario.
 *
 * @property department Departamento en el que trabaja el usuario.
 * @property name Nombre de la empresa.
 * @property title Puesto o cargo del usuario dentro de la empresa.
 */
@Serializable
data class Company(
    val department: String = "",
    val name: String = "",
    val title: String = ""
)
