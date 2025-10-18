package com.example.foodrecipes.data.remote.dto


import com.squareup.moshi.Json


import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class RecipeResponse(
    @Json(name = "meals") val meals: List<MealDto>?
)

@JsonClass(generateAdapter = true)
data class MealDto(
    @Json(name = "idMeal") val idMeal: String,
    @Json(name = "strMeal") val strMeal: String,
    @Json(name = "strMealThumb") val strMealThumb: String?,
    @Json(name = "strInstructions") val strInstructions: String?
)