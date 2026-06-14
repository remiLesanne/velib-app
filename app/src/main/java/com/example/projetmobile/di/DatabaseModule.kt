package com.example.projetmobile.di

import android.content.Context
import androidx.room.Room
import com.example.projetmobile.data.local.FavoriteDao
import com.example.projetmobile.data.local.StationDao
import com.example.projetmobile.data.local.VelibDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): VelibDatabase =
        Room.databaseBuilder(
            context,
            VelibDatabase::class.java,
            "velib.db"
        ).build()

    @Provides
    fun provideStationDao(db: VelibDatabase): StationDao = db.stationDao()

    @Provides
    fun provideFavoriteDao(db: VelibDatabase): FavoriteDao = db.favoriteDao()
}
