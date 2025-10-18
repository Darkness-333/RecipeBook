package com.example.foodrecipes.presentation.screen.detail


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipes.data.local.dao.FavoriteRecipeDao
import com.example.foodrecipes.data.local.entity.FavoriteRecipeEntity
import com.example.foodrecipes.data.mappers.toFavoriteEntity
import com.example.foodrecipes.data.remote.api.RecipeApi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val api: RecipeApi,
    private val dao: FavoriteRecipeDao
) : ViewModel() {

    private val _state = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = _state

    fun loadRecipe(id: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            try {
                val response = api.getRecipeById(id)
                val recipe = response.meals?.firstOrNull()

                val isFav = recipe?.idMeal?.let { dao.isFavorite(it) } ?: false

                _state.value = DetailState(
                    recipe = recipe,
                    isFavorite = isFav,
                    isLoading = false
                )
            } catch (e: Exception) {
                _state.value = DetailState(error = e.localizedMessage)
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val currentRecipe = _state.value.recipe ?: return@launch
            val currentlyFav = _state.value.isFavorite

            if (currentlyFav) {
                dao.deleteById(currentRecipe.idMeal)
            } else {
                dao.insert(currentRecipe.toFavoriteEntity())
            }

            _state.value = _state.value.copy(isFavorite = !currentlyFav)
        }
    }
}
