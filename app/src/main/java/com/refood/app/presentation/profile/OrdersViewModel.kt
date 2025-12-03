package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.Order
import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrdersViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val authRepository: AuthRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow<OrdersState>(OrdersState.Loading)
    val state: StateFlow<OrdersState> = _state.asStateFlow()
    
    init {
        loadOrders()
    }
    
    fun loadOrders() {
        viewModelScope.launch {
            _state.value = OrdersState.Loading
            
            val user = authRepository.currentUser.first()
            if (user == null) {
                _state.value = OrdersState.Error("Usuario no autenticado")
                return@launch
            }
            
            orderRepository.getOrders(user.id)
                .onSuccess { orders ->
                    _state.value = OrdersState.Success(orders.sortedByDescending { it.createdAt })
                }
                .onFailure { error ->
                    _state.value = OrdersState.Error(error.message ?: "Error al cargar pedidos")
                }
        }
    }
}

sealed class OrdersState {
    object Loading : OrdersState()
    data class Success(val orders: List<Order>) : OrdersState()
    data class Error(val message: String) : OrdersState()
}
