package com.refood.app.domain.model

data class MenuItem(
    val id: Int,
    val restaurantId: Int,
    val categoryId: Int,
    val name: String,
    val description: String,
    val price: Double,
    val discountedPrice: Double?,
    val image: String?,
    val isAvailable: Boolean
)

data class MenuCategory(
    val id: Int,
    val restaurantId: Int,
    val name: String,
    val displayOrder: Int
)
