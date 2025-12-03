package com.refood.app.domain.model

import java.time.LocalDateTime

data class Notification(
    val id: Int,
    val userId: Int,
    val type: NotificationType,
    val title: String,
    val message: String,
    val data: Map<String, Any>?,
    val isRead: Boolean,
    val createdAt: LocalDateTime
)

enum class NotificationType {
    ORDER_PLACED,
    ORDER_CONFIRMED,
    ORDER_PREPARING,
    ORDER_READY,
    ORDER_DELIVERING,
    ORDER_COMPLETED,
    ORDER_CANCELLED,
    PAYMENT_RECEIVED,
    PAYMENT_FAILED,
    PROMOTION,
    SYSTEM;
    
    companion object {
        fun fromString(value: String): NotificationType {
            return try {
                valueOf(value.uppercase())
            } catch (e: Exception) {
                SYSTEM
            }
        }
    }
}
