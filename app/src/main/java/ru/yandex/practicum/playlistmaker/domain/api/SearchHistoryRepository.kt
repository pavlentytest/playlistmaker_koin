package ru.yandex.practicum.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow

interface SearchHistoryRepository {
    fun addToHistory(word: String)

    suspend fun getHistory(): List<String>
}
