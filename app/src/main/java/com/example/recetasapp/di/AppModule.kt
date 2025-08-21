package com.example.recetasapp.di

import android.content.Context
import com.example.recetasapp.data.local.dao.RecetaDao
import com.example.recetasapp.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Singleton
    @Provides
    fun provideRecetaDao(database: AppDatabase): RecetaDao {
        return database.recetaDao()
    }
}