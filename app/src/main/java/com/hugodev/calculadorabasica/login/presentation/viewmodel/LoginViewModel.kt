import androidx.lifecycle.ViewModel
import com.hugodev.calculadorabasica.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel(useCase: LoginUseCase) : ViewModel() {

    private val _usuario = MutableStateFlow("")
    val usuario: StateFlow<String> = _usuario.asStateFlow()

    private val _contrasena = MutableStateFlow("")
    val contrasena: StateFlow<String> = _contrasena.asStateFlow()

    private val _resultadoLogin = MutableStateFlow<Boolean?>(null)
    val resultadoLogin: StateFlow<Boolean?> = _resultadoLogin.asStateFlow()

    fun alCambiarUsuario(nuevoValor: String) {
        _usuario.value = nuevoValor
    }

    fun alCambiarContrasena(nuevoValor: String) {
        _contrasena.value = nuevoValor
    }

    fun iniciarSesion() {
        if (_usuario.value == "admin" && _contrasena.value == "admin") {
            _resultadoLogin.value = true
        } else {
            _resultadoLogin.value = false
        }
    }
}