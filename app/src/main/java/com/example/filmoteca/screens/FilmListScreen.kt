package com.example.filmoteca.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
                canNavigateBack = false,
                showMenu = true,
                onAddFilmClick = {
                    FilmDataSource.addDefaultFilm()
                },
                onAboutClick = {
                    navController.navigate("about")
                },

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



//LAzy collumn con el contenido de lista de peliculas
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
                        navController.navigate("data/${film.id}") //recogemos id from the film para pasarlo a la navegacion
                    }
                )
            }
        }
    }
}

//16. Creamos este list item Componente con el formato propuesto en la imagen
@Composable
fun FilmListItem(
    film: Film,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Image(
            painter = painterResource(id = film.imageResId),
            contentDescription = "Póster de ${film.title ?: "película sin título"}",
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(6.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                film.title ?: "<Sin título>",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = film.director ?: "<Sin director>",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
