package com.example.replicarusuarios.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.replicarusuarios.model.ApiQueryState
import com.example.replicarusuarios.model.UserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel que gestiona el borrado y la replicación de usuarios.
 */
// TODO 5: añade el constructor: (private val usersRepository: UsersRepository)
class UserViewModel : ViewModel() {

    /** Estado interno mutable. */
    private val _uiState = MutableStateFlow(UserUiState())

    /** Estado de solo lectura que observa la pantalla. */
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    /** Borra, uno a uno, los usuarios de MockAPI. Se detiene en el primer error. */
    fun inicializarUsuarios() {
        // TODO 7: borra esta línea e implementa la función dentro de viewModelScope.launch.
        //  - Indica LOADING y lee los usuarios de MockAPI.
        //  - Comprueba isSuccessful y body(). Si va bien, indica SUCCESS_GET.
        //  - Recorre la lista: espera con delay(200) y borra cada usuario.
        //  - Informa de cada borrado (SUCCESS_DELETE). Si falla, ERROR con code() y break.
        //  - Si se han borrado todos, SUCCESS_FINISH.
        //  - Captura IOException y SerializationException (ERROR).
        _uiState.update { it.copy(message = "Pendiente: inicializar usuarios") }
    }

    /** Copia en MockAPI los usuarios de DummyJSON. Se detiene en el primer error. */
    fun replicarUsuarios() {
        // TODO 8: borra esta línea e implementa la función dentro de viewModelScope.launch.
        //  - Indica LOADING y lee los usuarios de DummyJSON.
        //  - Comprueba isSuccessful y body(). Si va bien, indica SUCCESS_GET.
        //  - Recorre body.users y pon a cada usuario una imagen según su gender:
        //    https://randomuser.me/api/portraits/women/{id}.jpg ("female")
        //    o la misma ruta con "men" en el resto de casos.
        //  - Conviértelo con toMockUser(), espera con delay(200) y créalo en MockAPI.
        //  - Comprueba isSuccessful y body() (SUCCESS_POST). Si falla, ERROR con code() y break.
        //  - Si se han creado todos, SUCCESS_FINISH.
        //  - Captura IOException y SerializationException (ERROR).
        _uiState.update { it.copy(message = "Pendiente: replicar usuarios") }
    }

    /** Actualiza el estado de la consulta y su mensaje. */
    private fun actualizarEstado(apiQueryState: ApiQueryState, message: String) {
        // TODO 6: actualiza _uiState con update y copy.
    }

    companion object {
        /** Crea el [UserViewModel] con sus dependencias. */
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                // TODO 9: obtén ReplicarUsuariosApplication con this[APPLICATION_KEY]
                //  y pasa al ViewModel el usersRepository de su container.
                UserViewModel()
            }
        }
    }
}
