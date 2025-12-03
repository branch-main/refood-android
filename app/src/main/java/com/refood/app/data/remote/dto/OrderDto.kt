package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.refood.app.domain.model.Order
import com.refood.app.domain.model.OrderItem
import com.refood.app.domain.model.OrderItemOption
import com.refood.app.domain.model.OrderStatus
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class OrderDto(
    val id: String,
    @SerializedName("customer_id")
    val customerId: Int,
    @SerializedName("customer_first_name")
    val customerFirstName: String?,
    @SerializedName("customer_last_name")
    val customerLastName: String?,
    @SerializedName("restaurant_id")
    val restaurantId: Int,
    val status: String,
    val items: List<OrderItemDto>,
    @SerializedName("delivery_address")
    val deliveryAddress: String,
    @SerializedName("delivery_fee")
    val deliveryFee: Double,
    @SerializedName("total_price")
    val totalPrice: Double,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("delivered_at")
    val deliveredAt: String?
)

data class OrderItemDto(
    @SerializedName("menu_item_id")
    val menuItemId: Int,
    val name: String?,
    val quantity: Int,
    val price: Double,
    val options: List<OrderItemOptionDto>?
)

data class OrderItemOptionDto(
    val name: String,
    val value: String,
    val price: Double
)

data class CreateOrderRequest(
    @SerializedName("customer_id")
    val customerId: Int,
    @SerializedName("restaurant_id")
    val restaurantId: Int,
    @SerializedName("delivery_address")
    val deliveryAddress: String,
    val items: List<CreateOrderItemRequest>
)

data class CreateOrderItemRequest(
    @SerializedName("menu_item_id")
    val menuItemId: Int,
    val quantity: Int,
    val options: List<CreateOrderItemOptionRequest>?
)

data class CreateOrderItemOptionRequest(
    val name: String,
    val value: String
)

fun OrderDto.toDomain(): Order {
    val formatter = DateTimeFormatter.ISO_DATE_TIME
    return Order(
        id = id,
        customerId = customerId,
        customerFirstName = customerFirstName ?: "",
        customerLastName = customerLastName ?: "",
        restaurantId = restaurantId,
        status = try { OrderStatus.valueOf(status) } catch (e: Exception) { OrderStatus.PENDING },
        items = items.map { it.toDomain() },
        deliveryAddress = deliveryAddress,
        deliveryFee = deliveryFee,
        totalPrice = totalPrice,
        createdAt = try { LocalDateTime.parse(createdAt, formatter) } catch (e: Exception) { LocalDateTime.now() },
        deliveredAt = deliveredAt?.let { 
            try { LocalDateTime.parse(it, formatter) } catch (e: Exception) { null }
        }
    )
}

fun OrderItemDto.toDomain(): OrderItem {
    return OrderItem(
        menuItemId = menuItemId,
        name = name ?: "Item",
        quantity = quantity,
        price = price,
        options = options?.map { it.toDomain() } ?: emptyList()
    )
}

fun OrderItemOptionDto.toDomain(): OrderItemOption {
    return OrderItemOption(
        name = name,
        value = value,
        price = price
    )
}
