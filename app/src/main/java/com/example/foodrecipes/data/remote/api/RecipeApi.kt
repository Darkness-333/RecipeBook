package com.example.foodrecipes.data.remote.api

import com.example.foodrecipes.data.remote.dto.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipeApi {

    @GET("search.php")
    suspend fun searchRecipes(
        @Query("s") query: String
    ): RecipeResponse

    @GET("lookup.php")
    suspend fun getRecipeById(
        @Query("i") id: String
    ): RecipeResponse
}
