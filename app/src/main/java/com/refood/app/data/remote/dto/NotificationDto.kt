package com.refood.app.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.refood.app.domain.model.Notification
import com.refood.app.domain.model.NotificationType
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class NotificationDto(
    val id: Int,
    @SerializedName("user_id")
    val userId: Int,
    val type: String,
    val title: String,
    val message: String,
    val data: Map<String, Any>?,
    @SerializedName("is_read")
    val isRead: Boolean,
    @SerializedName("created_at")
    val createdAt: String
)

data class UnreadCountResponse(
    val count: Int
)

data class MarkReadResponse(
    val count: Int
)

fun NotificationDto.toDomain(): Notification {
    val formatter = DateTimeFormatter.ISO_DATE_TIME
    return Notification(
        id = id,
        userId = userId,
        type = NotificationType.fromString(type),
        title = title,
        message = message,
        data = data,
        isRead = isRead,
        createdAt = try { LocalDateTime.parse(createdAt, formatter) } catch (e: Exception) { LocalDateTime.now() }
    )
}
