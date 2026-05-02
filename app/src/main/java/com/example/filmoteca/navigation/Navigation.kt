package com.example.filmoteca.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.filmoteca.screens.AboutScreen
import com.example.filmoteca.screens.FilmDataScreen
import com.example.filmoteca.screens.FilmEditScreen
import com.example.filmoteca.screens.FilmListScreen
import com.example.filmoteca.viewmodel.FilmViewModel
import androidx.compose.runtime.getValue
import com.example.filmoteca.screens.LoginScreen
import com.example.filmoteca.screens.NewFilmScreen
import com.example.filmoteca.viewmodel.AuthViewModel

@Composable
fun Navigation(viewModel: FilmViewModel, authViewModel: AuthViewModel) {
    val navController = rememberNavController()

    val isUserLoggedIn by authViewModel.isUserLoggedIn.collectAsState()

    val startDestination = if (isUserLoggedIn) {"list"} else {"login"}


    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    viewModel.listenToFilms()

                    navController.navigate("list") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable("list") {
            FilmListScreen(
                navController = navController,
                viewModel = viewModel,
                authViewModel = authViewModel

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