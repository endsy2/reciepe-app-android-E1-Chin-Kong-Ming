package com.example.recipefinderapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("meals")
    suspend fun getMeals(): List<ApiMealResponse>

    @GET("categories")
    suspend fun getCategories(): List<ApiCategoryResponse>

    @GET("meals")
    suspend fun getMealById(
        @Query("id") mealId: String
    ): List<ApiMealResponse>
    @GET("meals")
    suspend fun getMealByCategory(
        @Query("category") categoryName: String
    ): List<ApiCategoryResponse>
}