package com.example.projetmobile.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface StationDao {

    @Query("SELECT * FROM stations ORDER BY name ASC")
    fun observeAll(): Flow<List<StationEntity>>

    @Query("SELECT * FROM stations WHERE stationId = :id")
    fun observeById(id: Long): Flow<StationEntity?>

    // Upsert = INSERT si absent, UPDATE si déjà présent (disponible depuis Room 2.5)
    @Upsert
    suspend fun upsertAll(stations: List<StationEntity>)

    @Query("DELETE FROM stations")
    suspend fun deleteAll()
}
