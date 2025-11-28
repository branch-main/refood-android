package com.refood.app.domain.repository

import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.Restaurant

interface RestaurantRepository {
    suspend fun getRestaurants(): Result<List<Restaurant>>
    suspend fun getRestaurant(id: Int): Result<Restaurant>
    suspend fun getMenuItems(restaurantId: Int): Result<List<MenuItem>>
    suspend fun getMenuItem(id: Int): Result<MenuItem>
    suspend fun getMenuCategories(restaurantId: Int): Result<List<MenuCategory>>
}
