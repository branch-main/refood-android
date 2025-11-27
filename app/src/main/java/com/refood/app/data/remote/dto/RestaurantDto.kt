package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.refood.app.domain.model.Restaurant

data class RestaurantDto(
    val id: Int,
    val name: String,
    val description: String,
    val email: String?,
    val phone: String?,
    @SerializedName("min_preparation_time")
    val minPreparationTime: Int,
    @SerializedName("max_preparation_time")
    val maxPreparationTime: Int,
    val address: String?,
    val latitude: Double?,
    val longitude: Double?,
    val logo: String?,
    val banner: String?,
    @SerializedName("is_active")
    val isActive: Boolean,
    val stats: RestaurantStatsDto?,
    @SerializedName("is_open")
    val isOpen: Boolean,
    @SerializedName("best_discount")
    val bestDiscount: Double?
)

data class RestaurantStatsDto(
    @SerializedName("total_sales")
    val totalSales: Double?,
    @SerializedName("total_orders")
    val totalOrders: Int?,
    @SerializedName("total_items_sold")
    val totalItemsSold: Int?,
    val rating: Double?,
    @SerializedName("total_reviews")
    val totalReviews: Int?
)

fun RestaurantDto.toDomain(): Restaurant {
    return Restaurant(
        id = id,
        name = name,
        description = description,
        address = address ?: "",
        logo = logo,
        banner = banner,
        rating = stats?.rating ?: 0.0,
        totalReviews = stats?.totalReviews ?: 0,
        minPreparationTime = minPreparationTime,
        maxPreparationTime = maxPreparationTime,
        deliveryCost = 0.0, // Not in API, default to 0
        isOpen = isOpen,
        bestDiscount = bestDiscount ?: 0.0
    )
}
