package com.refood.app.domain.model

data class Restaurant(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val logo: String?,
    val banner: String?,
    val rating: Double,
    val totalReviews: Int,
    val minPreparationTime: Int,
    val maxPreparationTime: Int,
    val deliveryCost: Double,
    val isOpen: Boolean,
    val bestDiscount: Double
)

data class Category(
    val id: Int,
    val name: String,
    val icon: String
)
