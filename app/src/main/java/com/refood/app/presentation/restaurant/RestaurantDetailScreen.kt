package com.refood.app.presentation.restaurant

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.refood.app.R
import com.refood.app.domain.model.MenuCategory
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.Restaurant
import com.refood.app.presentation.theme.*

@Composable
fun RestaurantDetailScreenWithViewModel(
    restaurantId: Int,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit = {},
    onMenuItemClick: (MenuItem) -> Unit = {},
    viewModel: RestaurantDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Load restaurant on first composition
    LaunchedEffect(restaurantId) {
        viewModel.loadRestaurant(restaurantId)
    }
    
    if (uiState.isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = PrimaryRed)
        }
        return
    }
    
    if (uiState.error != null || uiState.restaurant == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = uiState.error ?: "Error loading restaurant",
                    color = TextMedium
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { viewModel.retry() },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed)
                ) {
                    Text("Reintentar")
                }
            }
        }
        return
    }
    
    RestaurantDetailScreen(
        restaurant = uiState.restaurant!!,
        menuCategories = uiState.menuCategories,
        menuItems = uiState.menuItems,
        onBackClick = onBackClick,
        onSearchClick = onSearchClick,
        onMenuItemClick = onMenuItemClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailScreen(
    restaurant: Restaurant,
    menuCategories: List<MenuCategory> = emptyList(),
    menuItems: List<MenuItem> = emptyList(),
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit = {},
    onMenuItemClick: (MenuItem) -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }
    var selectedCategoryId by remember { mutableStateOf<Int?>(null) }
    
    val lazyListState = rememberLazyListState()
    val isScrolled by remember {
        derivedStateOf { lazyListState.firstVisibleItemIndex > 0 || lazyListState.firstVisibleItemScrollOffset > 100 }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = lazyListState,
            modifier = Modifier.fillMaxSize()
        ) {
            // Banner
            item {
                RestaurantBanner(
                    restaurant = restaurant,
                    isFavorite = isFavorite,
                    onFavoriteClick = { isFavorite = !isFavorite },
                    onBackClick = onBackClick,
                    onSearchClick = onSearchClick
                )
            }
            
            // Restaurant Info
            item {
                RestaurantInfo(restaurant = restaurant)
            }
            
            // Category Chips
            item {
                CategoryChips(
                    categories = menuCategories,
                    selectedCategoryId = selectedCategoryId,
                    onCategorySelected = { selectedCategoryId = it }
                )
            }
            
            // Menu Items grouped by category
            menuCategories.forEach { category ->
                val categoryItems = menuItems.filter { it.categoryId == category.id && it.isAvailable }
                if (categoryItems.isNotEmpty()) {
                    item {
                        Text(
                            text = category.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = TextDark,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                        )
                    }
                    
                    items(categoryItems) { menuItem ->
                        MenuItemCard(
                            menuItem = menuItem,
                            onClick = { onMenuItemClick(menuItem) },
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                        )
                    }
                }
            }
            
            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
        
        // Floating header when scrolled
        AnimatedVisibility(
            visible = isScrolled,
            enter = fadeIn(animationSpec = tween(200)),
            exit = fadeOut(animationSpec = tween(200)),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            FloatingHeader(
                restaurantName = restaurant.name,
                onBackClick = onBackClick,
                onSearchClick = onSearchClick,
                isFavorite = isFavorite,
                onFavoriteClick = { isFavorite = !isFavorite }
            )
        }
    }
}

@Composable
private fun RestaurantBanner(
    restaurant: Restaurant,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
    ) {
        // Banner Image
        if (restaurant.banner != null) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(restaurant.banner)
                    .crossfade(true)
                    .build(),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.comidaaa),
                error = painterResource(R.drawable.comidaaa)
            )
        } else {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(R.drawable.comidaaa)
                    .build(),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        
        // Gradient overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.4f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.6f)
                        )
                    )
                )
        )
        
        // Top bar with back, search and favorite
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(36.dp)
                    .background(White.copy(alpha = 0.9f), CircleShape)
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = TextDark,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                IconButton(
                    onClick = onSearchClick,
                    modifier = Modifier
                        .size(36.dp)
                        .background(White.copy(alpha = 0.9f), CircleShape)
                ) {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = TextDark,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .size(36.dp)
                        .background(White.copy(alpha = 0.9f), CircleShape)
                ) {
                    Icon(
                        if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint = if (isFavorite) PrimaryRed else TextDark,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        
        // Bottom rounded shape
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .align(Alignment.BottomCenter)
                .background(
                    OffWhite,
                    RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
        )
    }
}

@Composable
private fun RestaurantInfo(restaurant: Restaurant) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(OffWhite)
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = restaurant.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )
        
        Spacer(Modifier.height(4.dp))
        
        Text(
            text = restaurant.description,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMedium
        )
        
        Spacer(Modifier.height(12.dp))
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Rating
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Filled.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB800),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "${restaurant.rating}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark
                )
                Text(
                    text = " (${restaurant.totalReviews})",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMedium
                )
            }
            
            // Prep time
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "🕐",
                    fontSize = 14.sp
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "${restaurant.minPreparationTime}-${restaurant.maxPreparationTime} min",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMedium
                )
            }
            
            // Delivery cost
            Text(
                text = if (restaurant.deliveryCost > 0) "S/${String.format("%.2f", restaurant.deliveryCost)} envío" else "Envío gratis",
                style = MaterialTheme.typography.bodySmall,
                color = if (restaurant.deliveryCost > 0) TextMedium else Success,
                fontWeight = if (restaurant.deliveryCost == 0.0) FontWeight.Medium else FontWeight.Normal
            )
        }
        
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun CategoryChips(
    categories: List<MenuCategory>,
    selectedCategoryId: Int?,
    onCategorySelected: (Int?) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .background(OffWhite)
            .padding(vertical = 12.dp),
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            CategoryChip(
                text = "Todos",
                selected = selectedCategoryId == null,
                onClick = { onCategorySelected(null) }
            )
        }
        items(categories) { category ->
            CategoryChip(
                text = category.name,
                selected = selectedCategoryId == category.id,
                onClick = { onCategorySelected(category.id) }
            )
        }
    }
}

@Composable
private fun CategoryChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) PrimaryRed else White,
        modifier = Modifier.height(36.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (selected) White else TextDark
            )
        }
    }
}

@Composable
private fun MenuItemCard(
    menuItem: MenuItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 12.dp)
            ) {
                Text(
                    text = menuItem.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(Modifier.height(4.dp))
                
                Text(
                    text = menuItem.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(Modifier.height(8.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (menuItem.discountedPrice != null) {
                        Text(
                            text = "S/${String.format("%.2f", menuItem.discountedPrice)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryRed
                        )
                        Text(
                            text = "S/${String.format("%.2f", menuItem.price)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextLight,
                            textDecoration = TextDecoration.LineThrough
                        )
                    } else {
                        Text(
                            text = "S/${String.format("%.2f", menuItem.price)}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }
                }
            }
            
            // Image with add button
            Box {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(menuItem.image ?: R.drawable.comidaaa)
                        .crossfade(true)
                        .build(),
                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.comidaaa),
                    error = painterResource(R.drawable.comidaaa)
                )
                
                // Add button
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = 6.dp, y = 6.dp),
                    shape = CircleShape,
                    color = PrimaryRed,
                    shadowElevation = 4.dp
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Agregar",
                        tint = White,
                        modifier = Modifier
                            .size(32.dp)
                            .padding(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FloatingHeader(
    restaurantName: String,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {
    Surface(
        color = White,
        shadowElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = TextDark
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = restaurantName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Default.Search, contentDescription = "Buscar", tint = TextDark)
                }
                IconButton(onClick = onFavoriteClick) {
                    Icon(
                        if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint = if (isFavorite) PrimaryRed else TextDark
                    )
                }
            }
        }
    }
}
