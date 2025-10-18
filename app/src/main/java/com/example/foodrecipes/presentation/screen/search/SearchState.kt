package com.example.foodrecipes.presentation.screen.search

import com.example.foodrecipes.data.remote.dto.MealDto

data class SearchState(
    val recipes: List<MealDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)