package com.example.filmoteca.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.filmoteca.R
import com.example.filmoteca.common.FilmotecaTopAppBar
import com.example.filmoteca.models.Film
import com.example.filmoteca.utils.FilmImageUtils
import com.example.filmoteca.viewmodel.FilmViewModel

private const val TAG = "NuevaPelicula"

@Composable
fun NewFilmScreen(
    navController: NavHostController,
    viewModel: FilmViewModel
) {
    val context = LocalContext.current

    val generoList = context.resources.getStringArray(R.array.genero_list).toList()
    val formatoList = context.resources.getStringArray(R.array.formato_list).toList()

    var titulo by remember { mutableStateOf("") }
    var director by remember { mutableStateOf("") }
    var anyo by remember { mutableStateOf("") }
    var url by remember { mutableStateOf("https://www.imdb.com") }
    var imageName by remember { mutableStateOf("sleepy_hollow_posters") }
    var comentarios by remember { mutableStateOf("") }

    var genero by remember { mutableIntStateOf(0) }
    var formato by remember { mutableIntStateOf(0) }

    var expandedGenero by remember { mutableStateOf(false) }
    var expandedFormato by remember { mutableStateOf(false) }

    val imagen = FilmImageUtils.imageNameToDrawableRes(
        context = context,
        imageName = imageName
    )

    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                title = "Nueva película",
                canNavigateBack = true,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = "Cartel de la película",
                    modifier = Modifier
                        .width(90.dp)
                        .height(90.dp),
                    contentScale = ContentScale.Fit
                )

                Button(
                    onClick = {
                        // Pendiente para ejercicios multimedia
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                ) {
                    Text(text = "Capturar fotografía")
                }

                Button(
                    onClick = {
                        // Pendiente para ejercicios multimedia
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                ) {
                    Text(text = "Seleccionar imagen")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text(text = "Título") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = director,
                onValueChange = { director = it },
                label = { Text(text = "Director") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = anyo,
                onValueChange = { nuevoValor ->
                    anyo = nuevoValor.filter { it.isDigit() }
                },
                label = { Text(text = "Año") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = url,
                onValueChange = { url = it },
                label = { Text(text = "Enlace a IMDB") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = imageName,
                onValueChange = { imageName = it },
                label = { Text(text = "Nombre de imagen drawable") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = generoList.getOrNull(genero) ?: "Sin género",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable { expandedGenero = true }
                )

                DropdownMenu(
                    expanded = expandedGenero,
                    onDismissRequest = {
                        expandedGenero = false
                    }
                ) {
                    generoList.forEachIndexed { index, item ->
                        DropdownMenuItem(
                            text = { Text(text = item) },
                            onClick = {
                                genero = index
                                expandedGenero = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = formatoList.getOrNull(formato) ?: "Sin formato",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable { expandedFormato = true }
                )

                DropdownMenu(
                    expanded = expandedFormato,
                    onDismissRequest = {
                        expandedFormato = false
                    }
                ) {
                    formatoList.forEachIndexed { index, item ->
                        DropdownMenuItem(
                            text = { Text(text = item) },
                            onClick = {
                                formato = index
                                expandedFormato = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = comentarios,
                onValueChange = { comentarios = it },
                label = { Text(text = "Comentarios") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        Log.i(TAG, "Creación de película cancelada.")
                        navController.popBackStack()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Text(text = "Cancelar")
                }

                Button(
                    onClick = {
                        if (titulo.isNotBlank() && director.isNotBlank()) {
                            val newFilm = Film(
                                title = titulo,
                                director = director,
                                year = anyo.toIntOrNull() ?: 0,
                                genre = genero,
                                format = formato,
                                imdbUrl = url,
                                imageName = imageName,
                                comments = comentarios
                            )

                            viewModel.addFilm(newFilm)

                            Log.i(TAG, "Película creada correctamente: $titulo")

                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Text(text = "Guardar")
                }
            }
        }
    }
}