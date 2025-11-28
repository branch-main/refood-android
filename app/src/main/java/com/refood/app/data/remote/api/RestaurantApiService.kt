package com.refood.app.data.remote.api

import com.refood.app.data.remote.dto.MenuCategoryDto
import com.refood.app.data.remote.dto.MenuItemDto
import com.refood.app.data.remote.dto.RestaurantDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RestaurantApiService {
    
    @GET("restaurants/")
    suspend fun getRestaurants(
        @Query("search") search: String? = null
    ): List<RestaurantDto>
    
    @GET("restaurants/{id}/")
    suspend fun getRestaurant(
        @Path("id") id: Int
    ): RestaurantDto
    
    @GET("menu/")
    suspend fun getMenuItems(
        @Query("restaurant_id") restaurantId: Int
    ): List<MenuItemDto>
    
    @GET("menu/{id}/")
    suspend fun getMenuItem(
        @Path("id") id: Int
    ): MenuItemDto
    
    @GET("menu/categories/")
    suspend fun getMenuCategories(
        @Query("restaurant_id") restaurantId: Int
    ): List<MenuCategoryDto>
}
