package com.refood.app.presentation.restaurant

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RestaurantDetailUiState(
    val isLoading: Boolean = true,
    val restaurant: Restaurant? = null,
    val menuCategories: List<MenuCategory> = emptyList(),
    val menuItems: List<MenuItem> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class RestaurantDetailViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private var restaurantId: Int = savedStateHandle.get<Int>("restaurant_id") ?: 0
    
    private val _uiState = MutableStateFlow(RestaurantDetailUiState())
    val uiState: StateFlow<RestaurantDetailUiState> = _uiState.asStateFlow()
    
    fun loadRestaurant(id: Int) {
        restaurantId = id
        loadRestaurantDetails()
    }
    
    private fun loadRestaurantDetails() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            // Load restaurant
            restaurantRepository.getRestaurant(restaurantId)
                .onSuccess { restaurant ->
                    _uiState.value = _uiState.value.copy(restaurant = restaurant)
                    
                    // Load menu categories and items
                    loadMenu(restaurantId)
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message ?: "Error loading restaurant"
                    )
                }
        }
    }
    
    private suspend fun loadMenu(restaurantId: Int) {
        // Load categories
        restaurantRepository.getMenuCategories(restaurantId)
            .onSuccess { categories ->
                _uiState.value = _uiState.value.copy(menuCategories = categories)
            }
        
        // Load menu items
        restaurantRepository.getMenuItems(restaurantId)
            .onSuccess { items ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    menuItems = items
                )
            }
            .onFailure { error ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = error.message
                )
            }
    }
    
    fun retry() {
        loadRestaurantDetails()
    }
}
