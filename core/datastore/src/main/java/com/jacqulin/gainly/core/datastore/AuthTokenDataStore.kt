package com.jacqulin.gainly.core.datastore

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.jacqulin.gainly.core.datastore.model.TokenKeys
import com.jacqulin.gainly.core.model.AuthData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AuthTokenDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    suspend fun saveTokens(authData: AuthData) {
        try {
            dataStore.edit { preferences ->
                preferences[TokenKeys.ACCESS_TOKEN] = authData.accessToken
                preferences[TokenKeys.REFRESH_TOKEN] = authData.refreshToken
            }
            Log.d("TokenDataStore", "Tokens saved successfully")
        } catch (e: Exception) {
            Log.e("TokenDataStore", "Error saving tokens: ${e.message}", e)
        }
    }

    val accessTokenFlow: Flow<String?> = dataStore.data
        .map { preferences ->
            preferences[TokenKeys.ACCESS_TOKEN]
        }

    val refreshTokenFlow: Flow<String?> = dataStore.data
        .map { preferences ->
            preferences[TokenKeys.REFRESH_TOKEN]
        }

    suspend fun clearTokens() {
        try {
            dataStore.edit { preferences ->
                preferences.clear()
            }
            Log.d("TokenDataStore", "Tokens cleared successfully")
        } catch (e: Exception) {
            Log.e("TokenDataStore", "Error clearing tokens: ${e.message}", e)
        }
    }
}
