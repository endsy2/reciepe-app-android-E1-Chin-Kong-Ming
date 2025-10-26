package com.example.recipefinderapp.ui.screen.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.data.remote.ApiCategoryResponse
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.remote.NetworkResult
import com.example.recipefinderapp.data.repository.FavoriteRepository
import com.example.recipefinderapp.data.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    private val _allMeals = MutableStateFlow<List<ApiMealResponse>>(emptyList()) // store all meals
    val meals: StateFlow<List<ApiMealResponse>> get() = _meals

    private val _meals = MutableStateFlow<List<ApiMealResponse>>(emptyList())
    private val _categories = MutableStateFlow<List<ApiCategoryResponse>>(emptyList())
    val categories: StateFlow<List<ApiCategoryResponse>> = _categories

    init {
        loadCategories()
        loadMeals()
    }

    fun loadMeals() {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = repository.allMeals()) {
                is NetworkResult.Success -> {
                    _allMeals.value = result.data ?: emptyList()
                    _meals.value = _allMeals.value // initially show all meals
                }
                else -> _meals.value = emptyList()
            }
        }
    }

    fun loadCategories() {
        viewModelScope.launch(Dispatchers.IO) {
            when (val result = repository.getCategories()) {
                is NetworkResult.Success -> _categories.value = result.data
                else -> _categories.value = emptyList()
            }
        }
    }

    // Filter meals by category
    fun getMealsByCategory(categoryName: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val filtered = _allMeals.value.filter { it.category == categoryName }
            _meals.value = filtered
        }
    }

    // Optional: reset to show all meals
    fun showAllMeals() {
        _meals.value = _allMeals.value
    }
}

