package com.example.littlelemon

    import android.content.Context
    import androidx.datastore.preferences.core.*
    import androidx.datastore.preferences.preferencesDataStore
    import kotlinx.coroutines.flow.map
    import kotlinx.coroutines.flow.Flow
    import androidx.datastore.preferences.core.edit

    val Context.dataStore by preferencesDataStore("user_prefs")

    class UserPreferences(private val context: Context) {

        companion object {
            val USER_NAME = stringPreferencesKey("user_name")
            val IS_LOGGED = booleanPreferencesKey("is_logged")
        }

        val userNameFlow = context.dataStore.data.map { prefs ->
            prefs[USER_NAME] ?: ""
        }

        val isLoggedFlow = context.dataStore.data.map { prefs ->
            prefs[IS_LOGGED] ?: false
        }

        suspend fun saveUser(name: String) {
            context.dataStore.edit { prefs ->
                prefs[USER_NAME] = name
                prefs[IS_LOGGED] = true
            }
        }

        suspend fun logout() {
            context.dataStore.edit { prefs ->
                prefs.clear()
            }
        }
    }
}