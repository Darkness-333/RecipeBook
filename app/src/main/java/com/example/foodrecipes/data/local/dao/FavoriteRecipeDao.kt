package com.example.foodrecipes.data.local.dao

import androidx.room.*
import com.example.foodrecipes.data.local.entity.FavoriteRecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteRecipeDao {

    @Query("SELECT * FROM favorite_recipes")
    fun getAllFavorites(): Flow<List<FavoriteRecipeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(recipe: FavoriteRecipeEntity)

    @Delete
    suspend fun removeFromFavorites(recipe: FavoriteRecipeEntity)

    @Query("SELECT * FROM favorite_recipes")
    suspend fun getAllFavoritesOnce(): List<FavoriteRecipeEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE idMeal = :id)")
    suspend fun isFavorite(id: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipe: FavoriteRecipeEntity)

    @Query("DELETE FROM favorite_recipes WHERE idMeal = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT * FROM favorite_recipes")
    suspend fun getAll(): List<FavoriteRecipeEntity>

}
