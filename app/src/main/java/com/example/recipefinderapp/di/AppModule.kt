package com.example.recipefinderapp.di

import android.content.Context
import androidx.room.Room
import com.example.recipefinderapp.data.local.FavoriteDao
import com.example.recipefinderapp.data.local.FavoriteDatabase
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    fun provideBaseUrl() = "https://meal-db-sandy.vercel.app"

    @Provides
    @Singleton
    fun provideJsonParser(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideFavoriteDatabase(@ApplicationContext context: Context): FavoriteDatabase {
        return Room.databaseBuilder(
            context,
            FavoriteDatabase::class.java,
            "favorite_database" // The name of your database file
        ).build()
    }

    // 2. Corrected: provide DAO
    @Provides
    @Singleton
    fun provideFavoriteDao(database: FavoriteDatabase): FavoriteDao {
        return database.favoriteDao() // lowercase, must match your DB function
    }
}
