package com.refood.app.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.refood.app.domain.model.Order
import com.refood.app.domain.model.Restaurant
import com.refood.app.presentation.theme.*
import kotlinx.coroutines.launch

enum class ProfileTab(val title: String, val icon: ImageVector) {
    PROFILE("Perfil", Icons.Outlined.Person),
    ORDERS("Pedidos", Icons.Outlined.Receipt),
    FAVORITES("Favoritos", Icons.Outlined.FavoriteBorder),
    NOTIFICATIONS("Notificaciones", Icons.Outlined.Notifications)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileTabScreen(
    profileViewModel: ProfileViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel(),
    onEditProfile: (ProfileData) -> Unit = {},
    onLogout: () -> Unit = {},
    onRestaurantClick: (Restaurant) -> Unit = {},
    onOrderClick: (Order) -> Unit = {}
) {
    val profileState by profileViewModel.state.collectAsState()
    val pagerState = rememberPagerState(pageCount = { ProfileTab.entries.size })
    val coroutineScope = rememberCoroutineScope()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OffWhite)
    ) {
        // Header with user info
        ProfileHeader(
            profileState = profileState,
            onEditProfile = onEditProfile
        )
        
        // Tabs
        TabRow(
            selectedTabIndex = pagerState.currentPage,
            containerColor = White,
            contentColor = PrimaryRed,
            divider = { HorizontalDivider(color = DividerLight) }
        ) {
            ProfileTab.entries.forEachIndexed { index, tab ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = {
                        Text(
                            text = tab.title,
                            fontWeight = if (pagerState.currentPage == index) 
                                FontWeight.SemiBold else FontWeight.Normal,
                            fontSize = 14.sp
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = tab.title,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    selectedContentColor = PrimaryRed,
                    unselectedContentColor = TextMedium
                )
            }
        }
        
        // Content
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (ProfileTab.entries[page]) {
                ProfileTab.PROFILE -> ProfileContentTab(
                    profileState = profileState,
                    onLogout = {
                        profileViewModel.logout()
                        onLogout()
                    }
                )
                ProfileTab.ORDERS -> OrdersScreen(
                    onOrderClick = onOrderClick
                )
                ProfileTab.FAVORITES -> FavoritesScreen(
                    viewModel = favoritesViewModel,
                    onRestaurantClick = onRestaurantClick
                )
                ProfileTab.NOTIFICATIONS -> NotificationsScreen()
            }
        }
    }
}

@Composable
private fun ProfileHeader(
    profileState: ProfileState,
    onEditProfile: (ProfileData) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(PrimaryRed, Color(0xFFD32F2F))
                )
            )
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        when (profileState) {
            is ProfileState.Success -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(CircleShape)
                            .background(White.copy(alpha = 0.3f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(60.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = profileState.profile.name,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text(
                            text = profileState.profile.email,
                            fontSize = 14.sp,
                            color = White.copy(alpha = 0.9f)
                        )
                    }
                    
                    IconButton(
                        onClick = { onEditProfile(profileState.profile) },
                        modifier = Modifier
                            .size(40.dp)
                            .background(White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Editar",
                            tint = White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            is ProfileState.Loading -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(70.dp)
                            .clip(CircleShape)
                            .background(White.copy(alpha = 0.3f))
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Box(
                            modifier = Modifier
                                .width(150.dp)
                                .height(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(White.copy(alpha = 0.3f))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(120.dp)
                                .height(14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(White.copy(alpha = 0.2f))
                        )
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
private fun ProfileContentTab(
    profileState: ProfileState,
    onLogout: () -> Unit
) {
    when (profileState) {
        is ProfileState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = PrimaryRed)
            }
        }
        is ProfileState.Success -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OffWhite)
                    .padding(20.dp)
            ) {
                // Stats Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        Text(
                            text = "Has salvado",
                            fontSize = 16.sp,
                            color = TextMedium
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${profileState.profile.foodSavedKg}",
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryRed
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Kg",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Medium,
                                color = PrimaryRed,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text(
                            text = "de comida desperdiciada",
                            fontSize = 14.sp,
                            color = TextMedium
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Contact Info
                Text(
                    text = "Información de contacto",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                InfoCard(
                    icon = Icons.Outlined.Email,
                    label = "Correo electrónico",
                    value = profileState.profile.email
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                InfoCard(
                    icon = Icons.Outlined.Phone,
                    label = "Teléfono",
                    value = profileState.profile.phone
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                // Logout Button
                Button(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryRed.copy(alpha = 0.1f),
                        contentColor = PrimaryRed
                    )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ExitToApp,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Cerrar Sesión",
                        fontWeight = FontWeight.SemiBold
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        else -> {}
    }
}

@Composable
private fun InfoCard(
    icon: ImageVector,
    label: String,
    value: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(PrimaryRed.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryRed,
                    modifier = Modifier.size(18.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    color = TextLight
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = value,
                    fontSize = 14.sp,
                    color = TextDark,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
