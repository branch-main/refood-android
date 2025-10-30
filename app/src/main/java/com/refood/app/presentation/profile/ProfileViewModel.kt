package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow<ProfileState>(ProfileState.Loading)
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        _state.value = ProfileState.Success(
            ProfileData(
                name = "Usuario 1",
                email = "usuario@mail.com",
                phone = "+51 900 123 456",
                foodSavedKg = 25,
                profileImageUrl = null
            )
        )
    }

    fun logout() {
        _state.value = ProfileState.Initial
    }
}

sealed class ProfileState {
    object Initial : ProfileState()
    object Loading : ProfileState()
    data class Success(val profile: ProfileData) : ProfileState()
    data class Error(val message: String) : ProfileState()
}

data class ProfileData(
    val name: String,
    val email: String,
    val phone: String,
    val foodSavedKg: Int,
    val profileImageUrl: String?
)