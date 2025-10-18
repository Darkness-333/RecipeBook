package com.example.foodrecipes.di

import android.content.Context
import androidx.room.Room
import com.example.foodrecipes.data.local.FavoriteDatabase
import com.example.foodrecipes.data.local.dao.FavoriteRecipeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FavoriteDatabase =
        Room.databaseBuilder(
            context,
            FavoriteDatabase::class.java,
            "favorite_db"
        ).build()

    @Provides
    fun provideDao(db: FavoriteDatabase): FavoriteRecipeDao = db.favoriteDao()
}
