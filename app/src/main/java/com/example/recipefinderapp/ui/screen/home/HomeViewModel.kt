package com.example.recipefinderapp.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.data.remote.ApiCategoryResponse
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.repository.RecipeRepository
import com.example.recipefinderapp.data.remote.NetworkResult
import com.example.recipefinderapp.domain.model.Recipe
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.math.log

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    private val _popularMeals = MutableStateFlow<List<Recipe>>(emptyList())
    val popularMeals: StateFlow<List<Recipe>> = _popularMeals

    private val _meals=MutableStateFlow<List<ApiMealResponse>>(emptyList())
    val meals: StateFlow<List<ApiMealResponse>> = _meals


    private val _randomMeal = MutableStateFlow<ApiMealResponse?>(null)
    val randomMeal: StateFlow<ApiMealResponse?> = _randomMeal

    private val _categories = MutableStateFlow<List<ApiCategoryResponse>>(emptyList())
    val categories: StateFlow<List<ApiCategoryResponse>> = _categories

    init {
        getPopularMeals()
        getRandomMeal()

        getMeals()
    }

    private fun getPopularMeals() {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.allMeals()
            when (result) {
                is NetworkResult.Success -> {
                    val recipes = result.data?.shuffled()?.take(5)?.map { meal ->
                        Recipe(
                            id = meal.id.toString(),
                            name = meal.meal,
                            category = meal.category,
                            area = meal.area,
                            instructions = meal.instructions,
                            imageUrl = meal.mealThumb,
                            isFavorite = false
                        )
                    } ?: emptyList()

                    withContext(Dispatchers.Main) {
                        _popularMeals.value = recipes
                    }

                    Log.d("HomeViewModel", "Random 5 popular meals: $recipes")
                }
                else -> {
                    withContext(Dispatchers.Main) { _popularMeals.value = emptyList() }
                    Log.d("HomeViewModel", "Failed to fetch popular meals")
                }
            }
        }

    }



    private fun getRandomMeal() {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = repository.getRandomMeal()) {
                is NetworkResult.Success -> _randomMeal.value = result.data
                else -> _randomMeal.value = null
            }
        }
    }


    private fun getMeals(){
        viewModelScope.launch(Dispatchers.IO) {
        try {
            val result=repository.getMeals()
            _meals.value=result
        }
        catch (e: Exception){
            e.printStackTrace()
        }
        }
    }
}
