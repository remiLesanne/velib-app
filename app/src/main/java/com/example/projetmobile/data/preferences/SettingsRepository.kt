package com.example.projetmobile.data.preferences

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeRadius(): Flow<Int>
    suspend fun setRadius(meters: Int)
}
