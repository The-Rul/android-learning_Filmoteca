package com.example.filmoteca.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.filmoteca.screens.AboutScreen
import com.example.filmoteca.screens.FilmDataScreen
import com.example.filmoteca.screens.FilmEditScreen
import com.example.filmoteca.screens.FilmListScreen
import com.example.filmoteca.viewmodel.FilmViewModel
import androidx.compose.runtime.getValue
import com.example.filmoteca.screens.NewFilmScreen

@Composable
fun Navigation(viewModel: FilmViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            FilmListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
//Contiene estado de la navegacion actual. // ejercico 17. Cambiamos para pillar el id del film en lugar del nombr
        composable("data/{filmId}") { backStackEntry ->
            val filmId = backStackEntry.arguments?.getString("filmId") ?: "" //Si esta, es correcto se lo pasamos a la pantalla con el controlador
            //recogemos la pelicula de la db
            val films by viewModel.films.collectAsState()
            val film = films.find { it.id == filmId }

            film?.let {
                FilmDataScreen(
                    navController = navController,
                    film = it,
                    viewModel = viewModel
                )
            }
        }

        composable("edit/{filmId}") { backStackEntry ->
            val filmId = backStackEntry.arguments?.getString("filmId")
            val films by viewModel.films.collectAsState()

            val film = films.find { it.id == filmId }

            film?.let {
                FilmEditScreen(
                    navController = navController,
                    film = it,
                    viewModel = viewModel
                )
            }
        }

        composable("about") {
            AboutScreen(navController)
        }

        composable("new") {
            NewFilmScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

    }
}