package com.refood.app.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.domain.model.Order
import com.refood.app.domain.model.Restaurant
import com.refood.app.presentation.profile.*
import com.refood.app.presentation.theme.*
import kotlinx.coroutines.launch

enum class ProfileSection(val title: String, val icon: ImageVector) {
    INFO("Mi Perfil", Icons.Outlined.Person),
    ORDERS("Pedidos", Icons.Outlined.Receipt),
    NOTIFICATIONS("Avisos", Icons.Outlined.Notifications)
}

@Composable
fun ProfileTab(
    profileViewModel: ProfileViewModel,
    onEditProfile: (ProfileData) -> Unit,
    onLogout: () -> Unit,
    onRestaurantClick: (Restaurant) -> Unit,
    onOrderClick: (com.refood.app.domain.model.Order) -> Unit = {},
    onTabSelected: (Int) -> Unit,
    selectedTab: Int,
    cartItemCount: Int,
    onProfileClick: () -> Unit
) {
    val profileState by profileViewModel.state.collectAsState()
    val pagerState = rememberPagerState(pageCount = { ProfileSection.entries.size })
    val coroutineScope = rememberCoroutineScope()
    
    Scaffold(
        containerColor = OffWhite,
        topBar = {
            ProfileTabHeader(
                profileState = profileState,
                onEditProfile = onEditProfile,
                onProfileClick = onProfileClick
            )
        },
        bottomBar = {
            BottomNavigation(
                selectedTab = selectedTab,
                onTabSelected = onTabSelected,
                cartBadgeCount = cartItemCount
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Section tabs
            TabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = White,
                contentColor = PrimaryRed,
                divider = { HorizontalDivider(color = DividerLight) }
            ) {
                ProfileSection.entries.forEachIndexed { index, section ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        text = {
                            Text(
                                text = section.title,
                                fontWeight = if (pagerState.currentPage == index)
                                    FontWeight.SemiBold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = section.icon,
                                contentDescription = section.title,
                                modifier = Modifier.size(18.dp)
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
                when (ProfileSection.entries[page]) {
                    ProfileSection.INFO -> ProfileInfoContent(
                        profileState = profileState,
                        onLogout = {
                            profileViewModel.logout()
                            onLogout()
                        }
                    )
                    ProfileSection.ORDERS -> OrdersScreen(
                        onOrderClick = onOrderClick
                    )
                    ProfileSection.NOTIFICATIONS -> NotificationsScreen()
                }
            }
        }
    }
}

@Composable
private fun ProfileTabHeader(
    profileState: ProfileState,
    onEditProfile: (ProfileData) -> Unit,
    onProfileClick: () -> Unit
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
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(White.copy(alpha = 0.25f))
                            .clickable { onProfileClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = profileState.profile.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = White
                        )
                        
                        Spacer(modifier = Modifier.height(2.dp))
                        
                        Text(
                            text = profileState.profile.email,
                            fontSize = 13.sp,
                            color = White.copy(alpha = 0.9f)
                        )
                    }
                    
                    IconButton(
                        onClick = { onEditProfile(profileState.profile) },
                        modifier = Modifier
                            .size(38.dp)
                            .background(White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Editar",
                            tint = White,
                            modifier = Modifier.size(18.dp)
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
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(White.copy(alpha = 0.25f))
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Box(
                            modifier = Modifier
                                .width(120.dp)
                                .height(18.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(White.copy(alpha = 0.3f))
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(150.dp)
                                .height(12.dp)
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
private fun ProfileInfoContent(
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
                // Contact Info Section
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
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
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
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Cerrar Sesión",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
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
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PrimaryRed.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryRed,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(14.dp))
            
            Column {
                Text(
                    text = label,
                    fontSize = 11.sp,
                    color = TextLight
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = value,
                    fontSize = 15.sp,
                    color = TextDark,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
