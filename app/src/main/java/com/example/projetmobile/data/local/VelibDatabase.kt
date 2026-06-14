package com.example.projetmobile.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [StationEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class VelibDatabase : RoomDatabase() {
    abstract fun stationDao(): StationDao
    abstract fun favoriteDao(): FavoriteDao
}
