package com.refood.app.domain.repository

import com.refood.app.domain.model.Cart
import com.refood.app.domain.model.CartItem
import com.refood.app.domain.model.MenuItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    val cartFlow: Flow<Cart>
    
    suspend fun addItem(
        menuItem: MenuItem,
        quantity: Int,
        selectedChoices: Map<Int, Set<Int>>,
        specialInstructions: String,
        restaurantId: Int,
        restaurantName: String
    )
    
    suspend fun updateItemQuantity(itemId: String, quantity: Int)
    
    suspend fun removeItem(itemId: String)
    
    suspend fun clearCart()
    
    suspend fun getCart(): Cart
}
