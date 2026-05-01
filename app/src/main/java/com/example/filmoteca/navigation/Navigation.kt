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

        composable("data/{filmName}",
            arguments = listOf(
                navArgument("filmName"){
                    type = NavType.StringType
                }
            )
        ) {
            //Contiene estado de la navegacion actual
            backStackEntry ->
            val filmName = backStackEntry.arguments?.getString("filmName") ?: ""
            //Si esta, es correcto se lo palamos
            FilmDataScreen(navController, filmName)
        }

        composable("edit") {
            FilmEditScreen(navController)
        }

        composable("about") {
            AboutScreen(navController)
        }

    }
}