package com.refood.app.domain.repository

import com.refood.app.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    suspend fun getOrders(customerId: Int): Result<List<Order>>
    suspend fun getOrder(orderId: String): Result<Order>
    suspend fun cancelOrder(orderId: String, reason: String): Result<Order>
}
