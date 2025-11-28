package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuChoice
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.MenuOption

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
    val isAvailable: Boolean,
    val options: List<MenuOptionDto>? = null
)

data class MenuCategoryDto(
    val id: Int,
    @SerializedName("restaurant_id")
    val restaurantId: Int,
    val name: String,
    @SerializedName("display_order")
    val displayOrder: Int
)

data class MenuOptionDto(
    val id: Int,
    val name: String,
    @SerializedName("min_choices")
    val minChoices: Int,
    @SerializedName("max_choices")
    val maxChoices: Int,
    @SerializedName("is_required")
    val isRequired: Boolean,
    val choices: List<MenuChoiceDto>
)

data class MenuChoiceDto(
    val id: Int,
    val name: String,
    val price: Double,
    @SerializedName("is_available")
    val isAvailable: Boolean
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
        isAvailable = isAvailable,
        options = options?.map { it.toDomain() } ?: emptyList()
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

fun MenuOptionDto.toDomain(): MenuOption {
    return MenuOption(
        id = id,
        name = name,
        minChoices = minChoices,
        maxChoices = maxChoices,
        isRequired = isRequired,
        choices = choices.map { it.toDomain() }
    )
}

fun MenuChoiceDto.toDomain(): MenuChoice {
    return MenuChoice(
        id = id,
        name = name,
        price = price,
        isAvailable = isAvailable
    )
}
