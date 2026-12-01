# Replicar Usuarios (rama `starter`)

Práctica 6 de la UD3. La app lee usuarios de **DummyJSON** y los replica en **MockAPI**.
También permite borrar los usuarios guardados en MockAPI.

El proyecto arranca tal cual. Hasta que completes los TODO, los botones solo muestran un mensaje de tarea pendiente.

## Antes de programar

1. Regístrate en https://mockapi.io y crea tu proyecto y el recurso `users`.
2. Define los campos del recurso: `firstName`, `lastName`, `age`, `email`, `image`, `username`,
   `password`, `gender`, `phone`, `height`, `weight` y `company` (objeto). El `id` lo gestiona MockAPI.
3. Prueba con Postman a listar, crear y borrar usuarios.
4. Escribe la URL base de tu proyecto en `baseUrlMockApi` (`data/AppContainer.kt`). Debe acabar en `/`.

## Ya está hecho

- Estructura de carpetas, dependencias de Gradle y permiso de Internet.
- Modelos: `DummyUser`, `MockUser` (con `toMockUser()`), `UserResponse` y `Company`.
- `UserUiState` y `ApiQueryState`.
- `MainActivity`, `ReplicarUsuariosApplication` y el tema.

## Qué tienes que hacer

Los comentarios indican qué debe hacer cada parte. En los servicios Retrofit tienes que declarar
tú los métodos; en el repositorio y el `ViewModel` ya tienes las firmas de las funciones.
Sigue los TODO por número (en Android Studio: **View > Tool Windows > TODO**).

| TODO | Fichero | Tarea |
|---|---|---|
| 1 | `network/DummyJsonApiService.kt` | Declarar el método con sus anotaciones |
| 2 | `network/MockApiService.kt` | Declarar los métodos con sus anotaciones |
| 3 | `data/UsersRepository.kt` | Implementar `NetworkUsersRepository` |
| 4 | `data/AppContainer.kt` | `Json`, Retrofit, servicios y repositorio |
| 5 a 9 | `viewmodel/UserViewModel.kt` | Constructor, estado, corrutinas y `Factory` |

Las llamadas `TODO("...")` compilan, pero detienen la app si se ejecutan: sustitúyelas
todas antes de conectar el `ViewModel` con el repositorio.

Documenta con KDoc lo que añadas y, al terminar, actualiza este README.

## Respuestas con `Response<T>`

Los servicios y el repositorio devuelven `Response<T>`:

- `isSuccessful`: indica si el código es 2xx.
- `code()`: código de estado HTTP.
- `body()`: datos recibidos; puede ser `null`.

Un error HTTP no lanza una excepción. Un fallo de conexión sigue lanzando `IOException`.

## APIs

- **DummyJSON:** `https://dummyjson.com/users`
- **MockAPI:** tu propio proyecto. Devuelve listas directamente y sus `id` son `String`.
