package com.example.retrofityroom.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.retrofityroom.ui.screens.detail.PokemonDetailScreen
import com.example.retrofityroom.ui.screens.list.PokemonListScreen

private const val ROUTE_LIST = "pokemon_list"
private const val ROUTE_DETAIL = "pokemon_detail/{pokemonId}"

fun detailRoute(pokemonId: Int) = "pokemon_detail/$pokemonId"

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = ROUTE_LIST) {
        composable(ROUTE_LIST) {
            PokemonListScreen(
                onPokemonClick = { pokemonId ->
                    navController.navigate(detailRoute(pokemonId))
                }
            )
        }
        composable(
            route = ROUTE_DETAIL,
            arguments = listOf(navArgument("pokemonId") { type = NavType.IntType })
        ) {
            PokemonDetailScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
