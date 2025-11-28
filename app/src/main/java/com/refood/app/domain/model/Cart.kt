package com.refood.app.domain.model

data class CartItem(
    val id: String,
    val menuItem: MenuItem,
    val quantity: Int,
    val selectedChoices: Map<Int, Set<Int>>,
    val specialInstructions: String,
    val restaurantId: Int,
    val restaurantName: String
) {
    val unitPrice: Double
        get() {
            val basePrice = menuItem.discountedPrice ?: menuItem.price
            val optionsPrice = menuItem.options.sumOf { option ->
                val selectedIds = selectedChoices[option.id] ?: emptySet()
                option.choices.filter { it.id in selectedIds }.sumOf { it.price }
            }
            return basePrice + optionsPrice
        }
    
    val totalPrice: Double
        get() = unitPrice * quantity
    
    fun getSelectedChoicesDescription(): String {
        val descriptions = mutableListOf<String>()
        menuItem.options.forEach { option ->
            val selectedIds = selectedChoices[option.id] ?: emptySet()
            val selectedNames = option.choices
                .filter { it.id in selectedIds }
                .map { it.name }
            if (selectedNames.isNotEmpty()) {
                descriptions.addAll(selectedNames)
            }
        }
        return descriptions.joinToString(", ")
    }
}

data class Cart(
    val items: List<CartItem> = emptyList()
) {
    val itemCount: Int
        get() = items.sumOf { it.quantity }
    
    val subtotal: Double
        get() = items.sumOf { it.totalPrice }
    
    val restaurantId: Int?
        get() = items.firstOrNull()?.restaurantId
    
    val restaurantName: String?
        get() = items.firstOrNull()?.restaurantName
    
    val isEmpty: Boolean
        get() = items.isEmpty()
    
    fun canAddFromRestaurant(restaurantId: Int): Boolean {
        return items.isEmpty() || this.restaurantId == restaurantId
    }
}
