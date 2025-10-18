package com.example.foodrecipes.presentation.screen.detail

import com.example.foodrecipes.data.remote.dto.MealDto

data class DetailState(
    val recipe: MealDto? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isFavorite: Boolean = false
)
