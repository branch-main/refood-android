package com.refood.app.presentation.home

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.foundation.layout.offset
import androidx.hilt.navigation.compose.hiltViewModel
import com.refood.app.domain.model.Restaurant
import com.refood.app.presentation.profile.*
import com.refood.app.presentation.theme.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    homeViewModel: HomeViewModel = hiltViewModel(),
    profileViewModel: ProfileViewModel = hiltViewModel(),
    favoritesViewModel: FavoritesViewModel = hiltViewModel(),
    onRestaurantClick: (Restaurant) -> Unit = {},
    onSearchClick: () -> Unit = {},
    onCartClick: () -> Unit = {},
    onEditProfile: (ProfileData) -> Unit = {},
    onLogout: () -> Unit = {},
    onOrderClick: (com.refood.app.domain.model.Order) -> Unit = {},
    onTermsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {},
    cartItemCount: Int = 0
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedTab by remember { mutableIntStateOf(0) }
    val profileState by profileViewModel.state.collectAsState()
    
    // Drawer a la derecha con ModalNavigationDrawer no es posible directamente,
    // usamos DismissibleNavigationDrawer con layout invertido
    Box(modifier = Modifier.fillMaxSize()) {
        // Main content - cambio instantáneo
        when (selectedTab) {
            0 -> key("home") {
                HomeContent(
                    viewModel = homeViewModel,
                    onRestaurantClick = onRestaurantClick,
                    onSearchClick = onSearchClick,
                    onProfileClick = { scope.launch { drawerState.open() } },
                    onNotificationsClick = { selectedTab = 3 },
                    onTabSelected = { newTab ->
                        if (newTab == 1) onCartClick()
                        else selectedTab = newTab
                    },
                    selectedTab = selectedTab,
                    cartItemCount = cartItemCount
                )
            }
            2 -> key("favorites") {
                FavoritesTab(
                    favoritesViewModel = favoritesViewModel,
                    onRestaurantClick = onRestaurantClick,
                    onTabSelected = { newTab ->
                        if (newTab == 1) onCartClick()
                        else selectedTab = newTab
                    },
                    selectedTab = selectedTab,
                    cartItemCount = cartItemCount,
                    onProfileClick = { scope.launch { drawerState.open() } }
                )
            }
            3 -> key("profile") {
                ProfileTab(
                    profileViewModel = profileViewModel,
                    onEditProfile = onEditProfile,
                    onLogout = onLogout,
                    onRestaurantClick = onRestaurantClick,
                    onOrderClick = onOrderClick,
                    onTabSelected = { newTab ->
                        if (newTab == 1) onCartClick()
                        else selectedTab = newTab
                    },
                    selectedTab = selectedTab,
                    cartItemCount = cartItemCount,
                    onProfileClick = { scope.launch { drawerState.open() } }
                )
            }
        }
        
        // Right-side drawer overlay
        if (drawerState.isOpen || drawerState.isAnimationRunning) {
            // Scrim (fondo oscuro)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { scope.launch { drawerState.close() } }
            )
        }
        
        // Drawer desde la derecha (65% del ancho)
        val drawerWidth = LocalConfiguration.current.screenWidthDp.dp * 0.72f
        val offsetX by animateDpAsState(
            targetValue = if (drawerState.isOpen) 0.dp else drawerWidth,
            animationSpec = tween(300),
            label = "drawerOffset"
        )
        
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(drawerWidth)
                .offset(x = offsetX)
                .align(Alignment.CenterEnd)
        ) {
            ProfileDrawerContent(
                profileState = profileState,
                drawerWidth = drawerWidth,
                onEditProfile = {
                    scope.launch { drawerState.close() }
                    if (profileState is ProfileState.Success) {
                        onEditProfile((profileState as ProfileState.Success).profile)
                    }
                },
                onNavigateToOrders = {
                    scope.launch { drawerState.close() }
                    selectedTab = 3
                },
                onNavigateToFavorites = {
                    scope.launch { drawerState.close() }
                    selectedTab = 2
                },
                onNavigateToNotifications = {
                    scope.launch { drawerState.close() }
                    selectedTab = 3
                },
                onTermsClick = {
                    scope.launch { drawerState.close() }
                    onTermsClick()
                },
                onPrivacyClick = {
                    scope.launch { drawerState.close() }
                    onPrivacyClick()
                },
                onLogout = {
                    scope.launch { drawerState.close() }
                    profileViewModel.logout()
                    onLogout()
                },
                onClose = {
                    scope.launch { drawerState.close() }
                }
            )
        }
    }
}

@Composable
private fun ProfileDrawerContent(
    profileState: ProfileState,
    drawerWidth: Dp,
    onEditProfile: () -> Unit,
    onNavigateToOrders: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    onLogout: () -> Unit,
    onClose: () -> Unit
) {
    // Para modificar el ancho del drawer: cambiar el 0.65f en MainScreen (línea ~108)
    // drawerWidth = LocalConfiguration.current.screenWidthDp.dp * 0.65f
    
    // Color gris tipo text-gray-800 de Tailwind
    val textGray800 = Color(0xFF1F2937)
    val textGray500 = Color(0xFF6B7280)
    
    Surface(
        modifier = Modifier
            .fillMaxHeight()
            .width(drawerWidth),
        color = White,
        shadowElevation = 16.dp
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header con fondo rojo que cubre el status bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(PrimaryRed, Color(0xFFD32F2F))
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = null,
                            tint = White,
                            modifier = Modifier.size(54.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(14.dp))
                    
                    when (profileState) {
                        is ProfileState.Success -> {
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
                        else -> {
                            Box(
                                modifier = Modifier
                                    .width(130.dp)
                                    .height(20.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(White.copy(alpha = 0.3f))
                            )
                        }
                    }
                }
            }
            
            // Scrollable content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                
                // Menu items
                DrawerMenuItem(
                    icon = Icons.Outlined.Settings,
                    title = "Ajustes de cuenta",
                    tint = textGray800,
                    onClick = onEditProfile
                )
                
                DrawerMenuItem(
                    icon = Icons.Outlined.FavoriteBorder,
                    title = "Favoritos",
                    tint = textGray800,
                    onClick = onNavigateToFavorites
                )
                
                DrawerMenuItem(
                    icon = Icons.Outlined.Receipt,
                    title = "Últimas órdenes",
                    tint = textGray800,
                    onClick = onNavigateToOrders
                )
                
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    color = DividerLight
                )
                
                // Sección Soporte
                Text(
                    text = "SOPORTE",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textGray500,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
                
                DrawerMenuItem(
                icon = Icons.Outlined.HelpOutline,
                title = "Centro de Ayuda",
                tint = textGray800,
                onClick = { }
            )
            
            DrawerMenuItem(
                icon = Icons.Outlined.Mail,
                title = "Contáctanos",
                tint = textGray800,
                onClick = { }
            )
            
            DrawerMenuItem(
                icon = Icons.Outlined.QuestionAnswer,
                title = "Preguntas Frecuentes",
                tint = textGray800,
                onClick = { }
            )
            
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = DividerLight
            )
            
            // Sección Legal
            Text(
                text = "LEGAL",
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = textGray500,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
            )
            
            DrawerMenuItem(
                icon = Icons.Outlined.PrivacyTip,
                title = "Política de Privacidad",
                tint = textGray800,
                onClick = onPrivacyClick
            )
            
            DrawerMenuItem(
                icon = Icons.Outlined.Description,
                title = "Términos de Servicio",
                tint = textGray800,
                onClick = onTermsClick
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Logout button
            DrawerMenuItem(
                icon = Icons.Outlined.ExitToApp,
                title = "Cerrar sesión",
                tint = PrimaryRed,
                onClick = onLogout
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // App version and copyright
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 16.dp)
            ) {
                Text(
                    text = "ReFood v1.0.0",
                    fontSize = 11.sp,
                    color = textGray500
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "© 2025 ReFood. Todos los derechos reservados.",
                    fontSize = 10.sp,
                    color = textGray500
                )
            }
            }
        }
    }
}

@Composable
private fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    badge: String? = null,
    tint: Color = TextDark,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PrimaryRed,
            modifier = Modifier.size(18.dp)
        )
        
        Spacer(modifier = Modifier.width(14.dp))
        
        Text(
            text = title,
            fontSize = 13.sp,
            color = tint,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.weight(1f)
        )
        
        if (badge != null) {
            Surface(
                shape = CircleShape,
                color = PrimaryRed
            ) {
                Text(
                    text = badge,
                    fontSize = 10.sp,
                    color = White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}
