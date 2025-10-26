package com.example.recipefinderapp.data.repository

import android.net.Network
import android.net.http.HttpException
import android.util.Log
import com.example.recipefinderapp.data.remote.ApiCategoryResponse
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.remote.ApiService
import com.example.recipefinderapp.data.remote.NetworkResult
import com.example.recipefinderapp.domain.model.Recipe
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class RecipeRepository @Inject constructor(
    private val api: ApiService,
) {

    // Remote API
    suspend fun getMeals() = api.getMeals()

    suspend fun allMeals(): NetworkResult<List<ApiMealResponse>> {
        return try {
            val meals: List<ApiMealResponse> = api.getMeals()
            NetworkResult.Success(meals)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getCategories(): NetworkResult<List<ApiCategoryResponse>> {
        return try {
            val categories = api.getCategories() // List<ApiCategoryResponse>
            NetworkResult.Success(categories)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }

    suspend fun getRandomMeal(): NetworkResult<ApiMealResponse> {
        return try {
            val meals = api.getMeals() // List<ApiMealResponse>
            val randomMeal = meals.randomOrNull()
            if (randomMeal != null) {
                NetworkResult.Success(randomMeal)
            } else {
                NetworkResult.Error("No meals available")
            }
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }
    suspend fun loadMealDetail(mealId: String): NetworkResult<List<ApiMealResponse>> {
        return try {
            val response = api.getMealById(mealId)
            NetworkResult.Success(response)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }
    suspend fun getMealsByCategory(categoryName: String): NetworkResult<List<ApiCategoryResponse>>
    {
        return try{
            val response=api.getMealByCategory(categoryName);
            NetworkResult.Success(response)
        }
        catch (e: Exception){
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }




}