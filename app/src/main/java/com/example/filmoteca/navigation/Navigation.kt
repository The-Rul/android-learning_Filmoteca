package com.example.filmoteca.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.filmoteca.screens.AboutScreen
import com.example.filmoteca.screens.FilmDataScreen
import com.example.filmoteca.screens.FilmEditScreen
import com.example.filmoteca.screens.FilmListScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            FilmListScreen(navController)
        }

        composable(
            "data/{filmId}",
            arguments = listOf(
                navArgument("filmId") {
                    type = NavType.IntType
                }
            )
        ) { //Contiene estado de la navegacion actual. // ejercico 17. Cambiamos para pillar el id del film en lugar del nombr
            backStackEntry ->
            val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0 //Si esta, es correcto se lo pasamos a la pantalla con el controlador
            FilmDataScreen(
                navController = navController,
                filmId = filmId
            )
        }

        composable(
            "edit/{filmId}",
            arguments = listOf(
                navArgument("filmId") {
                    type = NavType.IntType
                }
            )
        )
        {
            backStackEntry ->
            val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0
            FilmEditScreen(
                navController = navController,
                filmId = filmId
            )
        }

        composable("about") {
            AboutScreen(navController)
        }

    }
}