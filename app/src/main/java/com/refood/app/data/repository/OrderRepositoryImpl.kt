package com.refood.app.data.repository

import com.refood.app.data.remote.api.OrderApiService
import com.refood.app.data.remote.api.RestaurantApiService
import com.refood.app.data.remote.dto.toDomain
import com.refood.app.domain.model.Order
import com.refood.app.domain.model.OrderItem
import com.refood.app.domain.repository.OrderRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepositoryImpl @Inject constructor(
    private val orderApiService: OrderApiService,
    private val restaurantApiService: RestaurantApiService
) : OrderRepository {
    
    override suspend fun getOrders(customerId: Int): Result<List<Order>> {
        return try {
            val orders = orderApiService.getOrders(customerId = customerId)
            val domainOrders = orders.map { orderDto ->
                val order = orderDto.toDomain()
                // Enrich items with images from Django API
                val enrichedItems = order.items.map { item ->
                    enrichItemWithImage(item)
                }
                order.copy(items = enrichedItems)
            }
            Result.success(domainOrders)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getOrder(orderId: String): Result<Order> {
        return try {
            val orderDto = orderApiService.getOrder(orderId)
            val order = orderDto.toDomain()
            // Enrich items with images from Django API
            val enrichedItems = order.items.map { item ->
                enrichItemWithImage(item)
            }
            Result.success(order.copy(items = enrichedItems))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun cancelOrder(orderId: String, reason: String): Result<Order> {
        return try {
            val order = orderApiService.cancelOrder(orderId, mapOf("reason" to reason))
            Result.success(order.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private suspend fun enrichItemWithImage(item: OrderItem): OrderItem {
        return try {
            val menuItem = restaurantApiService.getMenuItem(item.menuItemId)
            item.copy(
                name = menuItem.name,
                image = menuItem.image
            )
        } catch (e: Exception) {
            // If we can't fetch the menu item, return the item as-is
            item
        }
    }
}
