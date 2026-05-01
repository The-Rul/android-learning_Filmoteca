package com.example.filmoteca.screens

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.filmoteca.common.FilmotecaTopAppBar
import com.example.filmoteca.data.Film
import com.example.filmoteca.data.FilmDataSource

@Composable
fun FilmListScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                title = "Filmoteca",
                canNavigateBack = false
            )
        }
    ) { paddingValues ->
        FilmListContent(
            films = FilmDataSource.films,
            paddingValues = paddingValues,
            navController = navController
        )
    }
}




@Composable
fun FilmListContent(
    films: List<Film>,
    paddingValues: PaddingValues,
    navController: NavHostController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(films) { film ->
                FilmListItem(
                    film = film,
                    onClick = {
                        val title = film.title ?: "<Sin título>"
                        navController.navigate("data/${Uri.encode(title)}")
                    }
                )
            }
        }
    }
}

@Composable
fun FilmListItem(
    film: Film,
    onClick: () -> Unit
) {
    Text(
        text = film.toString(),
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier
            .fillMaxSize()
            .clickable {
                onClick()
            }
            .padding(vertical = 16.dp)
    )
}

    ///
