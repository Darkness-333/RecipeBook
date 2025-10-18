package com.example.foodrecipes.presentation.screen.home

import com.example.foodrecipes.data.remote.dto.MealDto

data class HomeState(
    val recipes: List<MealDto> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
