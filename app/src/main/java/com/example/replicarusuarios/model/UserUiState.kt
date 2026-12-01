package com.example.replicarusuarios.model

/**
 * Representa los diferentes estados posibles durante una consulta a la API.
 *
 * - [LOADING]: La operación está en progreso.
 * - [SUCCESS_GET]: La operación GET se completó exitosamente.
 * - [SUCCESS_POST]: La operación POST se completó exitosamente.
 * - [SUCCESS_FINISH]: No hay operaciones en curso y el estado es estable.
 * - [SUCCESS_DELETE]: La operación DELETE se completó exitosamente.
 * - [ERROR]: Ocurrió un error en alguna operación.
 */
enum class ApiQueryState {
    LOADING,
    SUCCESS_GET,
    SUCCESS_POST,
    SUCCESS_FINISH,
    SUCCESS_DELETE,
    ERROR
}

/**
 * Estado de la UI relacionado con las operaciones de la API.
 *
 * @property apiQueryState Estado actual de la consulta API.
 * @property message Mensaje informativo o de error asociado al estado.
 */
data class UserUiState(
    val apiQueryState: ApiQueryState = ApiQueryState.SUCCESS_FINISH,
    val message: String = ""
)
