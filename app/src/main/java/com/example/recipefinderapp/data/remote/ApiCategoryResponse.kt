package com.example.recipefinderapp.data.remote

import com.google.gson.annotations.SerializedName

data class ApiCategoryResponse(
    @SerializedName("id") val id: String,
    @SerializedName("category") val category: String,
    @SerializedName("categoryThumb") val categoryThumb: String,
    @SerializedName("categoryDescription") val categoryDescription: String
)
