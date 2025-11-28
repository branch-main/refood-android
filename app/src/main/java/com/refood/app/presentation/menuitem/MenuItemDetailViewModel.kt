package com.refood.app.presentation.menuitem

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.MenuChoice
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.MenuOption
import com.refood.app.domain.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MenuItemDetailUiState(
    val isLoading: Boolean = true,
    val menuItem: MenuItem? = null,
    val quantity: Int = 1,
    val selectedChoices: Map<Int, Set<Int>> = emptyMap(), // optionId -> set of choiceIds
    val specialInstructions: String = "",
    val error: String? = null
) {
    val basePrice: Double
        get() = menuItem?.discountedPrice ?: menuItem?.price ?: 0.0
    
    val optionsPrice: Double
        get() {
            var total = 0.0
            menuItem?.options?.forEach { option ->
                val selectedIds = selectedChoices[option.id] ?: emptySet()
                option.choices.filter { it.id in selectedIds }.forEach { choice ->
                    total += choice.price
                }
            }
            return total
        }
    
    val unitPrice: Double
        get() = basePrice + optionsPrice
    
    val totalPrice: Double
        get() = unitPrice * quantity
    
    val canAddToCart: Boolean
        get() {
            if (menuItem == null) return false
            return menuItem.options.all { option ->
                val selectedCount = selectedChoices[option.id]?.size ?: 0
                if (option.isRequired) {
                    selectedCount >= option.minChoices
                } else {
                    true
                }
            }
        }
    
    fun getValidationError(option: MenuOption): String? {
        val selectedCount = selectedChoices[option.id]?.size ?: 0
        return when {
            option.isRequired && selectedCount < option.minChoices -> 
                "Selecciona al menos ${option.minChoices}"
            selectedCount > option.maxChoices -> 
                "Máximo ${option.maxChoices} opciones"
            else -> null
        }
    }
}

@HiltViewModel
class MenuItemDetailViewModel @Inject constructor(
    private val restaurantRepository: RestaurantRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    
    private var menuItemId: Int = savedStateHandle.get<Int>("menu_item_id") ?: 0
    
    private val _uiState = MutableStateFlow(MenuItemDetailUiState())
    val uiState: StateFlow<MenuItemDetailUiState> = _uiState.asStateFlow()
    
    fun loadMenuItem(id: Int) {
        menuItemId = id
        loadMenuItemDetails()
    }
    
    private fun loadMenuItemDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            restaurantRepository.getMenuItem(menuItemId)
                .onSuccess { menuItem ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            menuItem = menuItem,
                            selectedChoices = emptyMap()
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            error = error.message ?: "Error loading menu item"
                        )
                    }
                }
        }
    }
    
    fun toggleChoice(option: MenuOption, choice: MenuChoice) {
        _uiState.update { state ->
            val currentSelections = state.selectedChoices[option.id]?.toMutableSet() ?: mutableSetOf()
            
            if (choice.id in currentSelections) {
                currentSelections.remove(choice.id)
            } else {
                if (option.maxChoices == 1) {
                    // Single selection - replace
                    currentSelections.clear()
                    currentSelections.add(choice.id)
                } else if (currentSelections.size < option.maxChoices) {
                    // Multi selection - add if under limit
                    currentSelections.add(choice.id)
                }
            }
            
            state.copy(
                selectedChoices = state.selectedChoices + (option.id to currentSelections)
            )
        }
    }
    
    fun isChoiceSelected(optionId: Int, choiceId: Int): Boolean {
        return _uiState.value.selectedChoices[optionId]?.contains(choiceId) == true
    }
    
    fun incrementQuantity() {
        _uiState.update { state ->
            if (state.quantity < 99) {
                state.copy(quantity = state.quantity + 1)
            } else state
        }
    }
    
    fun decrementQuantity() {
        _uiState.update { state ->
            if (state.quantity > 1) {
                state.copy(quantity = state.quantity - 1)
            } else state
        }
    }
    
    fun updateSpecialInstructions(text: String) {
        _uiState.update { it.copy(specialInstructions = text) }
    }
    
    fun retry() {
        loadMenuItemDetails()
    }
}
