package com.example.foodrecipes.presentation.screen.favorites


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipes.data.local.dao.FavoriteRecipeDao
import com.example.foodrecipes.data.local.entity.FavoriteRecipeEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    dao: FavoriteRecipeDao
) : ViewModel() {

    val favorites: StateFlow<List<FavoriteRecipeEntity>> =
        dao.getAllFavorites().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
}
