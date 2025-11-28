package com.refood.app.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.Cart
import com.refood.app.domain.model.CartItem
import com.refood.app.domain.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartUiState(
    val cart: Cart = Cart(),
    val deliveryCost: Double = 5.00,
    val isLoading: Boolean = false
) {
    val subtotal: Double get() = cart.subtotal
    val total: Double get() = subtotal + deliveryCost
    val itemCount: Int get() = cart.itemCount
    val isEmpty: Boolean get() = cart.isEmpty
}

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {
    
    val cartState: StateFlow<Cart> = cartRepository.cartFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = Cart()
        )
    
    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState
    
    init {
        viewModelScope.launch {
            cartRepository.cartFlow.collect { cart ->
                _uiState.value = _uiState.value.copy(cart = cart)
            }
        }
    }
    
    fun incrementQuantity(item: CartItem) {
        viewModelScope.launch {
            cartRepository.updateItemQuantity(item.id, item.quantity + 1)
        }
    }
    
    fun decrementQuantity(item: CartItem) {
        viewModelScope.launch {
            if (item.quantity > 1) {
                cartRepository.updateItemQuantity(item.id, item.quantity - 1)
            } else {
                cartRepository.removeItem(item.id)
            }
        }
    }
    
    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            cartRepository.removeItem(item.id)
        }
    }
    
    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}
