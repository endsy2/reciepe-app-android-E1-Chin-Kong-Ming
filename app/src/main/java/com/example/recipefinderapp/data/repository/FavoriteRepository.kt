package com.example.recipefinderapp.data.repository

import com.example.recipefinderapp.data.local.FavoriteDao
import com.example.recipefinderapp.data.local.FavoriteEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class FavoriteRepository @Inject constructor(
    private val dao: FavoriteDao
) {
    fun getAllFavorites(): Flow<List<FavoriteEntity>> {
        return dao.getFavoriteMeals() // returns Flow
    }

    suspend fun getFavoriteById(id: String): FavoriteEntity? {
        return dao.getFavoriteMealById(id)
    }

    suspend fun insertFavorite(favorite: FavoriteEntity) {
        dao.insertFavoriteMeal(favorite)
    }

    suspend fun deleteFavorite(id: String) {
        dao.DeleteFavoriteMeal(mealId = id)
    }
}
