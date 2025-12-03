package com.refood.app.data.remote.api

import com.refood.app.data.remote.dto.RestaurantDto
import com.refood.app.data.remote.request.FavoriteRequest
import retrofit2.http.*

interface UserApiService {
    
    @GET("users/{id}/favorites/")
    suspend fun getFavorites(
        @Path("id") userId: Int
    ): List<RestaurantDto>
    
    @POST("users/{id}/add-favorite/")
    suspend fun addFavorite(
        @Path("id") userId: Int,
        @Body request: FavoriteRequest
    )
    
    @HTTP(method = "DELETE", path = "users/{id}/remove-favorite/", hasBody = true)
    suspend fun removeFavorite(
        @Path("id") userId: Int,
        @Body request: FavoriteRequest
    )
}
