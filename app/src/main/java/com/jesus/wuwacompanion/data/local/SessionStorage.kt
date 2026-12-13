package com.jesus.wuwacompanion.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "session")

/** Sesión: token JWT y datos básicos del usuario. */
data class StoredSession(
    val token: String,
    val userId: String,
    val username: String,
    val email: String,
)

/**
 * Guarda la sesión.
 * - Con "Recordar sesión" activado, en DataStore: sobrevive a cerrar la app.
 * - Desactivado, solo en memoria: al cerrar la app hay que volver a iniciar sesión.
 * También mantiene una copia del token para que
 * [com.jesus.wuwacompanion.data.remote.AuthInterceptor] lo lea sin bloquear.
 */
class SessionStorage(private val context: Context) {

    @Volatile
    var cachedToken: String? = null
        private set

    private val memorySession = MutableStateFlow<StoredSession?>(null)

    private val diskSession: Flow<StoredSession?> = context.sessionDataStore.data.map { prefs ->
        prefs[KEY_TOKEN]?.let { token ->
            StoredSession(
                token = token,
                userId = prefs[KEY_USER_ID].orEmpty(),
                username = prefs[KEY_USERNAME].orEmpty(),
                email = prefs[KEY_EMAIL].orEmpty(),
            )
        }
    }

    /** Sesión activa: la de memoria tiene prioridad sobre la guardada en disco. */
    val session: Flow<StoredSession?> = combine(memorySession, diskSession) { memory, disk ->
        (memory ?: disk).also { cachedToken = it?.token }
    }

    /** Última elección del usuario en la casilla "Recordar sesión" (por defecto, sí). */
    val rememberMe: Flow<Boolean> = context.sessionDataStore.data.map { it[KEY_REMEMBER_ME] ?: true }

    suspend fun current(): StoredSession? = session.first()

    suspend fun save(session: StoredSession, remember: Boolean = true) {
        cachedToken = session.token
        // Sin "recordar", la copia en memoria se activa antes de borrar el disco para que
        // la sesión nunca aparezca vacía entre medias.
        if (!remember) memorySession.value = session
        context.sessionDataStore.edit { prefs ->
            prefs[KEY_REMEMBER_ME] = remember
            if (remember) {
                prefs[KEY_TOKEN] = session.token
                prefs[KEY_USER_ID] = session.userId
                prefs[KEY_USERNAME] = session.username
                prefs[KEY_EMAIL] = session.email
            } else {
                clearSession(prefs)
            }
        }
        if (remember) memorySession.value = null
    }

    suspend fun clear() {
        memorySession.value = null
        cachedToken = null
        context.sessionDataStore.edit { clearSession(it) }
    }

    private fun clearSession(prefs: androidx.datastore.preferences.core.MutablePreferences) {
        prefs.remove(KEY_TOKEN)
        prefs.remove(KEY_USER_ID)
        prefs.remove(KEY_USERNAME)
        prefs.remove(KEY_EMAIL)
    }

    private companion object {
        val KEY_TOKEN = stringPreferencesKey("token")
        val KEY_USER_ID = stringPreferencesKey("user_id")
        val KEY_USERNAME = stringPreferencesKey("username")
        val KEY_EMAIL = stringPreferencesKey("email")
        val KEY_REMEMBER_ME = booleanPreferencesKey("remember_me")
    }
}
