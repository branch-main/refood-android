package com.refood.app.data.remote.api

import com.refood.app.data.remote.dto.MarkReadResponse
import com.refood.app.data.remote.dto.NotificationDto
import com.refood.app.data.remote.dto.UnreadCountResponse
import retrofit2.http.*

interface NotificationApiService {
    
    @GET("notifications/")
    suspend fun getNotifications(
        @Query("limit") limit: Int = 50
    ): List<NotificationDto>
    
    @GET("notifications/unread_count/")
    suspend fun getUnreadCount(): UnreadCountResponse
    
    @POST("notifications/{id}/read/")
    suspend fun markAsRead(
        @Path("id") id: Int
    ): NotificationDto
    
    @POST("notifications/read_all/")
    suspend fun markAllAsRead(): MarkReadResponse
    
    @DELETE("notifications/{id}/")
    suspend fun deleteNotification(
        @Path("id") id: Int
    )
}
