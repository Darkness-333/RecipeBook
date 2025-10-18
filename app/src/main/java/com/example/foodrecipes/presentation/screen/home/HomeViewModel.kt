package com.example.foodrecipes.presentation.screen.home


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipes.data.remote.api.RecipeApi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val api: RecipeApi
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    init {
        loadRecipes()
    }

    private fun loadRecipes() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            try {
                val response = api.searchRecipes("chicken")
                val recipes = response.meals ?: emptyList()
                Log.d("HomeViewModel", "Loaded ${recipes.size} recipes")

                _state.value = _state.value.copy(
                    recipes = recipes,
                    isLoading = false,
                    error = null
                )
            } catch (e: Exception) {
                Log.e("HomeViewModel", "Error loading recipes", e)
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.localizedMessage ?: "Unknown error"
                )
            }
        }
    }
}
