package com.refood.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.refood.app.domain.model.User
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
        private val USER_ID_KEY = intPreferencesKey("user_id")
        private val USER_FIRST_NAME_KEY = stringPreferencesKey("user_first_name")
        private val USER_LAST_NAME_KEY = stringPreferencesKey("user_last_name")
        private val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        private val USER_PHONE_KEY = stringPreferencesKey("user_phone")
        private val USER_IMAGE_KEY = stringPreferencesKey("user_image")
        private val USER_ROLE_KEY = stringPreferencesKey("user_role")
    }
    
    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[TOKEN_KEY] != null
    }
    
    val token: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[TOKEN_KEY]
    }
    
    val currentUser: Flow<User?> = context.dataStore.data.map { preferences ->
        val id = preferences[USER_ID_KEY]
        if (id != null) {
            User(
                id = id,
                firstName = preferences[USER_FIRST_NAME_KEY] ?: "",
                lastName = preferences[USER_LAST_NAME_KEY] ?: "",
                email = preferences[USER_EMAIL_KEY] ?: "",
                phone = preferences[USER_PHONE_KEY] ?: "",
                image = preferences[USER_IMAGE_KEY],
                role = preferences[USER_ROLE_KEY] ?: ""
            )
        } else {
            null
        }
    }
    
    suspend fun getToken(): String? {
        return context.dataStore.data.first()[TOKEN_KEY]
    }
    
    suspend fun saveSession(token: String, user: User) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
            preferences[USER_ID_KEY] = user.id
            preferences[USER_FIRST_NAME_KEY] = user.firstName
            preferences[USER_LAST_NAME_KEY] = user.lastName
            preferences[USER_EMAIL_KEY] = user.email
            preferences[USER_PHONE_KEY] = user.phone
            user.image?.let { preferences[USER_IMAGE_KEY] = it }
            preferences[USER_ROLE_KEY] = user.role
        }
    }
    
    suspend fun clearSession() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
