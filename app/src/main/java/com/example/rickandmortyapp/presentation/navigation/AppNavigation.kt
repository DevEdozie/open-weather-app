package com.example.rickandmortyapp.presentation.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmortyapp.presentation.detail.CharacterDetailScreen
import com.example.rickandmortyapp.presentation.list.CharacterListScreen

sealed class Screen(val route: String) {
    data object CharacterList : Screen("character_list")
    data object CharacterDetail : Screen("character_detail/{characterId}") {
        fun createRoute(id: Int) = "character_detail/$id"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.CharacterList.route
    ) {
        composable(Screen.CharacterList.route) {
            CharacterListScreen(
                onCharacterClick = { id ->
                    navController.navigate(Screen.CharacterDetail.createRoute(id))
                }
            )
        }
        composable(
            route = Screen.CharacterDetail.route,
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) {
            CharacterDetailScreen(onBack = { navController.popBackStack() })
        }
    }
}