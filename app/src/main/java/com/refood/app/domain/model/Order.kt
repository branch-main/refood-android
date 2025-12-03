package com.refood.app.domain.model

import java.time.LocalDateTime

data class Order(
    val id: String,
    val customerId: Int,
    val customerFirstName: String,
    val customerLastName: String,
    val restaurantId: Int,
    val status: OrderStatus,
    val items: List<OrderItem>,
    val deliveryAddress: String,
    val deliveryFee: Double,
    val totalPrice: Double,
    val createdAt: LocalDateTime,
    val deliveredAt: LocalDateTime?
)

data class OrderItem(
    val menuItemId: Int,
    val name: String,
    val quantity: Int,
    val price: Double,
    val options: List<OrderItemOption>,
    val image: String? = null
)

data class OrderItemOption(
    val name: String,
    val value: String,
    val price: Double
)

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    PREPARING,
    READY,
    DELIVERING,
    COMPLETED,
    CANCELLED;
    
    fun displayName(): String = when (this) {
        PENDING -> "Pendiente"
        CONFIRMED -> "Confirmado"
        PREPARING -> "En preparación"
        READY -> "Listo"
        DELIVERING -> "En camino"
        COMPLETED -> "Completado"
        CANCELLED -> "Cancelado"
    }
}
