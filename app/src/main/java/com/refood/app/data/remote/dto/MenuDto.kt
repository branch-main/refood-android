package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem

data class MenuItemDto(
    val id: Int,
    @SerializedName("restaurant_id")
    val restaurantId: Int,
    @SerializedName("category_id")
    val categoryId: Int?,
    val name: String,
    val description: String,
    val price: Double,
    @SerializedName("discounted_price")
    val discountedPrice: Double?,
    val image: String?,
    @SerializedName("is_available")
    val isAvailable: Boolean
)

data class MenuCategoryDto(
    val id: Int,
    @SerializedName("restaurant_id")
    val restaurantId: Int,
    val name: String,
    @SerializedName("display_order")
    val displayOrder: Int
)

fun MenuItemDto.toDomain(): MenuItem {
    return MenuItem(
        id = id,
        restaurantId = restaurantId,
        categoryId = categoryId ?: 0,
        name = name,
        description = description,
        price = price,
        discountedPrice = discountedPrice,
        image = image,
        isAvailable = isAvailable
    )
}

fun MenuCategoryDto.toDomain(): MenuCategory {
    return MenuCategory(
        id = id,
        restaurantId = restaurantId,
        name = name,
        displayOrder = displayOrder
    )
}
