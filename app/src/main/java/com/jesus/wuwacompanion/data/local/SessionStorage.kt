package com.jesus.wuwacompanion.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "session")

/** Sesión guardada en disco: token JWT y datos básicos del usuario. */
data class StoredSession(
    val token: String,
    val userId: String,
    val username: String,
    val email: String,
)

/**
 * Persiste la sesión con DataStore. También guarda una copia del token en memoria
 * para que [com.jesus.wuwacompanion.data.remote.AuthInterceptor] lo lea sin bloquear.
 */
class SessionStorage(private val context: Context) {

    @Volatile
    var cachedToken: String? = null
        private set

    val session: Flow<StoredSession?> = context.sessionDataStore.data.map { prefs ->
        val token = prefs[KEY_TOKEN]
        cachedToken = token
        if (token == null) {
            null
        } else {
            StoredSession(
                token = token,
                userId = prefs[KEY_USER_ID].orEmpty(),
                username = prefs[KEY_USERNAME].orEmpty(),
                email = prefs[KEY_EMAIL].orEmpty(),
            )
        }
    }

    suspend fun current(): StoredSession? = session.first()

    suspend fun save(session: StoredSession) {
        context.sessionDataStore.edit { prefs ->
            prefs[KEY_TOKEN] = session.token
            prefs[KEY_USER_ID] = session.userId
            prefs[KEY_USERNAME] = session.username
            prefs[KEY_EMAIL] = session.email
        }
        cachedToken = session.token
    }

    suspend fun clear() {
        context.sessionDataStore.edit { it.clear() }
        cachedToken = null
    }

    private companion object {
        val KEY_TOKEN = stringPreferencesKey("token")
        val KEY_USER_ID = stringPreferencesKey("user_id")
        val KEY_USERNAME = stringPreferencesKey("username")
        val KEY_EMAIL = stringPreferencesKey("email")
    }
}
