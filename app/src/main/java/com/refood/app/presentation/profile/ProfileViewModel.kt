package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.User
import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.usecase.auth.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<ProfileState>(ProfileState.Loading)
    val state: StateFlow<ProfileState> = _state.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            authRepository.currentUser.collect { user ->
                if (user != null) {
                    _state.value = ProfileState.Success(
                        ProfileData(
                            name = "${user.firstName} ${user.lastName}",
                            email = user.email,
                            phone = user.phone,
                            foodSavedKg = 25, // TODO: Get from API
                            profileImageUrl = user.image
                        )
                    )
                } else {
                    _state.value = ProfileState.LoggedOut
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _state.value = ProfileState.LoggedOut
        }
    }
}

sealed class ProfileState {
    object Loading : ProfileState()
    object LoggedOut : ProfileState()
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