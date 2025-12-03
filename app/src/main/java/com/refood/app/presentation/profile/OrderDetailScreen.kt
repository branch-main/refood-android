package com.refood.app.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.refood.app.R
import com.refood.app.domain.model.Order
import com.refood.app.domain.model.OrderItem
import com.refood.app.domain.model.OrderStatus
import com.refood.app.presentation.theme.*
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderDetailScreen(
    order: Order,
    onBack: () -> Unit,
    onCancelOrder: ((String) -> Unit)? = null
) {
    val dateFormatter = remember { DateTimeFormatter.ofPattern("dd MMM yyyy") }
    val timeFormatter = remember { DateTimeFormatter.ofPattern("HH:mm") }
    
    val canCancel = order.status != OrderStatus.COMPLETED &&
            order.status != OrderStatus.CANCELLED &&
            order.status != OrderStatus.DELIVERING &&
            order.status != OrderStatus.READY
    
    Scaffold(
        containerColor = OffWhite,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Pedido #${order.id.take(8).uppercase()}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${order.createdAt.format(dateFormatter)} • ${order.createdAt.format(timeFormatter)}",
                            fontSize = 12.sp,
                            color = TextMedium
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    OrderStatusChipLarge(status = order.status)
                    Spacer(modifier = Modifier.width(12.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                // Customer Info (if available)
                if (order.customerFirstName.isNotBlank() || order.customerLastName.isNotBlank()) {
                    SectionCard(title = "Cliente") {
                        Text(
                            text = "${order.customerFirstName} ${order.customerLastName}".trim(),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextDark
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
                
                // Delivery Address
                SectionCard(title = "Dirección de entrega") {
                    Row(
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = TextMedium,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = order.deliveryAddress,
                            fontSize = 14.sp,
                            color = TextDark
                        )
                    }
                }
                
                // Delivered At (if completed)
                if (order.status == OrderStatus.COMPLETED && order.deliveredAt != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    val deliveredFormatter = remember { DateTimeFormatter.ofPattern("dd MMM yyyy 'a las' HH:mm") }
                    
                    SectionCard(title = "Entregado") {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = Success,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = order.deliveredAt.format(deliveredFormatter),
                                fontSize = 14.sp,
                                color = TextDark
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Order Items
                SectionCard(title = "Productos (${order.items.size})") {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        order.items.forEach { item ->
                            OrderItemCard(item = item)
                        }
                    }
                }
            }
            
            // Footer with totals and actions
            Surface(
                color = White,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .navigationBarsPadding()
                ) {
                    // Totals
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Subtotal",
                            fontSize = 14.sp,
                            color = TextMedium
                        )
                        Text(
                            text = "S/ ${String.format("%.2f", order.totalPrice - order.deliveryFee)}",
                            fontSize = 14.sp,
                            color = TextDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Delivery",
                            fontSize = 14.sp,
                            color = TextMedium
                        )
                        Text(
                            text = "S/ ${String.format("%.2f", order.deliveryFee)}",
                            fontSize = 14.sp,
                            color = TextDark
                        )
                    }
                    
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = DividerLight
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Total",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Text(
                            text = "S/ ${String.format("%.2f", order.totalPrice)}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Actions
                    when {
                        canCancel && onCancelOrder != null -> {
                            OutlinedButton(
                                onClick = { onCancelOrder(order.id) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = PrimaryRed
                                ),
                                border = ButtonDefaults.outlinedButtonBorder.copy(
                                    brush = androidx.compose.ui.graphics.SolidColor(PrimaryRed.copy(alpha = 0.5f))
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Cancelar pedido",
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                        order.status == OrderStatus.READY -> {
                            StatusInfoCard(
                                icon = Icons.Outlined.Schedule,
                                text = "Esperando repartidor",
                                backgroundColor = Color(0xFFE8F5E9),
                                textColor = Success
                            )
                        }
                        order.status == OrderStatus.DELIVERING -> {
                            StatusInfoCard(
                                icon = Icons.Outlined.LocalShipping,
                                text = "Tu pedido está en camino",
                                backgroundColor = Color(0xFFFFF3E0),
                                textColor = Color(0xFFE65100)
                            )
                        }
                        order.status == OrderStatus.COMPLETED -> {
                            StatusInfoCard(
                                icon = Icons.Outlined.CheckCircle,
                                text = "Pedido completado",
                                backgroundColor = Color(0xFFE8F5E9),
                                textColor = Success
                            )
                        }
                        order.status == OrderStatus.CANCELLED -> {
                            StatusInfoCard(
                                icon = Icons.Outlined.Cancel,
                                text = "Pedido cancelado",
                                backgroundColor = Color(0xFFFFEBEE),
                                textColor = PrimaryRed
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun OrderItemCard(item: OrderItem) {
    val optionsTotal = item.options.sumOf { it.price }
    val itemTotalPrice = (item.price + optionsTotal) * item.quantity
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF9FAFB), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        // Product image
        if (item.image != null) {
            AsyncImage(
                model = item.image,
                contentDescription = item.name,
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(LightGray),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Restaurant,
                    contentDescription = null,
                    tint = TextMedium,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = item.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextDark,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFE5E7EB)
                ) {
                    Text(
                        text = "x${item.quantity}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextDark,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            
            if (item.options.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item.options.forEach { option ->
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFEFF6FF)
                        ) {
                            Text(
                                text = "${option.name}: ${option.value}" + 
                                    if (option.price > 0) " (+S/${String.format("%.2f", option.price)})" else "",
                                fontSize = 10.sp,
                                color = Color(0xFF2563EB),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "S/ ${String.format("%.2f", itemTotalPrice)}",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
        }
    }
}

@Composable
private fun OrderStatusChipLarge(status: OrderStatus) {
    val (backgroundColor, textColor) = when (status) {
        OrderStatus.PENDING -> Color(0xFFFFF3E0) to Color(0xFFE65100)
        OrderStatus.CONFIRMED -> Color(0xFFE3F2FD) to Color(0xFF1565C0)
        OrderStatus.PREPARING -> Color(0xFFFFF8E1) to Color(0xFFF9A825)
        OrderStatus.READY -> Color(0xFFE8F5E9) to Color(0xFF2E7D32)
        OrderStatus.DELIVERING -> Color(0xFFE1F5FE) to Color(0xFF0277BD)
        OrderStatus.COMPLETED -> Color(0xFFE8F5E9) to Success
        OrderStatus.CANCELLED -> Color(0xFFFFEBEE) to PrimaryRed
    }
    
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val icon = when (status) {
                OrderStatus.PENDING -> Icons.Outlined.Schedule
                OrderStatus.CONFIRMED -> Icons.Outlined.CheckCircle
                OrderStatus.PREPARING -> Icons.Outlined.Restaurant
                OrderStatus.READY -> Icons.Outlined.DoneAll
                OrderStatus.DELIVERING -> Icons.Outlined.LocalShipping
                OrderStatus.COMPLETED -> Icons.Outlined.Verified
                OrderStatus.CANCELLED -> Icons.Outlined.Cancel
            }
            
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = status.displayName(),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = textColor
            )
        }
    }
}

@Composable
private fun StatusInfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    backgroundColor: Color,
    textColor: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = textColor
            )
        }
    }
}
