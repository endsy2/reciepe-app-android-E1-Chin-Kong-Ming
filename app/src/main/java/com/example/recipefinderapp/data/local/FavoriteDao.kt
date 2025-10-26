package com.example.recipefinderapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteMeal(meal: FavoriteEntity)

    @Update
    suspend fun updateMeal(meal: FavoriteEntity)

    @Query("SELECT * FROM favorites WHERE id = :mealId")
    suspend fun getFavoriteMealById(mealId: String): FavoriteEntity?

    // Return Flow to observe changes
    @Query("SELECT * FROM favorites WHERE isFavorite = 1")
    fun getFavoriteMeals(): Flow<List<FavoriteEntity>>

    @Query("DELETE FROM favorites WHERE id = :mealId")
    suspend fun DeleteFavoriteMeal(mealId: String)
}
