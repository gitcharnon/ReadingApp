package com.charnonproject.readingapp.state

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("app_state")

//key
private val KEY_CONSENT = booleanPreferencesKey("consent_ok")
private val KEY_THEME   = stringPreferencesKey("theme_mode")
private val KEY_TOKEN   = stringPreferencesKey("login_token")

class AppStateManager(private val ctx: Context) {

    //Consent
    val consentFlow: Flow<Boolean> = ctx.dataStore.data.map { it[KEY_CONSENT] ?: false }
    suspend fun setConsent(ok: Boolean) {
        ctx.dataStore.edit { it[KEY_CONSENT] = ok }
    }

    //Theme
    val themeFlow: Flow<String> = ctx.dataStore.data.map { it[KEY_THEME] ?: "system" }
    suspend fun setTheme(mode: String) {
        ctx.dataStore.edit { it[KEY_THEME] = mode }
    }

    //login
    val tokenFlow: Flow<String?> = ctx.dataStore.data.map { it[KEY_TOKEN] }
    suspend fun login(token: String) {
        ctx.dataStore.edit { it[KEY_TOKEN] = token }
    }
    suspend fun logout() {
        ctx.dataStore.edit { it.remove(KEY_TOKEN) }
    }
}