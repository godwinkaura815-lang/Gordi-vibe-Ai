package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.Subject
import com.example.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.gordiDataStore by preferencesDataStore(name = "gordi_prefs")

class UserPreferencesStore(private val context: Context) {
    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val DEFAULT_LANGUAGE = stringPreferencesKey("default_language")
        val FAVORITE_SUBJECT = stringPreferencesKey("favorite_subject")
        val AUTO_PLAY_MOTION = booleanPreferencesKey("auto_play_motion")
        val QUESTIONS_ASKED = intPreferencesKey("questions_asked")
    }

    val preferences: Flow<UserPreferences> = context.gordiDataStore.data.map { prefs ->
        UserPreferences(
            displayName = prefs[Keys.DISPLAY_NAME] ?: "Gordi Creator",
            defaultLanguage = prefs[Keys.DEFAULT_LANGUAGE]
                ?.let { runCatching { AppLanguage.valueOf(it) }.getOrNull() }
                ?: AppLanguage.ENGLISH,
            favoriteSubject = prefs[Keys.FAVORITE_SUBJECT]
                ?.let { runCatching { Subject.valueOf(it) }.getOrNull() }
                ?: Subject.MATH,
            autoPlayMotion = prefs[Keys.AUTO_PLAY_MOTION] ?: true,
            questionsAskedCount = prefs[Keys.QUESTIONS_ASKED] ?: 0,
        )
    }

    suspend fun setDisplayName(name: String) {
        context.gordiDataStore.edit { it[Keys.DISPLAY_NAME] = name.trim().ifBlank { "Gordi Creator" } }
    }

    suspend fun setDefaultLanguage(language: AppLanguage) {
        context.gordiDataStore.edit { it[Keys.DEFAULT_LANGUAGE] = language.name }
    }

    suspend fun setFavoriteSubject(subject: Subject) {
        context.gordiDataStore.edit { it[Keys.FAVORITE_SUBJECT] = subject.name }
    }

    suspend fun setAutoPlayMotion(enabled: Boolean) {
        context.gordiDataStore.edit { it[Keys.AUTO_PLAY_MOTION] = enabled }
    }

    suspend fun incrementQuestionsAsked() {
        context.gordiDataStore.edit {
            val current = it[Keys.QUESTIONS_ASKED] ?: 0
            it[Keys.QUESTIONS_ASKED] = current + 1
        }
    }
}
