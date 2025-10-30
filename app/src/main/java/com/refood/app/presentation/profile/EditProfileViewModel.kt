package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditProfileViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow<EditProfileState>(EditProfileState.Initial)
    val state: StateFlow<EditProfileState> = _state.asStateFlow()

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    fun loadProfile(profile: ProfileData) {
        _name.value = profile.name
        _email.value = profile.email
        _phone.value = profile.phone
    }

    fun updateName(newName: String) {
        _name.value = newName
    }

    fun updateEmail(newEmail: String) {
        _email.value = newEmail
    }

    fun updatePhone(newPhone: String) {
        _phone.value = newPhone
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword
    }

    fun saveProfile() {
        viewModelScope.launch {
            _state.value = EditProfileState.Loading
            
            try {
                kotlinx.coroutines.delay(1000)
                _state.value = EditProfileState.Success
            } catch (e: Exception) {
                _state.value = EditProfileState.Error(e.message ?: "Error al guardar")
            }
        }
    }
}

sealed class EditProfileState {
    object Initial : EditProfileState()
    object Loading : EditProfileState()
    object Success : EditProfileState()
    data class Error(val message: String) : EditProfileState()
}