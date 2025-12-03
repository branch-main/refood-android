package com.refood.app.domain.repository

import com.refood.app.domain.model.Restaurant

interface FavoriteRepository {
    suspend fun getFavorites(userId: Int): Result<List<Restaurant>>
    suspend fun addFavorite(userId: Int, restaurantId: Int): Result<Unit>
    suspend fun removeFavorite(userId: Int, restaurantId: Int): Result<Unit>
}
