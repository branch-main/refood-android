package com.refood.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val isLoading: Boolean = true,
    val restaurants: List<Restaurant> = emptyList(),
    val featuredRestaurants: List<Restaurant> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadRestaurants()
    }
    
    fun loadRestaurants() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            restaurantRepository.getRestaurants()
                .onSuccess { restaurants ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        restaurants = restaurants.filter { it.isOpen },
                        featuredRestaurants = restaurants.filter { it.bestDiscount > 0 }
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message ?: "Error loading restaurants"
                    )
                }
        }
    }
    
    fun retry() {
        loadRestaurants()
    }
}
