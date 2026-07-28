package com.warehub.wms.core.storage

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "wms_prefs")

@Singleton
class TokenDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    companion object {
        private val KEY_TOKEN    = stringPreferencesKey("auth_token")
        private val KEY_USER_ID  = stringPreferencesKey("user_id")
        private val KEY_USER_NAME = stringPreferencesKey("user_name")
        private val KEY_USER_EMAIL = stringPreferencesKey("user_email")
        private val KEY_USER_ROLE = stringPreferencesKey("user_role")
    }

    fun getToken(): Flow<String?> = context.dataStore.data.map { it[KEY_TOKEN] }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { it[KEY_TOKEN] = token }
    }

    fun getUserId(): Flow<String?> = context.dataStore.data.map { it[KEY_USER_ID] }
    fun getUserName(): Flow<String?> = context.dataStore.data.map { it[KEY_USER_NAME] }
    fun getUserEmail(): Flow<String?> = context.dataStore.data.map { it[KEY_USER_EMAIL] }
    fun getUserRole(): Flow<String?> = context.dataStore.data.map { it[KEY_USER_ROLE] }

    suspend fun saveUserInfo(id: Int, name: String, email: String, role: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_USER_ID]    = id.toString()
            prefs[KEY_USER_NAME]  = name
            prefs[KEY_USER_EMAIL] = email
            prefs[KEY_USER_ROLE]  = role
        }
    }

    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}
