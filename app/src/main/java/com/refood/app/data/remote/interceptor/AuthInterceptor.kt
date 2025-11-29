package com.refood.app.data.remote.interceptor

import com.refood.app.data.local.SessionManager
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

object AuthEvent {
    private val _unauthorizedEvent = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val unauthorizedEvent: SharedFlow<Unit> = _unauthorizedEvent.asSharedFlow()
    
    fun emitUnauthorized() {
        _unauthorizedEvent.tryEmit(Unit)
    }
}

@Singleton
class AuthInterceptor @Inject constructor(
    private val sessionManager: SessionManager
) : Interceptor {
    
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        
        // Skip auth header for login and register endpoints
        val path = originalRequest.url.encodedPath
        if (path.contains("auth/login") || path.contains("auth/register")) {
            return chain.proceed(originalRequest)
        }
        
        val token = runBlocking { sessionManager.getToken() }
        
        val response = if (token != null) {
            val newRequest = originalRequest.newBuilder()
                .header("Authorization", "Token $token")
                .build()
            chain.proceed(newRequest)
        } else {
            chain.proceed(originalRequest)
        }
        
        if (response.code == 401) {
            runBlocking { sessionManager.clearSession() }
            AuthEvent.emitUnauthorized()
        }
        
        return response
    }
}
