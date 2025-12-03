package com.refood.app.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.refood.app.domain.model.Notification
import com.refood.app.domain.model.NotificationType
import com.refood.app.presentation.theme.*
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@Composable
fun NotificationsScreen(
    viewModel: NotificationsViewModel = hiltViewModel(),
    onNotificationClick: (Notification) -> Unit = {}
) {
    val state by viewModel.state.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhite)
    ) {
        when (val currentState = state) {
            is NotificationsState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PrimaryRed)
                }
            }
            is NotificationsState.Success -> {
                if (currentState.notifications.isEmpty()) {
                    EmptyNotificationsContent()
                } else {
                    NotificationsContent(
                        notifications = currentState.notifications,
                        onNotificationClick = { notification ->
                            viewModel.markAsRead(notification.id)
                            onNotificationClick(notification)
                        },
                        onMarkAllRead = { viewModel.markAllAsRead() }
                    )
                }
            }
            is NotificationsState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = currentState.message,
                            color = TextMedium,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { viewModel.loadNotifications() },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)
                        ) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyNotificationsContent() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = TextLight
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Sin notificaciones",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Las notificaciones de tus pedidos aparecerán aquí",
                fontSize = 14.sp,
                color = TextMedium
            )
        }
    }
}

@Composable
private fun NotificationsContent(
    notifications: List<Notification>,
    onNotificationClick: (Notification) -> Unit,
    onMarkAllRead: () -> Unit
) {
    val hasUnread = notifications.any { !it.isRead }
    
    Column(modifier = Modifier.fillMaxSize()) {
        if (hasUnread) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onMarkAllRead) {
                    Text(
                        text = "Marcar todo como leído",
                        color = PrimaryRed,
                        fontSize = 14.sp
                    )
                }
            }
        }
        
        // WIP Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Construction,
                    contentDescription = null,
                    tint = Color(0xFFF9A825),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Esta sección está en desarrollo",
                    fontSize = 13.sp,
                    color = Color(0xFF5D4037)
                )
            }
        }
        
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(notifications, key = { it.id }) { notification ->
                NotificationCard(
                    notification = notification,
                    onClick = { onNotificationClick(notification) }
                )
            }
        }
    }
}

@Composable
private fun NotificationCard(
    notification: Notification,
    onClick: () -> Unit
) {
    val (icon, iconColor, bgColor) = getNotificationStyle(notification.type)
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (notification.isRead) White else Color(0xFFFFF5F5)
        ),
        elevation = CardDefaults.cardElevation(if (notification.isRead) 1.dp else 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = notification.title,
                        fontSize = 14.sp,
                        fontWeight = if (notification.isRead) FontWeight.Medium else FontWeight.Bold,
                        color = TextDark,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    
                    if (!notification.isRead) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(PrimaryRed)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = notification.message,
                    fontSize = 13.sp,
                    color = TextMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(6.dp))
                
                Text(
                    text = formatTimeAgo(notification.createdAt),
                    fontSize = 11.sp,
                    color = TextLight
                )
            }
        }
    }
}

@Composable
private fun getNotificationStyle(type: NotificationType): Triple<ImageVector, Color, Color> {
    return when (type) {
        NotificationType.ORDER_PLACED -> Triple(
            Icons.Outlined.ShoppingBag,
            Color(0xFF1565C0),
            Color(0xFFE3F2FD)
        )
        NotificationType.ORDER_CONFIRMED -> Triple(
            Icons.Outlined.CheckCircle,
            Color(0xFF2E7D32),
            Color(0xFFE8F5E9)
        )
        NotificationType.ORDER_PREPARING -> Triple(
            Icons.Outlined.Restaurant,
            Color(0xFFF9A825),
            Color(0xFFFFF8E1)
        )
        NotificationType.ORDER_READY -> Triple(
            Icons.Outlined.DoneAll,
            Color(0xFF2E7D32),
            Color(0xFFE8F5E9)
        )
        NotificationType.ORDER_DELIVERING -> Triple(
            Icons.Outlined.LocalShipping,
            Color(0xFF0277BD),
            Color(0xFFE1F5FE)
        )
        NotificationType.ORDER_COMPLETED -> Triple(
            Icons.Outlined.Verified,
            Success,
            Color(0xFFE8F5E9)
        )
        NotificationType.ORDER_CANCELLED -> Triple(
            Icons.Outlined.Cancel,
            PrimaryRed,
            Color(0xFFFFEBEE)
        )
        NotificationType.PAYMENT_RECEIVED -> Triple(
            Icons.Outlined.Payments,
            Success,
            Color(0xFFE8F5E9)
        )
        NotificationType.PAYMENT_FAILED -> Triple(
            Icons.Outlined.ErrorOutline,
            PrimaryRed,
            Color(0xFFFFEBEE)
        )
        NotificationType.PROMOTION -> Triple(
            Icons.Outlined.LocalOffer,
            Color(0xFFE65100),
            Color(0xFFFFF3E0)
        )
        NotificationType.SYSTEM -> Triple(
            Icons.Outlined.Info,
            TextMedium,
            Color(0xFFF5F5F5)
        )
    }
}

private fun formatTimeAgo(dateTime: LocalDateTime): String {
    val now = LocalDateTime.now()
    val minutes = ChronoUnit.MINUTES.between(dateTime, now)
    val hours = ChronoUnit.HOURS.between(dateTime, now)
    val days = ChronoUnit.DAYS.between(dateTime, now)
    
    return when {
        minutes < 1 -> "Ahora"
        minutes < 60 -> "Hace $minutes min"
        hours < 24 -> "Hace $hours h"
        days < 7 -> "Hace $days días"
        else -> dateTime.format(DateTimeFormatter.ofPattern("dd MMM"))
    }
}
