package ru.yandex.practicum.playlistmaker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.yandex.practicum.playlistmaker.data.database.dao.PlaylistsDao
import ru.yandex.practicum.playlistmaker.data.database.dao.TracksDao
import ru.yandex.practicum.playlistmaker.data.database.entity.PlaylistEntity
import ru.yandex.practicum.playlistmaker.data.database.entity.TrackEntity

@Database(
    entities = [
        PlaylistEntity::class,
        TrackEntity::class
    ], version = 1, exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun trackDao(): TracksDao

    abstract fun playlistDao(): PlaylistsDao
}
