package com.refood.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.User
import com.refood.app.domain.usecase.auth.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<RegisterState>(RegisterState.Initial)
    val state: StateFlow<RegisterState> = _state

    fun register(
        firstName: String,
        lastName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) {
        if (firstName.isBlank() || lastName.isBlank() || email.isBlank() || 
            phone.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _state.value = RegisterState.Error("Por favor completa todos los campos")
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _state.value = RegisterState.Error("Correo electrónico inválido")
            return
        }

        if (phone.length != 9) {
            _state.value = RegisterState.Error("El teléfono debe tener 9 dígitos")
            return
        }

        if (password.length < 6) {
            _state.value = RegisterState.Error("La contraseña debe tener al menos 6 caracteres")
            return
        }

        if (password != confirmPassword) {
            _state.value = RegisterState.Error("Las contraseñas no coinciden")
            return
        }

        viewModelScope.launch {
            _state.value = RegisterState.Loading

            registerUseCase(firstName, lastName, email, phone, password)
                .onSuccess { result ->
                    _state.value = RegisterState.Success(result.user)
                }
                .onFailure { error ->
                    _state.value = RegisterState.Error(
                        error.message ?: "Error al registrar usuario"
                    )
                }
        }
    }
    
    fun resetState() {
        _state.value = RegisterState.Initial
    }
}

sealed class RegisterState {
    object Initial : RegisterState()
    object Loading : RegisterState()
    data class Success(val user: User) : RegisterState()
    data class Error(val message: String) : RegisterState()
}