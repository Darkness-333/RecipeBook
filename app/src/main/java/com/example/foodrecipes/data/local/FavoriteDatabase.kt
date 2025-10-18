package com.example.foodrecipes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.foodrecipes.data.local.dao.FavoriteRecipeDao
import com.example.foodrecipes.data.local.entity.FavoriteRecipeEntity

@Database(entities = [FavoriteRecipeEntity::class], version = 1)
abstract class FavoriteDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteRecipeDao
}
