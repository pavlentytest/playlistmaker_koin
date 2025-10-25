package ru.yandex.practicum.playlistmaker.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.math.min


class SearchHistoryPreferences(
    private val dataStore: DataStore<Preferences>,
    private val coroutineScope: CoroutineScope = CoroutineScope(CoroutineName("search-history-preferences") + SupervisorJob())
) {
    fun addEntry(word: String) {
        // Won't asdd empty strings
        if (word.isEmpty()) {
            return
        }

        coroutineScope.launch {
            dataStore.updateData { preferences ->
                val historyString = preferences[preferencesKey].orEmpty()
                val history = if (historyString.isNotEmpty()) {
                    historyString.split(SEPARATOR).toMutableList()
                } else {
                    mutableListOf()
                }

                // Remove duplicate if it exists
                history.remove(word)
                
                // Add the word to the beginning
                history.add(0, word)

                val subList = history.subList(0, min(history.size, MAX_ENTRIES))
                val updatedString = subList.joinToString(SEPARATOR)

                preferences.toMutablePreferences().apply {
                    this[preferencesKey] = updatedString
                }
            }
        }
    }

    suspend fun getEntries(): List<String> {
        return dataStore.data.map { preferences ->
            val historyString = preferences[preferencesKey].orEmpty()
            if (historyString.isNotEmpty()) {
                historyString.split(SEPARATOR)
            } else {
                emptyList()
            }
        }.first()
    }

    companion object {
        private const val MAX_ENTRIES = 10
        private const val SEPARATOR = ","
        private val preferencesKey = stringPreferencesKey("search_history")
    }
}
