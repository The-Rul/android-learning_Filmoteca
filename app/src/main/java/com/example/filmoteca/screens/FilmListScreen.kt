package com.example.filmoteca.screens

import androidx.compose.foundation.Image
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.filmoteca.common.FilmotecaTopAppBar
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.example.filmoteca.models.Film
import com.example.filmoteca.viewmodel.FilmViewModel
import com.example.filmoteca.utils.FilmImageUtils
import com.example.filmoteca.viewmodel.AuthViewModel
import coil.compose.AsyncImage


@Composable
fun FilmListScreen(
    navController: NavHostController,
    viewModel: FilmViewModel,
    authViewModel: AuthViewModel
) {

    //recogemos llos estados de las peliculas
    val films by viewModel.films.collectAsState()

    val isActionMode = remember { mutableStateOf(false) } //Indica si estamos modo selección
    val selectedFilms =
        remember { mutableStateListOf<Film>() } // Lista guarda las pelis seleccionadas


    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                //Cambiamos titulo segun el modo seleccion o no
                title = if (isActionMode.value) "${selectedFilms.size} seleccionadas" else "Filmoteca",
                canNavigateBack = false,
                showMenu = true,
                userEmail = authViewModel.getCurrentUserEmail(),
                showDeleteAction = isActionMode.value,
                onAddFilmClick = {
                    navController.navigate("new")
                },
                onAddExampleFilmsClick = {
                    viewModel.addExampleFilms()
                },
                onAboutClick = {
                    navController.navigate("about")
                },
                onDeleteSelectedClick = {
                    //eliminar de la bd
                    viewModel.deleteSelectedFilms(selectedFilms.toList())

                    selectedFilms.clear()
                    isActionMode.value = false
                },
                onLogoutClick = {
                    authViewModel.logoutUser()
                    viewModel.clearFilms()

                    navController.navigate("login") {
                        popUpTo("list") {
                            inclusive = true
                        }
                    }
                }
                )
        }) { paddingValues ->
        FilmListContent(
            films = films,
            paddingValues = paddingValues,
            navController = navController,
            isActionMode = isActionMode,
            selectedFilms = selectedFilms,
            viewModel = viewModel
        )
    }
}


//LAzy collumn con el contenido de lista de peliculas
@Composable
fun FilmListContent(
    films: List<Film>,
    paddingValues: PaddingValues,
    navController: NavHostController,
    isActionMode: MutableState<Boolean>,
    selectedFilms: MutableList<Film>,
    viewModel: FilmViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        if (films.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay películas disponibles",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(
                    items = films, key = { film -> film.id }) { film ->
                    FilmListItem(film = film, isSelected = selectedFilms.contains(film), onClick = {
                        if (isActionMode.value) {//Si estamos en modo borrar
                            if (selectedFilms.contains(film)) {
                                selectedFilms.remove(film)

                                if (selectedFilms.isEmpty()) { //sale del modo borrar si la lista se vuelve vacia con el click
                                    isActionMode.value = false
                                }
                            } else {
                                selectedFilms.add(film)
                            }
                        } else {
                            navController.navigate("data/${film.id}") //recogemos id from the film para pasarlo a la navegacion
                        }
                    }, onLongClick = {
                        isActionMode.value = true

                        if (!selectedFilms.contains(film)) {
                            selectedFilms.add(film)
                        }
                    })
                }
            }
        }
    }
}

//16. Creamos este list item Componente con el formato propuesto en la imagen
@Composable
fun FilmListItem(
    film: Film, isSelected: Boolean, onClick: () -> Unit, onLongClick: () -> Unit
) {
    val context = LocalContext.current

    val imageResId = FilmImageUtils.imageNameToDrawableRes(
        context = context,
        imageName = film.imageName
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (isSelected) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.background
                }
            )
            .combinedClickable(
                onClick = onClick, onLongClick = onLongClick
            )
            .padding(vertical = 6.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //TICK VERDE SI ES SELECIONADA LA PELI
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2DBE73)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = "Película seleccionada",
                    tint = Color.White,
                    modifier = Modifier.size(46.dp)
                )
            }
        } else {
            if (film.imageUrl.orEmpty().isNotBlank()) {
                AsyncImage(
                    model = film.imageUrl,
                    contentDescription = "Póster de ${film.title.orEmpty().ifBlank { "película sin título" }}",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = "Póster de ${film.title.orEmpty().ifBlank { "película sin título" }}",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }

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
