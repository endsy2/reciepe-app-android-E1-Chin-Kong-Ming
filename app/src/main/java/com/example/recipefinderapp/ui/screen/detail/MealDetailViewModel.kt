package com.example.recipefinderapp.ui.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.data.local.FavoriteEntity
import com.example.recipefinderapp.data.repository.RecipeRepository
import com.example.recipefinderapp.data.remote.NetworkResult
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.repository.FavoriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealDetailViewModel @Inject constructor(
    private val repository: RecipeRepository,
    private val favoriteRepository: FavoriteRepository,

) : ViewModel() {

    private val _meal = MutableStateFlow<ApiMealResponse?>(null)
    val meal: StateFlow<ApiMealResponse?> = _meal

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    fun loadMealDetail(mealId: String) {
        viewModelScope.launch {
            when (val result = repository.loadMealDetail(mealId)) {
                is NetworkResult.Success -> {
                    val currentMeal = result.data.firstOrNull()
                    _meal.value = currentMeal

                    // Check if this meal is already favorited
                    val favoriteEntity = currentMeal?.id?.let { favoriteRepository.getFavoriteById(it) }
                    _isFavorite.value = favoriteEntity?.isFavorite ?: false
                }
                else -> _meal.value = null
            }
        }
    }

    fun toggleFavorite() {
        val currentMeal = _meal.value ?: return
        _isFavorite.value = !_isFavorite.value

        viewModelScope.launch {
            if (_isFavorite.value) {
                // Create a FavoriteEntity from current meal
                val favoriteEntity = FavoriteEntity(
                    id = currentMeal.id,
                    name = currentMeal.meal,
                    category = currentMeal.category ?: "",
                    area = currentMeal.area ?: "",
                    instructions = currentMeal.instructions ?: "",
                    imageUrl = currentMeal.mealThumb,
                    isFavorite = _isFavorite.value
                )
                favoriteRepository.insertFavorite(favoriteEntity)
            } else {
                favoriteRepository.deleteFavorite(currentMeal.id)
            }
        }
    }


}
