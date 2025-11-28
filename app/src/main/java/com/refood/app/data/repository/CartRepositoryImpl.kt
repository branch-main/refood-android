package com.refood.app.data.repository

import com.refood.app.domain.model.Cart
import com.refood.app.domain.model.CartItem
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepositoryImpl @Inject constructor() : CartRepository {
    
    private val _cartState = MutableStateFlow(Cart())
    override val cartFlow: Flow<Cart> = _cartState.asStateFlow()
    
    override suspend fun addItem(
        menuItem: MenuItem,
        quantity: Int,
        selectedChoices: Map<Int, Set<Int>>,
        specialInstructions: String,
        restaurantId: Int,
        restaurantName: String
    ) {
        _cartState.update { cart ->
            // Check if same item with same options exists
            val existingItemIndex = cart.items.indexOfFirst { item ->
                item.menuItem.id == menuItem.id && 
                item.selectedChoices == selectedChoices &&
                item.specialInstructions == specialInstructions
            }
            
            if (existingItemIndex >= 0) {
                // Update quantity of existing item
                val updatedItems = cart.items.toMutableList()
                val existingItem = updatedItems[existingItemIndex]
                updatedItems[existingItemIndex] = existingItem.copy(
                    quantity = existingItem.quantity + quantity
                )
                Cart(items = updatedItems)
            } else {
                // Add new item
                val newItem = CartItem(
                    id = UUID.randomUUID().toString(),
                    menuItem = menuItem,
                    quantity = quantity,
                    selectedChoices = selectedChoices,
                    specialInstructions = specialInstructions,
                    restaurantId = restaurantId,
                    restaurantName = restaurantName
                )
                Cart(items = cart.items + newItem)
            }
        }
    }
    
    override suspend fun updateItemQuantity(itemId: String, quantity: Int) {
        _cartState.update { cart ->
            if (quantity <= 0) {
                Cart(items = cart.items.filter { it.id != itemId })
            } else {
                val updatedItems = cart.items.map { item ->
                    if (item.id == itemId) {
                        item.copy(quantity = quantity)
                    } else {
                        item
                    }
                }
                Cart(items = updatedItems)
            }
        }
    }
    
    override suspend fun removeItem(itemId: String) {
        _cartState.update { cart ->
            Cart(items = cart.items.filter { it.id != itemId })
        }
    }
    
    override suspend fun clearCart() {
        _cartState.value = Cart()
    }
    
    override suspend fun getCart(): Cart {
        return _cartState.value
    }
}
