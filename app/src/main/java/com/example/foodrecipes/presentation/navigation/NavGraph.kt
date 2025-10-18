package com.example.foodrecipes.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.foodrecipes.presentation.screen.detail.DetailScreen
import com.example.foodrecipes.presentation.screen.favorites.FavoritesScreen
import com.example.foodrecipes.presentation.screen.home.HomeScreen
import com.example.foodrecipes.presentation.screen.search.SearchScreen
import com.example.foodrecipes.presentation.screen.SplashScreen


@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("home") {
            HomeScreen(
                onRecipeClick = { id -> navController.navigate("detail/$id") },
                onFavoritesClick = { navController.navigate("favorites") },
                onSearchClick = { navController.navigate("search") }
            )
        }

        composable("search") {
            SearchScreen(
                onRecipeClick = { id -> navController.navigate("detail/$id") },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            DetailScreen(
                recipeId = id,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable("favorites") {
            FavoritesScreen(
                onRecipeClick = { id -> navController.navigate("detail/$id") },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
