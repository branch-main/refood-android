package com.refood.app.data.repository

import com.refood.app.data.mock.MockData
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.RestaurantRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class MockRestaurantRepository @Inject constructor() : RestaurantRepository {
    
    override suspend fun getRestaurants(): Result<List<Restaurant>> {
        delay(500) // Simulate network delay
        return Result.success(MockData.restaurants)
    }
    
    override suspend fun getRestaurant(id: Int): Result<Restaurant> {
        delay(300)
        val restaurant = MockData.restaurants.find { it.id == id }
        return if (restaurant != null) {
            Result.success(restaurant)
        } else {
            Result.failure(Exception("Restaurant not found"))
        }
    }
    
    override suspend fun getMenuItems(restaurantId: Int): Result<List<MenuItem>> {
        delay(400)
        return Result.success(MockData.getMenuForRestaurant(restaurantId))
    }
    
    override suspend fun getMenuItem(id: Int): Result<MenuItem> {
        delay(300)
        val menuItem = MockData.getMenuItem(id)
        return if (menuItem != null) {
            Result.success(menuItem)
        } else {
            Result.failure(Exception("Menu item not found"))
        }
    }
    
    override suspend fun getMenuCategories(restaurantId: Int): Result<List<MenuCategory>> {
        delay(300)
        return Result.success(MockData.getCategoriesForRestaurant(restaurantId))
    }
}
