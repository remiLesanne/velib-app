package com.example.projetmobile.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SettingsRepository {

    companion object {
        val RADIUS_KEY = intPreferencesKey("nearby_radius")
        const val DEFAULT_RADIUS = 500
    }

    override fun observeRadius(): Flow<Int> = dataStore.data
        .map { it[RADIUS_KEY] ?: DEFAULT_RADIUS }
        .catch { emit(DEFAULT_RADIUS) }

    override suspend fun setRadius(meters: Int) {
        dataStore.edit { it[RADIUS_KEY] = meters }
    }
}
