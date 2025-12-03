package com.refood.app.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
import com.refood.app.presentation.theme.OffWhite
import com.refood.app.presentation.theme.White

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
            .background(Color(0xFFE0E0E0))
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
                    .background(Color(0xFFE0E0E0))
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhite)
    ) {
        // Banner with aspect ratio 4:3
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
        ) {
            ShimmerBox(
                modifier = Modifier.fillMaxSize(),
                cornerRadius = 0.dp
            )
            
            // Bottom rounded shape overlay
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp)
                    .align(androidx.compose.ui.Alignment.BottomCenter)
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(OffWhite)
            )
        }
        
        // Info section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(OffWhite)
                .padding(horizontal = 20.dp)
        ) {
            // Restaurant name
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                ShimmerBox(
                    modifier = Modifier
                        .weight(1f)
                        .height(28.dp)
                        .padding(end = 60.dp),
                    cornerRadius = 6.dp
                )
                ShimmerBox(
                    modifier = Modifier
                        .width(90.dp)
                        .height(16.dp),
                    cornerRadius = 4.dp
                )
            }
            
            Spacer(Modifier.height(8.dp))
            
            // Description
            ShimmerBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp),
                cornerRadius = 4.dp
            )
            
            Spacer(Modifier.height(12.dp))
            
            // Rating, time, delivery row
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                ShimmerBox(
                    modifier = Modifier
                        .width(60.dp)
                        .height(16.dp),
                    cornerRadius = 4.dp
                )
                ShimmerBox(
                    modifier = Modifier
                        .width(80.dp)
                        .height(16.dp),
                    cornerRadius = 4.dp
                )
                ShimmerBox(
                    modifier = Modifier
                        .width(70.dp)
                        .height(16.dp),
                    cornerRadius = 4.dp
                )
            }
            
            Spacer(Modifier.height(12.dp))
            
            // Categories bar (white pill container)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                color = White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    repeat(4) {
                        ShimmerBox(
                            modifier = Modifier
                                .width(if (it == 0) 55.dp else 70.dp)
                                .height(32.dp),
                            cornerRadius = 50.dp
                        )
                    }
                }
            }
            
            Spacer(Modifier.height(12.dp))
            
            // Menu items
            repeat(4) {
                MenuItemSkeleton()
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun MenuItemSkeleton() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(12.dp)
        ) {
            // Content column
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(end = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top: Name and description
                Column {
                    ShimmerBox(
                        modifier = Modifier
                            .width(140.dp)
                            .height(18.dp),
                        cornerRadius = 4.dp
                    )
                    Spacer(Modifier.height(6.dp))
                    ShimmerBox(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp),
                        cornerRadius = 4.dp
                    )
                    Spacer(Modifier.height(4.dp))
                    ShimmerBox(
                        modifier = Modifier
                            .width(100.dp)
                            .height(14.dp),
                        cornerRadius = 4.dp
                    )
                }
                
                // Bottom: Price
                ShimmerBox(
                    modifier = Modifier
                        .width(70.dp)
                        .height(18.dp),
                    cornerRadius = 4.dp
                )
            }
            
            // Image placeholder
            ShimmerBox(
                modifier = Modifier.size(88.dp),
                cornerRadius = 12.dp
            )
        }
    }
}
