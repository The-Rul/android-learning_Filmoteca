package com.example.filmoteca.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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

        composable("data") {
            FilmDataScreen(navController)
        }

        composable("edit") {
            FilmEditScreen(navController)
        }

        composable("about") {
            AboutScreen(navController)
        }
    }
}