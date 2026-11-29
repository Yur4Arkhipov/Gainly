package com.jacqulin.gainly.core.datastore

import android.util.Log
import androidx.datastore.core.DataStore
import com.jacqulin.gainly.core.datastore.model.AuthTokens
import com.jacqulin.gainly.core.datastore.model.toAuthData
import com.jacqulin.gainly.core.model.AuthData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AuthTokensDataStore @Inject constructor(
    private val dataStore: DataStore<AuthTokens>
) {

    val authTokensFlow: Flow<AuthData> = dataStore.data
        .map { it.toAuthData() }

    suspend fun saveAuthTokens(authData: AuthData) {
        dataStore.updateData {
           AuthTokens(authData.accessToken, authData.refreshToken)
        }
        Log.d("TokenDataStore", "Tokens saved successfully")
    }


    suspend fun clearAuthTokens() {
        dataStore.updateData {
            AuthTokens("", "")
        }
        Log.d("TokenDataStore", "Tokens cleared successfully")
    }
}
