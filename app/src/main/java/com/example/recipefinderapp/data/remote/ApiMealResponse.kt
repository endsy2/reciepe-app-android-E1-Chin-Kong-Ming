package com.example.recipefinderapp.data.remote

import com.google.gson.annotations.SerializedName

data class ApiMealResponse(
    @SerializedName("id") val id: String,
    @SerializedName("meal") val meal: String,
    @SerializedName("drinkAlternate") val drinkAlternate: String?,
    @SerializedName("category") val category: String,
    @SerializedName("area") val area: String,
    @SerializedName("instructions") val instructions: String,
    @SerializedName("mealThumb") val mealThumb: String,
    @SerializedName("tags") val tags: String?,
    @SerializedName("youtube") val youtube: String?,
    @SerializedName("source") val source: String?,
    @SerializedName("ingredients") val ingredients: List<Ingredient>,
    @SerializedName("categoryId") val categoryId: String
)

data class Ingredient(
    @SerializedName("ingredient") val ingredient: String,
    @SerializedName("measure") val measure: String
)
