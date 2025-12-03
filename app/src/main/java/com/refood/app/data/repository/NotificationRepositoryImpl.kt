package com.refood.app.data.repository

import com.refood.app.data.remote.api.NotificationApiService
import com.refood.app.data.remote.dto.toDomain
import com.refood.app.domain.model.Notification
import com.refood.app.domain.repository.NotificationRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationRepositoryImpl @Inject constructor(
    private val notificationApiService: NotificationApiService
) : NotificationRepository {
    
    override suspend fun getNotifications(limit: Int): Result<List<Notification>> {
        return try {
            val notifications = notificationApiService.getNotifications(limit)
            Result.success(notifications.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getUnreadCount(): Result<Int> {
        return try {
            val response = notificationApiService.getUnreadCount()
            Result.success(response.count)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun markAsRead(id: Int): Result<Notification> {
        return try {
            val notification = notificationApiService.markAsRead(id)
            Result.success(notification.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun markAllAsRead(): Result<Int> {
        return try {
            val response = notificationApiService.markAllAsRead()
            Result.success(response.count)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deleteNotification(id: Int): Result<Unit> {
        return try {
            notificationApiService.deleteNotification(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
