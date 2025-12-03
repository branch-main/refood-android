package com.refood.app.presentation.menuitem

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
import com.refood.app.domain.model.MenuChoice
import com.refood.app.domain.model.MenuItem
import com.refood.app.domain.model.MenuOption
import com.refood.app.presentation.components.ShimmerAsyncImage
import com.refood.app.presentation.components.ShimmerBox
import com.refood.app.presentation.theme.*

@Composable
fun MenuItemDetailScreenWithViewModel(
    menuItemId: Int,
    onBackClick: () -> Unit,
    onAddToCart: (MenuItem, Int, Map<Int, Set<Int>>, String) -> Unit = { _, _, _, _ -> },
    viewModel: MenuItemDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(menuItemId) {
        viewModel.loadMenuItem(menuItemId)
    }
    
    if (uiState.isLoading) {
        MenuItemDetailSkeleton()
        return
    }
    
    if (uiState.error != null || uiState.menuItem == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = uiState.error ?: "Error cargando producto",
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
    
    MenuItemDetailScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onToggleChoice = viewModel::toggleChoice,
        isChoiceSelected = viewModel::isChoiceSelected,
        onIncrementQuantity = viewModel::incrementQuantity,
        onDecrementQuantity = viewModel::decrementQuantity,
        onSpecialInstructionsChange = viewModel::updateSpecialInstructions,
        onAddToCart = {
            uiState.menuItem?.let { item ->
                onAddToCart(
                    item,
                    uiState.quantity,
                    uiState.selectedChoices,
                    uiState.specialInstructions
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuItemDetailScreen(
    uiState: MenuItemDetailUiState,
    onBackClick: () -> Unit,
    onToggleChoice: (MenuOption, MenuChoice) -> Unit,
    isChoiceSelected: (Int, Int) -> Boolean,
    onIncrementQuantity: () -> Unit,
    onDecrementQuantity: () -> Unit,
    onSpecialInstructionsChange: (String) -> Unit,
    onAddToCart: () -> Unit
) {
    val menuItem = uiState.menuItem ?: return
    
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(White),
            contentPadding = PaddingValues(bottom = 160.dp)
        ) {
            // Hero Image
            item {
                HeroImage(
                    imageUrl = menuItem.image,
                    onBackClick = onBackClick
                )
            }
            
            // Product Info
            item {
                ProductInfoSection(menuItem = menuItem)
            }
            
            // Options
            if (menuItem.options.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(8.dp))
                }
                
                items(menuItem.options) { option ->
                    OptionSection(
                        option = option,
                        selectedCount = uiState.selectedChoices[option.id]?.size ?: 0,
                        validationError = uiState.getValidationError(option),
                        isChoiceSelected = { choiceId -> isChoiceSelected(option.id, choiceId) },
                        onToggleChoice = { choice -> onToggleChoice(option, choice) }
                    )
                }
            }
            
            // Special Instructions
            item {
                SpecialInstructionsSection(
                    value = uiState.specialInstructions,
                    onValueChange = onSpecialInstructionsChange
                )
            }
        }
        
        // Bottom Bar
        BottomActionBar(
            quantity = uiState.quantity,
            totalPrice = uiState.totalPrice,
            canAddToCart = uiState.canAddToCart,
            onIncrementQuantity = onIncrementQuantity,
            onDecrementQuantity = onDecrementQuantity,
            onAddToCart = onAddToCart,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun HeroImage(
    imageUrl: String?,
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
    ) {
        ShimmerAsyncImage(
            imageUrl = imageUrl ?: R.drawable.comidaaa,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            error = painterResource(R.drawable.comidaaa)
        )
        
        // Gradient overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.5f),
                            Color.Transparent,
                            Color.Transparent
                        ),
                        startY = 0f,
                        endY = 300f
                    )
                )
        )
        
        // Top bar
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
                    .size(40.dp)
                    .background(White.copy(alpha = 0.95f), CircleShape)
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = TextDark,
                    modifier = Modifier.size(22.dp)
                )
            }
            
            IconButton(
                onClick = { /* Share */ },
                modifier = Modifier
                    .size(40.dp)
                    .background(White.copy(alpha = 0.95f), CircleShape)
            ) {
                Icon(
                    Icons.Default.Share,
                    contentDescription = "Compartir",
                    tint = TextDark,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        
        // Bottom curve
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(28.dp)
                .align(Alignment.BottomCenter)
                .background(
                    White,
                    RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                )
        )
    }
}

@Composable
private fun ProductInfoSection(menuItem: MenuItem) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White)
            .padding(horizontal = 20.dp)
    ) {
        // Discount badge
        if (menuItem.discountedPrice != null) {
            val discount = ((menuItem.price - menuItem.discountedPrice) / menuItem.price * 100).toInt()
            Surface(
                color = PrimaryRed.copy(alpha = 0.1f),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "-$discount%",
                    color = PrimaryRed,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
        }
        
        // Name
        Text(
            text = menuItem.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = TextDark,
            lineHeight = 30.sp
        )
        
        Spacer(Modifier.height(12.dp))
        
        // Price
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "S/${String.format("%.2f", menuItem.discountedPrice ?: menuItem.price)}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = if (menuItem.discountedPrice != null) PrimaryRed else TextDark
            )
            
            if (menuItem.discountedPrice != null) {
                Text(
                    text = "S/${String.format("%.2f", menuItem.price)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextLight,
                    textDecoration = TextDecoration.LineThrough
                )
            }
        }
        
        if (menuItem.description.isNotBlank()) {
            Spacer(Modifier.height(16.dp))
            
            Text(
                text = menuItem.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextMedium,
                lineHeight = 24.sp
            )
        }
        
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun OptionSection(
    option: MenuOption,
    selectedCount: Int,
    validationError: String?,
    isChoiceSelected: (Int) -> Boolean,
    onToggleChoice: (MenuChoice) -> Unit
) {
    var isExpanded by remember { mutableStateOf(true) }
    
    val isMulti = option.maxChoices > 1
    val isRequired = option.isRequired || option.minChoices > 0
    val minReached = selectedCount >= option.minChoices.coerceAtLeast(if (isRequired) 1 else 0)
    
    val arrowRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = tween(200),
        label = "arrow"
    )
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        // Header - clickable to expand/collapse
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { isExpanded = !isExpanded },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = option.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextDark,
                modifier = Modifier.weight(1f)
            )
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Status badge
                if (selectedCount > 0 && minReached) {
                    Surface(
                        color = Success.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (isMulti) "Seleccionado ($selectedCount/${option.maxChoices})" else "Seleccionado",
                            style = MaterialTheme.typography.labelSmall,
                            color = Success,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                } else if (isRequired && !minReached) {
                    Surface(
                        color = LightGray,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (isMulti) "Obligatorio ($selectedCount/${option.minChoices.coerceAtLeast(1)})" else "Obligatorio",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMedium,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
                
                // Arrow icon
                Surface(
                    shape = CircleShape,
                    color = LightGray
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = if (isExpanded) "Colapsar" else "Expandir",
                        tint = TextMedium,
                        modifier = Modifier
                            .padding(4.dp)
                            .size(20.dp)
                            .graphicsLayer { rotationZ = arrowRotation }
                    )
                }
            }
        }
        
        // Expandable content
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(
                animationSpec = tween(250),
                expandFrom = Alignment.Top
            ) + fadeIn(animationSpec = tween(200)),
            exit = shrinkVertically(
                animationSpec = tween(200),
                shrinkTowards = Alignment.Top
            ) + fadeOut(animationSpec = tween(150))
        ) {
            Column {
                Spacer(Modifier.height(4.dp))
                
                // Subtitle
                Text(
                    text = if (isMulti) "Selecciona hasta ${option.maxChoices} opciones" else "Selecciona una opción",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMedium
                )
                
                // Validation error
                AnimatedVisibility(
                    visible = validationError != null,
                    enter = fadeIn() + slideInVertically(),
                    exit = fadeOut() + slideOutVertically()
                ) {
                    Text(
                        text = validationError ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = Error,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                
                Spacer(Modifier.height(12.dp))
                
                // Choices
                option.choices.forEachIndexed { index, choice ->
                    if (index > 0) {
                        HorizontalDivider(
                            color = LightGray,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                    
                    ChoiceItem(
                        choice = choice,
                        isSelected = isChoiceSelected(choice.id),
                        isSingleSelection = option.maxChoices == 1,
                        onClick = { if (choice.isAvailable) onToggleChoice(choice) }
                    )
                }
            }
        }
        
        Spacer(Modifier.height(8.dp))
        
        HorizontalDivider(color = LightGray)
    }
}

@Composable
private fun ChoiceItem(
    choice: MenuChoice,
    isSelected: Boolean,
    isSingleSelection: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isAvailable = choice.isAvailable
    
    val borderColor by animateColorAsState(
        targetValue = when {
            !isAvailable -> MediumGray.copy(alpha = 0.5f)
            isSelected -> PrimaryRed
            else -> MediumGray
        },
        animationSpec = tween(200),
        label = "border"
    )
    
    val backgroundColor by animateColorAsState(
        targetValue = when {
            !isAvailable -> LightGray.copy(alpha = 0.5f)
            isSelected -> PrimaryRed.copy(alpha = 0.08f)
            else -> Color.Transparent
        },
        animationSpec = tween(200),
        label = "background"
    )
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(backgroundColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = isAvailable,
                onClick = onClick
            )
            .padding(vertical = 12.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            // Selection indicator
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(if (isSingleSelection) CircleShape else RoundedCornerShape(6.dp))
                    .border(
                        width = if (isSelected && isAvailable) 0.dp else 2.dp,
                        color = borderColor,
                        shape = if (isSingleSelection) CircleShape else RoundedCornerShape(6.dp)
                    )
                    .background(
                        when {
                            !isAvailable -> MediumGray.copy(alpha = 0.3f)
                            isSelected -> PrimaryRed
                            else -> Color.Transparent
                        },
                        if (isSingleSelection) CircleShape else RoundedCornerShape(6.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected && isAvailable) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
            
            Spacer(Modifier.width(14.dp))
            
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = choice.name,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (isSelected && isAvailable) FontWeight.Medium else FontWeight.Normal,
                        color = if (isAvailable) TextDark else TextLight,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textDecoration = if (!isAvailable) TextDecoration.LineThrough else TextDecoration.None
                    )
                    
                    if (!isAvailable) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = TextLight.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "Agotado",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMedium,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }
        
        if (choice.price > 0) {
            Text(
                text = "+S/${String.format("%.2f", choice.price)}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = when {
                    !isAvailable -> TextLight
                    isSelected -> PrimaryRed
                    else -> TextMedium
                },
                textDecoration = if (!isAvailable) TextDecoration.LineThrough else TextDecoration.None
            )
        }
    }
}

@Composable
private fun SpecialInstructionsSection(
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Notas especiales",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = TextDark
        )
        
        Spacer(Modifier.height(4.dp))
        
        Text(
            text = "Alergias, preferencias o indicaciones adicionales",
            style = MaterialTheme.typography.bodySmall,
            color = TextMedium
        )
        
        Spacer(Modifier.height(12.dp))
        
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = "Ej: Sin cebolla, extra salsa...",
                    color = TextLight
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryRed,
                unfocusedBorderColor = MediumGray,
                cursorColor = PrimaryRed,
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp),
            minLines = 2,
            maxLines = 4
        )
    }
}

@Composable
private fun BottomActionBar(
    quantity: Int,
    totalPrice: Double,
    canAddToCart: Boolean,
    onIncrementQuantity: () -> Unit,
    onDecrementQuantity: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val priceText = remember(totalPrice) { "S/${"%.2f".format(totalPrice)}" }
    val productText = remember(quantity) { 
        if (quantity == 1) "1 producto" else "$quantity productos" 
    }
    
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = White,
        shadowElevation = 16.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Row 1: Product count and price
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = productText,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = TextDark
                )
                Text(
                    text = priceText,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            }
            
            Spacer(Modifier.height(12.dp))
            
            // Row 2: Quantity selector and Add button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Quantity selector - rounded full, grey background
                Surface(
                    shape = RoundedCornerShape(50),
                    color = LightGray
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                    ) {
                        // Minus button
                        Surface(
                            onClick = { if (quantity > 1) onDecrementQuantity() },
                            shape = CircleShape,
                            color = if (quantity > 1) White else Color.Transparent,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text(
                                    text = "−",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (quantity > 1) TextDark else TextLight
                                )
                            }
                        }
                        
                        // Quantity text
                        Text(
                            text = quantity.toString(),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = TextDark,
                            modifier = Modifier.widthIn(min = 32.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        
                        // Plus button
                        Surface(
                            onClick = { if (quantity < 99) onIncrementQuantity() },
                            shape = CircleShape,
                            color = White,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Text(
                                    text = "+",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = TextDark
                                )
                            }
                        }
                    }
                }
                
                // Add button - fills remaining space, rounded full, primary color
                Button(
                    onClick = onAddToCart,
                    enabled = canAddToCart,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryRed,
                        disabledContainerColor = MediumGray
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp,
                        pressedElevation = 0.dp,
                        disabledElevation = 0.dp
                    )
                ) {
                    Text(
                        text = "Agregar",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = White
                    )
                }
            }
        }
    }
}

@Composable
fun MenuItemDetailSkeleton() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
    ) {
        // Hero image skeleton
        ShimmerBox(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp),
            cornerRadius = 0.dp
        )
        
        // Content
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Badge
            ShimmerBox(
                modifier = Modifier
                    .width(50.dp)
                    .height(24.dp),
                cornerRadius = 6.dp
            )
            
            Spacer(Modifier.height(12.dp))
            
            // Title
            ShimmerBox(
                modifier = Modifier
                    .width(220.dp)
                    .height(28.dp),
                cornerRadius = 6.dp
            )
            
            Spacer(Modifier.height(12.dp))
            
            // Price
            ShimmerBox(
                modifier = Modifier
                    .width(100.dp)
                    .height(32.dp),
                cornerRadius = 6.dp
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Description
            ShimmerBox(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                cornerRadius = 8.dp
            )
            
            Spacer(Modifier.height(24.dp))
            
            // Options
            repeat(2) {
                ShimmerBox(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    cornerRadius = 16.dp
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}
