package com.refood.app.presentation.restaurant

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.DeliveryDining
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.refood.app.presentation.components.RestaurantDetailSkeleton
import com.refood.app.presentation.components.ShimmerAsyncImage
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
        RestaurantDetailSkeleton()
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
    var showInfoSheet by remember { mutableStateOf(false) }
    
    val lazyListState = rememberLazyListState()
    val isScrolled by remember {
        derivedStateOf { lazyListState.firstVisibleItemIndex > 0 }
    }
    
    // Pre-compute filtered items to avoid recalculation during scroll
    val groupedMenuItems = remember(menuItems, menuCategories) {
        menuCategories.associateWith { category ->
            menuItems.filter { it.categoryId == category.id && it.isAvailable }
        }.filterValues { it.isNotEmpty() }
    }
    
    // Bottom sheet for restaurant info
    if (showInfoSheet) {
        RestaurantInfoBottomSheet(
            restaurant = restaurant,
            menuItemsCount = menuItems.size,
            onDismiss = { showInfoSheet = false }
        )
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
                RestaurantInfo(
                    restaurant = restaurant,
                    onMoreInfoClick = { showInfoSheet = true }
                )
            }
            
            // Category Chips
            item {
                CategoryChips(
                    categories = menuCategories,
                    selectedCategoryId = selectedCategoryId,
                    onCategorySelected = { categoryId ->
                        selectedCategoryId = categoryId
                    }
                )
            }
            
            // Menu Items grouped by category
            groupedMenuItems.forEach { (category, categoryItems) ->
                items(categoryItems, key = { it.id }) { menuItem ->
                    MenuItemCard(
                        menuItem = menuItem,
                        onClick = { onMenuItemClick(menuItem) },
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                    )
                }
            }
            
            // Bottom spacing
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
        
        // Floating header when scrolled
        AnimatedVisibility(
            visible = isScrolled,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = tween(300)
            ) + fadeIn(animationSpec = tween(300)),
            exit = slideOutVertically(
                targetOffsetY = { -it },
                animationSpec = tween(200)
            ) + fadeOut(animationSpec = tween(200)),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            FloatingHeader(
                restaurant = restaurant,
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
            .aspectRatio(4f / 3f)
    ) {
        // Banner Image
        ShimmerAsyncImage(
            imageUrl = restaurant.banner ?: R.drawable.comidaaa,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            error = painterResource(R.drawable.comidaaa)
        )
        
        // Dark overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.35f))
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
private fun RestaurantInfo(
    restaurant: Restaurant,
    onMoreInfoClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(OffWhite)
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = restaurant.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                modifier = Modifier.weight(1f)
            )
            
            Text(
                text = "Más información",
                style = MaterialTheme.typography.bodySmall,
                color = PrimaryRed,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .clickable { onMoreInfoClick() }
                    .padding(start = 8.dp)
            )
        }
        
        Spacer(Modifier.height(4.dp))
        
        Text(
            text = restaurant.description,
            style = MaterialTheme.typography.bodyMedium,
            color = TextMedium
        )
        
        Spacer(Modifier.height(16.dp))
        
        // Info chips row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Rating chip
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFFFF8E1)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFB800),
                        modifier = Modifier.size(16.dp)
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
            }
            
            // Prep time chip
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = LightGray
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AccessTime,
                        contentDescription = null,
                        tint = TextMedium,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "${restaurant.minPreparationTime}-${restaurant.maxPreparationTime} min",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = TextDark
                    )
                }
            }
            
            // Delivery cost chip
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (restaurant.deliveryCost == 0.0) Success.copy(alpha = 0.1f) else LightGray
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeliveryDining,
                        contentDescription = null,
                        tint = if (restaurant.deliveryCost == 0.0) Success else TextMedium,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = if (restaurant.deliveryCost > 0) "S/${"%.2f".format(restaurant.deliveryCost)}" else "Gratis",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = if (restaurant.deliveryCost == 0.0) Success else TextDark
                    )
                }
            }
        }
        
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun CategoryChips(
    categories: List<MenuCategory>,
    selectedCategoryId: Int?,
    onCategorySelected: (Int?) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .background(OffWhite)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        shape = RoundedCornerShape(50),
        color = White
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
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
        color = if (selected) PrimaryRed else Color.Transparent,
        modifier = Modifier.height(32.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (selected) White else TextMedium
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
    // Pre-compute formatted strings
    val priceText = remember(menuItem.price) { "S/${"%.2f".format(menuItem.price)}" }
    val discountInfo = remember(menuItem.price, menuItem.discountedPrice) {
        menuItem.discountedPrice?.let { discounted ->
            Triple(
                "S/${"%.2f".format(discounted)}",
                ((menuItem.price - discounted) / menuItem.price * 100).toInt(),
                priceText
            )
        }
    }
    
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
                .height(IntrinsicSize.Min)
                .padding(12.dp)
        ) {
            // Info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(end = 12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top: Name and description
                Column {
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
                }
                
                // Bottom: Price section
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (discountInfo != null) {
                        Text(
                            text = discountInfo.first,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryRed
                        )
                        Text(
                            text = discountInfo.third,
                            style = MaterialTheme.typography.bodySmall,
                            color = TextLight,
                            textDecoration = TextDecoration.LineThrough
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = PrimaryRed.copy(alpha = 0.1f)
                        ) {
                            Text(
                                text = "-${discountInfo.second}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = PrimaryRed,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    } else {
                        Text(
                            text = priceText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                    }
                }
            }
            
            // Image with add button
            Box {
                ShimmerAsyncImage(
                    imageUrl = menuItem.image ?: R.drawable.comidaaa,
                    contentDescription = null,
                    modifier = Modifier
                        .size(88.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop,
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
    restaurant: Restaurant,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                spotColor = Color.Black.copy(alpha = 0.1f)
            ),
        color = White
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Back button with subtle background
                Surface(
                    onClick = onBackClick,
                    shape = RoundedCornerShape(12.dp),
                    color = LightGray.copy(alpha = 0.5f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = TextDark,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                
                Spacer(Modifier.width(12.dp))
                
                // Restaurant info card
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Logo
                    ShimmerAsyncImage(
                        imageUrl = restaurant.logo ?: R.drawable.comidaaa,
                        contentDescription = null,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop,
                        error = painterResource(R.drawable.comidaaa)
                    )
                    
                    Spacer(Modifier.width(10.dp))
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = restaurant.name,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TextDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            // Rating badge
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFFFB800),
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "${restaurant.rating}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = TextDark
                                )
                            }
                            
                            // Dot separator
                            Box(
                                modifier = Modifier
                                    .size(3.dp)
                                    .background(TextLight, CircleShape)
                            )
                            
                            // Delivery time
                            Text(
                                text = "${restaurant.minPreparationTime}-${restaurant.maxPreparationTime} min",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium
                            )
                        }
                    }
                }
                
                Spacer(Modifier.width(8.dp))
                
                // Action buttons
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        onClick = onSearchClick,
                        shape = RoundedCornerShape(12.dp),
                        color = LightGray.copy(alpha = 0.5f),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "Buscar",
                                tint = TextDark,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    
                    Surface(
                        onClick = onFavoriteClick,
                        shape = RoundedCornerShape(12.dp),
                        color = if (isFavorite) PrimaryRed.copy(alpha = 0.1f) else LightGray.copy(alpha = 0.5f),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favorito",
                                tint = if (isFavorite) PrimaryRed else TextDark,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
            
            // Gradient bottom border
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                PrimaryRed.copy(alpha = 0.3f),
                                PrimaryRed,
                                PrimaryRed.copy(alpha = 0.3f)
                            )
                        )
                    )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RestaurantInfoBottomSheet(
    restaurant: Restaurant,
    menuItemsCount: Int,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Logo
                ShimmerAsyncImage(
                    imageUrl = restaurant.logo ?: R.drawable.comidaaa,
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop,
                    error = painterResource(R.drawable.comidaaa)
                )
                
                Spacer(Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = if (restaurant.isOpen) Success.copy(alpha = 0.1f) else Error.copy(alpha = 0.1f)
                        ) {
                            Text(
                                text = if (restaurant.isOpen) "Abierto" else "Cerrado",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (restaurant.isOpen) Success else Error,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
            
            Spacer(Modifier.height(20.dp))
            
            // Description
            Text(
                text = "Descripción",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = restaurant.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextMedium
            )
            
            Spacer(Modifier.height(20.dp))
            
            // Info Grid
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = LightGray
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Row 1: Rating & Reviews
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InfoItem(
                            icon = Icons.Outlined.StarOutline,
                            label = "Calificación",
                            value = "${restaurant.rating}/5.0"
                        )
                        InfoItem(
                            icon = Icons.Outlined.ChatBubbleOutline,
                            label = "Reseñas",
                            value = "${restaurant.totalReviews}"
                        )
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Row 2: Prep time & Delivery
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InfoItem(
                            icon = Icons.Outlined.AccessTime,
                            label = "Tiempo de envío",
                            value = "${restaurant.minPreparationTime}-${restaurant.maxPreparationTime} min"
                        )
                        InfoItem(
                            icon = Icons.Outlined.DeliveryDining,
                            label = "Costo de envío",
                            value = if (restaurant.deliveryCost > 0) "S/${String.format("%.2f", restaurant.deliveryCost)}" else "Gratis"
                        )
                    }
                    
                    Spacer(Modifier.height(16.dp))
                    
                    // Row 3: Menu items & Address
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InfoItem(
                            icon = Icons.Outlined.Restaurant,
                            label = "Platos",
                            value = "$menuItemsCount disponibles"
                        )
                        InfoItem(
                            icon = Icons.Outlined.LocationOn,
                            label = "Dirección",
                            value = restaurant.address,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoItem(
    icon: ImageVector,
    label: String,
    value: String,
    maxLines: Int = 1
) {
    Column(modifier = Modifier.width(140.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TextMedium,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextMedium
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = TextDark,
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis
        )
    }
}
