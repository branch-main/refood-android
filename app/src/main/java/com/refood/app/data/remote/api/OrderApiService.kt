package com.refood.app.data.remote.api

import com.refood.app.data.remote.dto.CreateOrderRequest
import com.refood.app.data.remote.dto.OrderDto
import retrofit2.http.*

interface OrderApiService {
    
    @GET("orders")
    suspend fun getOrders(
        @Query("customer_id") customerId: Int? = null,
        @Query("restaurant_id") restaurantId: Int? = null
    ): List<OrderDto>
    
    @GET("orders/{orderId}")
    suspend fun getOrder(
        @Path("orderId") orderId: String
    ): OrderDto
    
    @POST("orders")
    suspend fun createOrder(
        @Body request: CreateOrderRequest
    ): OrderDto
    
    @POST("orders/{orderId}/cancel")
    suspend fun cancelOrder(
        @Path("orderId") orderId: String,
        @Body reason: Map<String, String>
    ): OrderDto
}
