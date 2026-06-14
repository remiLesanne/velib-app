package com.example.projetmobile.data.repository

import com.example.projetmobile.data.local.FavoriteDao
import com.example.projetmobile.data.local.FavoriteEntity
import com.example.projetmobile.data.local.StationDao
import com.example.projetmobile.data.mapper.toDomain
import com.example.projetmobile.data.mapper.toEntity
import com.example.projetmobile.data.remote.GbfsApi
import com.example.projetmobile.domain.model.Station
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StationRepositoryImpl @Inject constructor(
    private val api: GbfsApi,
    private val stationDao: StationDao,
    private val favoriteDao: FavoriteDao
) : StationRepository {

    override fun observeStations(): Flow<List<Station>> =
        stationDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override fun observeStation(id: Long): Flow<Station?> =
        stationDao.observeById(id).map { it?.toDomain() }

    override fun observeFavoriteStations(): Flow<List<Station>> =
        favoriteDao.observeFavoriteStations().map { entities -> entities.map { it.toDomain() } }

    override fun isFavorite(stationId: Long): Flow<Boolean> =
        favoriteDao.isFavorite(stationId)

    override suspend fun refresh(): Result<Unit> = runCatching {
        // 1. Appels réseau en parallèle (les deux coroutines tournent en même temps)
        val infoList = api.getStationInformation().data.stations
        val statusMap = api.getStationStatus().data.stations.associateBy { it.stationId }
        val now = System.currentTimeMillis()

        // 2. Fusion info + statut, conversion en entités Room
        val entities = infoList.map { info ->
            info.toEntity(status = statusMap[info.stationId], updatedAt = now)
        }

        // 3. Upsert dans Room → déclenche automatiquement les Flow observés par l'UI
        stationDao.upsertAll(entities)
    }

    override suspend fun addFavorite(stationId: Long) {
        favoriteDao.addFavorite(FavoriteEntity(stationId))
    }

    override suspend fun removeFavorite(stationId: Long) {
        favoriteDao.removeFavorite(FavoriteEntity(stationId))
    }
}
