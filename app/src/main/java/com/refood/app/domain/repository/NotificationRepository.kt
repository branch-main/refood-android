package com.refood.app.domain.repository

import com.refood.app.domain.model.Notification

interface NotificationRepository {
    suspend fun getNotifications(limit: Int = 50): Result<List<Notification>>
    suspend fun getUnreadCount(): Result<Int>
    suspend fun markAsRead(id: Int): Result<Notification>
    suspend fun markAllAsRead(): Result<Int>
    suspend fun deleteNotification(id: Int): Result<Unit>
}
