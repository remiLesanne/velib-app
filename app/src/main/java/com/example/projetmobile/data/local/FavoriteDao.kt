package com.example.projetmobile.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    // Jointure SQL : retourne les StationEntity complètes dont l'ID est en favoris
    @Query("SELECT * FROM stations WHERE stationId IN (SELECT stationId FROM favorites) ORDER BY name ASC")
    fun observeFavoriteStations(): Flow<List<StationEntity>>

    @Query("SELECT stationId FROM favorites")
    fun observeFavoriteIds(): Flow<List<Long>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE stationId = :stationId)")
    fun isFavorite(stationId: Long): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(favorite: FavoriteEntity)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteEntity)
}
