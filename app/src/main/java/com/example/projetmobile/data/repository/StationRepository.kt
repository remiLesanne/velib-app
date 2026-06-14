package com.example.projetmobile.data.repository

import com.example.projetmobile.domain.model.Station
import kotlinx.coroutines.flow.Flow

interface StationRepository {

    /** Toutes les stations — depuis Room, mise à jour en continu. */
    fun observeStations(): Flow<List<Station>>

    /** Une station par ID. */
    fun observeStation(id: Long): Flow<Station?>

    /** Stations marquées en favori, avec leur dernier statut connu (offline). */
    fun observeFavoriteStations(): Flow<List<Station>>

    /** Indique si une station est en favori. */
    fun isFavorite(stationId: Long): Flow<Boolean>

    /**
     * Récupère info + statut depuis l'API et écrit dans Room.
     * Retourne [Result.failure] si le réseau est indisponible — Room continue
     * d'émettre les données existantes (comportement offline transparent).
     */
    suspend fun refresh(): Result<Unit>

    suspend fun addFavorite(stationId: Long)

    suspend fun removeFavorite(stationId: Long)
}
