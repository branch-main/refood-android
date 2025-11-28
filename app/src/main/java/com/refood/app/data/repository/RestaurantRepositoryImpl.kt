package com.refood.app.data.repository

import com.refood.app.data.remote.api.RestaurantApiService
import com.refood.app.data.remote.dto.toDomain
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.RestaurantRepository
import javax.inject.Inject

class RestaurantRepositoryImpl @Inject constructor(
    private val apiService: RestaurantApiService
) : RestaurantRepository {
    
    override suspend fun getRestaurants(): Result<List<Restaurant>> {
        return try {
            val response = apiService.getRestaurants()
            Result.success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getRestaurant(id: Int): Result<Restaurant> {
        return try {
            val response = apiService.getRestaurant(id)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMenuItems(restaurantId: Int): Result<List<MenuItem>> {
        return try {
            val response = apiService.getMenuItems(restaurantId)
            Result.success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMenuItem(id: Int): Result<MenuItem> {
        return try {
            val response = apiService.getMenuItem(id)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getMenuCategories(restaurantId: Int): Result<List<MenuCategory>> {
        return try {
            val response = apiService.getMenuCategories(restaurantId)
            Result.success(response.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
