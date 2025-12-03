package com.refood.app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.refood.app.domain.model.Notification
import com.refood.app.domain.repository.NotificationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotificationsViewModel @Inject constructor(
    private val notificationRepository: NotificationRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow<NotificationsState>(NotificationsState.Loading)
    val state: StateFlow<NotificationsState> = _state.asStateFlow()
    
    init {
        loadNotifications()
    }
    
    fun loadNotifications() {
        viewModelScope.launch {
            _state.value = NotificationsState.Loading
            
            notificationRepository.getNotifications()
                .onSuccess { notifications ->
                    _state.value = NotificationsState.Success(notifications.sortedByDescending { it.createdAt })
                }
                .onFailure { error ->
                    _state.value = NotificationsState.Error(error.message ?: "Error al cargar notificaciones")
                }
        }
    }
    
    fun markAsRead(id: Int) {
        viewModelScope.launch {
            notificationRepository.markAsRead(id)
                .onSuccess { updatedNotification ->
                    val currentState = _state.value
                    if (currentState is NotificationsState.Success) {
                        val updatedList = currentState.notifications.map { 
                            if (it.id == id) updatedNotification else it 
                        }
                        _state.value = NotificationsState.Success(updatedList)
                    }
                }
        }
    }
    
    fun markAllAsRead() {
        viewModelScope.launch {
            notificationRepository.markAllAsRead()
                .onSuccess {
                    val currentState = _state.value
                    if (currentState is NotificationsState.Success) {
                        val updatedList = currentState.notifications.map { it.copy(isRead = true) }
                        _state.value = NotificationsState.Success(updatedList)
                    }
                }
        }
    }
}

sealed class NotificationsState {
    object Loading : NotificationsState()
    data class Success(val notifications: List<Notification>) : NotificationsState()
    data class Error(val message: String) : NotificationsState()
}
