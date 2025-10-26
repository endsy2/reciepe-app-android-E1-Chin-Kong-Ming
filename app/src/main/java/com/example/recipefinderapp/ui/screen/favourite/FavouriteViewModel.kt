package com.example.recipefinderapp.ui.screen.favourite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipefinderapp.data.local.FavoriteEntity
import com.example.recipefinderapp.data.repository.FavoriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavouriteViewModel @Inject constructor(
    private val repository: FavoriteRepository
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<FavoriteEntity>>(emptyList())
    val favorites: StateFlow<List<FavoriteEntity>> = _favorites

    init {
        viewModelScope.launch {
            repository.getAllFavorites().collect { list ->
                _favorites.value = list
            }
        }
    }

    fun removeFavorite(mealId: String) {
        viewModelScope.launch {
            repository.deleteFavorite(mealId)
            // No need to refresh; Flow will emit the updated list automatically
        }
    }
}
