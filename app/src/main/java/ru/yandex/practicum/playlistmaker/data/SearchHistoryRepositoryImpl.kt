package ru.yandex.practicum.playlistmaker.data

import ru.yandex.practicum.playlistmaker.data.preferences.SearchHistoryPreferences
import ru.yandex.practicum.playlistmaker.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl(
    private val historyPreferences: SearchHistoryPreferences
): SearchHistoryRepository {
    override fun addToHistory(word: String) {
        historyPreferences.addEntry(word)
    }

    override suspend fun getHistory(): List<String> {
        return historyPreferences.getEntries()
    }
}
