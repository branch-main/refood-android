package com.refood.app.data.repository

import com.refood.app.data.remote.api.UserApiService
import com.refood.app.data.remote.dto.toDomain
import com.refood.app.data.remote.request.FavoriteRequest
import com.refood.app.domain.model.Restaurant
import com.refood.app.domain.repository.FavoriteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoriteRepositoryImpl @Inject constructor(
    private val userApiService: UserApiService
) : FavoriteRepository {
    
    override suspend fun getFavorites(userId: Int): Result<List<Restaurant>> {
        return try {
            val favorites = userApiService.getFavorites(userId)
            Result.success(favorites.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun addFavorite(userId: Int, restaurantId: Int): Result<Unit> {
        return try {
            userApiService.addFavorite(userId, FavoriteRequest(restaurantId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun removeFavorite(userId: Int, restaurantId: Int): Result<Unit> {
        return try {
            userApiService.removeFavorite(userId, FavoriteRequest(restaurantId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
