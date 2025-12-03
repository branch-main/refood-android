package com.refood.app.presentation.profile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.refood.app.domain.model.Order
import com.refood.app.domain.repository.OrderRepository
import com.refood.app.presentation.theme.PrimaryRed
import com.refood.app.presentation.theme.ReFoodTheme
import com.refood.app.presentation.theme.TextMedium
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class OrderDetailActivity : ComponentActivity() {
    
    @Inject
    lateinit var orderRepository: OrderRepository
    
    companion object {
        const val EXTRA_ORDER_ID = "order_id"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val orderId = intent.getStringExtra(EXTRA_ORDER_ID)
        
        setContent {
            ReFoodTheme {
                if (orderId == null) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Pedido no encontrado",
                            color = TextMedium
                        )
                    }
                    return@ReFoodTheme
                }
                
                var order by remember { mutableStateOf<Order?>(null) }
                var isLoading by remember { mutableStateOf(true) }
                var error by remember { mutableStateOf<String?>(null) }
                val scope = rememberCoroutineScope()
                
                LaunchedEffect(orderId) {
                    orderRepository.getOrder(orderId)
                        .onSuccess { 
                            order = it
                            isLoading = false
                        }
                        .onFailure { 
                            error = it.message
                            isLoading = false
                        }
                }
                
                when {
                    isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = PrimaryRed)
                        }
                    }
                    error != null -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = error ?: "Error al cargar el pedido",
                                color = TextMedium
                            )
                        }
                    }
                    order != null -> {
                        OrderDetailScreen(
                            order = order!!,
                            onBack = { finish() },
                            onCancelOrder = { orderId ->
                                scope.launch {
                                    orderRepository.cancelOrder(orderId, "Cancelado por el usuario")
                                        .onSuccess {
                                            order = it
                                        }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
