package com.refood.app.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun shimmerBrush(): Brush {
    val shimmerColors = listOf(
        Color(0xFFE0E0E0),
        Color(0xFFF5F5F5),
        Color(0xFFE0E0E0)
    )
    
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer"
    )
    
    return Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(translateAnim.value - 200f, translateAnim.value - 200f),
        end = Offset(translateAnim.value, translateAnim.value)
    )
}

@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 8.dp
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(shimmerBrush())
    )
}

@Composable
fun ShimmerAsyncImage(
    imageUrl: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    error: Painter? = null
) {
    var isLoading by remember { mutableStateOf(true) }
    
    Box(modifier = modifier) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = contentDescription,
            modifier = Modifier.matchParentSize(),
            contentScale = contentScale,
            error = error,
            onLoading = { isLoading = true },
            onSuccess = { isLoading = false },
            onError = { isLoading = false }
        )
        
        if (isLoading) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(shimmerBrush())
            )
        }
    }
}

@Composable
fun HomeScreenSkeleton(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        
        // Categories skeleton
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            repeat(5) {
                Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    ShimmerBox(
                        modifier = Modifier.size(56.dp),
                        cornerRadius = 28.dp
                    )
                    Spacer(Modifier.height(6.dp))
                    ShimmerBox(
                        modifier = Modifier
                            .width(48.dp)
                            .height(12.dp),
                        cornerRadius = 4.dp
                    )
                }
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        // Section title skeleton
        ShimmerBox(
            modifier = Modifier
                .width(180.dp)
                .height(20.dp),
            cornerRadius = 4.dp
        )
        Spacer(Modifier.height(8.dp))
        ShimmerBox(
            modifier = Modifier
                .width(140.dp)
                .height(14.dp),
            cornerRadius = 4.dp
        )
        
        Spacer(Modifier.height(16.dp))
        
        // Featured restaurants skeleton
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            repeat(2) {
                RestaurantCardSkeleton(
                    modifier = Modifier.width(280.dp)
                )
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        // Section title skeleton
        ShimmerBox(
            modifier = Modifier
                .width(120.dp)
                .height(20.dp),
            cornerRadius = 4.dp
        )
        Spacer(Modifier.height(8.dp))
        ShimmerBox(
            modifier = Modifier
                .width(160.dp)
                .height(14.dp),
            cornerRadius = 4.dp
        )
        
        Spacer(Modifier.height(16.dp))
        
        // Restaurant list skeleton
        repeat(3) {
            RestaurantCardSkeleton(
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun RestaurantCardSkeleton(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        // Banner
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f),
            cornerRadius = 12.dp
        )
        
        Spacer(Modifier.height(10.dp))
        
        // Name and rating
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ShimmerBox(
                modifier = Modifier
                    .weight(1f)
                    .height(18.dp)
                    .padding(end = 40.dp),
                cornerRadius = 4.dp
            )
            ShimmerBox(
                modifier = Modifier
                    .width(40.dp)
                    .height(18.dp),
                cornerRadius = 4.dp
            )
        }
        
        Spacer(Modifier.height(6.dp))
        
        // Time and delivery
        ShimmerBox(
            modifier = Modifier
                .width(150.dp)
                .height(14.dp),
            cornerRadius = 4.dp
        )
    }
}

@Composable
fun RestaurantDetailSkeleton() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Banner
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp),
            cornerRadius = 0.dp
        )
        
        // Info section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Restaurant name
            ShimmerBox(
                modifier = Modifier
                    .width(200.dp)
                    .height(24.dp),
                cornerRadius = 4.dp
            )
            
            Spacer(Modifier.height(8.dp))
            
            // Rating and info
            ShimmerBox(
                modifier = Modifier
                    .width(250.dp)
                    .height(16.dp),
                cornerRadius = 4.dp
            )
            
            Spacer(Modifier.height(20.dp))
            
            // Categories
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                repeat(4) {
                    ShimmerBox(
                        modifier = Modifier
                            .width(80.dp)
                            .height(36.dp),
                        cornerRadius = 18.dp
                    )
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            // Menu items
            repeat(4) {
                MenuItemSkeleton()
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun MenuItemSkeleton() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            ShimmerBox(
                modifier = Modifier
                    .width(150.dp)
                    .height(18.dp),
                cornerRadius = 4.dp
            )
            Spacer(Modifier.height(6.dp))
            ShimmerBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .padding(end = 20.dp),
                cornerRadius = 4.dp
            )
            Spacer(Modifier.height(4.dp))
            ShimmerBox(
                modifier = Modifier
                    .width(100.dp)
                    .height(14.dp),
                cornerRadius = 4.dp
            )
            Spacer(Modifier.height(8.dp))
            ShimmerBox(
                modifier = Modifier
                    .width(70.dp)
                    .height(18.dp),
                cornerRadius = 4.dp
            )
        }
        
        Spacer(Modifier.width(12.dp))
        
        ShimmerBox(
            modifier = Modifier.size(100.dp),
            cornerRadius = 12.dp
        )
    }
}
