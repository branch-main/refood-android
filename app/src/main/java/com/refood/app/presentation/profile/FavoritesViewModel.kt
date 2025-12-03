package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.FavoriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val favoriteRepository: FavoriteRepository,
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow<FavoritesState>(FavoritesState.Loading)
    val state: StateFlow<FavoritesState> = _state.asStateFlow()
    
    private var userId: Int? = null
    
    init {
        loadFavorites()
    }
    
    fun loadFavorites() {
        viewModelScope.launch {
            _state.value = FavoritesState.Loading
            
            val user = authRepository.currentUser.first()
            if (user == null) {
                _state.value = FavoritesState.Error("Usuario no autenticado")
                return@launch
            }
            
            userId = user.id
            
            favoriteRepository.getFavorites(user.id)
                .onSuccess { favorites ->
                    _state.value = FavoritesState.Success(favorites)
                }
                .onFailure { error ->
                    _state.value = FavoritesState.Error(error.message ?: "Error al cargar favoritos")
                }
        }
    }
    
    fun removeFavorite(restaurantId: Int) {
        val currentUserId = userId ?: return
        
        viewModelScope.launch {
            favoriteRepository.removeFavorite(currentUserId, restaurantId)
                .onSuccess {
                    val currentState = _state.value
                    if (currentState is FavoritesState.Success) {
                        val updatedFavorites = currentState.favorites.filter { it.id != restaurantId }
                        _state.value = FavoritesState.Success(updatedFavorites)
                    }
                }
                .onFailure {
                    // Silently fail or show toast
                }
        }
    }
}

sealed class FavoritesState {
    object Loading : FavoritesState()
    data class Success(val favorites: List<Restaurant>) : FavoritesState()
    data class Error(val message: String) : FavoritesState()
}
