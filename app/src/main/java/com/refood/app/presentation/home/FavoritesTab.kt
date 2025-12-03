package com.refood.app.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.domain.model.Restaurant
import com.refood.app.presentation.profile.FavoritesScreen
import com.refood.app.presentation.profile.FavoritesViewModel
import com.refood.app.presentation.theme.*

@Composable
fun FavoritesTab(
    favoritesViewModel: FavoritesViewModel,
    onRestaurantClick: (Restaurant) -> Unit,
    onTabSelected: (Int) -> Unit,
    selectedTab: Int,
    cartItemCount: Int,
    onProfileClick: () -> Unit
) {
    Scaffold(
        containerColor = OffWhite,
        topBar = {
            Surface(
                color = White,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Favoritos",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(PrimaryRed)
                            .clickable { onProfileClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Perfil",
                            tint = White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        },
        bottomBar = {
            BottomNavigation(
                selectedTab = selectedTab,
                onTabSelected = onTabSelected,
                cartBadgeCount = cartItemCount
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            FavoritesScreen(
                viewModel = favoritesViewModel,
                onRestaurantClick = onRestaurantClick
            )
        }
    }
}

@Composable
fun BottomNavigation(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    cartBadgeCount: Int = 0
) {
    Surface(
        color = White,
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(80.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home
            NavItem(
                selected = selectedTab == 0,
                onClick = { 
                    android.util.Log.d("NAV_DEBUG", "Click Home - BEFORE onTabSelected")
                    onTabSelected(0)
                    android.util.Log.d("NAV_DEBUG", "Click Home - AFTER onTabSelected")
                },
                icon = if (selectedTab == 0) Icons.Filled.Home else Icons.Outlined.Home,
                label = "Inicio"
            )
            // Cart
            NavItem(
                selected = selectedTab == 1,
                onClick = { 
                    android.util.Log.d("NAV_DEBUG", "Click Cart - BEFORE onTabSelected")
                    onTabSelected(1)
                    android.util.Log.d("NAV_DEBUG", "Click Cart - AFTER onTabSelected")
                },
                icon = if (selectedTab == 1) Icons.Filled.ShoppingCart else Icons.Outlined.ShoppingCart,
                label = "Carrito",
                badgeCount = cartBadgeCount
            )
            // Favorites
            NavItem(
                selected = selectedTab == 2,
                onClick = { 
                    android.util.Log.d("NAV_DEBUG", "Click Favorites - BEFORE onTabSelected")
                    onTabSelected(2)
                    android.util.Log.d("NAV_DEBUG", "Click Favorites - AFTER onTabSelected")
                },
                icon = if (selectedTab == 2) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                label = "Favoritos"
            )
            // Profile
            NavItem(
                selected = selectedTab == 3,
                onClick = { 
                    android.util.Log.d("NAV_DEBUG", "Click Profile - BEFORE onTabSelected")
                    onTabSelected(3)
                    android.util.Log.d("NAV_DEBUG", "Click Profile - AFTER onTabSelected")
                },
                icon = if (selectedTab == 3) Icons.Filled.Person else Icons.Outlined.Person,
                label = "Perfil"
            )
        }
    }
}

@Composable
private fun NavItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    label: String,
    badgeCount: Int = 0
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) PrimaryRed else TextMedium,
                modifier = Modifier.size(24.dp)
            )
            if (badgeCount > 0) {
                Badge(
                    containerColor = PrimaryRed,
                    modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-4).dp)
                ) {
                    Text(badgeCount.toString(), color = White, fontSize = 10.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
            color = if (selected) PrimaryRed else TextMedium
        )
    }
}
