package com.charnonproject.readingapp.util

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("readingapp")
private val KEY_CONSENT = booleanPreferencesKey("consent_ok")

class Prefs(private val context: Context) {
    val consentOk = context.dataStore.data.map { it[KEY_CONSENT] ?: false }
    suspend fun setConsent(ok: Boolean) {
        context.dataStore.edit { it[KEY_CONSENT] = ok }
    }
}