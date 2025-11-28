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
    val isAvailable: Boolean,
    val options: List<MenuOption> = emptyList()
)

data class MenuCategory(
    val id: Int,
    val restaurantId: Int,
    val name: String,
    val displayOrder: Int
)

data class MenuOption(
    val id: Int,
    val name: String,
    val minChoices: Int,
    val maxChoices: Int,
    val isRequired: Boolean,
    val choices: List<MenuChoice>
)

data class MenuChoice(
    val id: Int,
    val name: String,
    val price: Double,
    val isAvailable: Boolean
)
