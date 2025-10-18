package com.example.foodrecipes.data.mappers

import com.example.foodrecipes.data.local.entity.FavoriteRecipeEntity
import com.example.foodrecipes.data.remote.dto.MealDto

fun MealDto.toFavoriteEntity(): FavoriteRecipeEntity {
    return FavoriteRecipeEntity(
        idMeal = this.idMeal,
        strMeal = this.strMeal,
        strMealThumb = this.strMealThumb
    )
}
