package com.alixmontesinos.zero.data.datastore


import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DS_NAME = "settings"
private val Context.dataStore by preferencesDataStore(DS_NAME)

class ThemePreferences(private val context: Context) {
    private val KEY_DARK = booleanPreferencesKey("is_dark")

    val isDarkFlow: Flow<Boolean> =
        context.dataStore.data.map { it[KEY_DARK] ?: false }

    suspend fun setDark(isDark: Boolean) {
        context.dataStore.edit { it[KEY_DARK] = isDark }
    }
}
