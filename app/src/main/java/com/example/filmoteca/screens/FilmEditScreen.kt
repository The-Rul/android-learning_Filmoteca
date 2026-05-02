package com.example.filmoteca.screens

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.filmoteca.utils.createImageUri
import coil.compose.AsyncImage
import android.app.Activity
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
import com.example.filmoteca.data.FilmDataSource
import androidx.activity.compose.rememberLauncherForActivityResult
import android.util.Log
import com.example.filmoteca.models.Film
import com.example.filmoteca.utils.FilmImageUtils
import com.example.filmoteca.viewmodel.FilmViewModel


private const val TAG = "EditarPelicula" // constatne para los logs

@Composable
fun FilmEditScreen(navController: NavHostController, film: Film, viewModel: FilmViewModel) {

    val context = LocalContext.current
    val generoList = context.resources.getStringArray(R.array.genero_list).toList()
    val formatoList = context.resources.getStringArray(R.array.formato_list).toList()

    //Estados iniciales peli a modificar
    val film = film

    var titulo by remember { mutableStateOf(film.title ?: "") }
    var director by remember { mutableStateOf(film.director ?: "") }
    var anyo by remember { mutableStateOf(film.year.toString()) }
    var url by remember { mutableStateOf(film.imdbUrl ?: "") }
    var imageName by remember { mutableStateOf(film.imageName) }
    var comentarios by remember { mutableStateOf(film.comments ?: "") }
    //Convertir el nombre guardado del imagen (matrix_poster) a id resource identificado por android
    val imagen = FilmImageUtils.imageNameToDrawableRes(
        context = context,
        imageName = imageName
    )
    //Listas de genero y formato
    var expandedGenero by remember { mutableStateOf(false) }
    var expandedFormato by remember { mutableStateOf(false) }


    var genero by remember { mutableIntStateOf(film.genre) }
    var formato by remember { mutableIntStateOf(film.format) }

    // Variables para la capturar fotos con la camaral
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    // Cosas de la camara
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            capturedImageUri?.let { uri ->
                viewModel.uploadFilmImage(
                    film = film,
                    imageUri = uri,
                    context = context
                )
            }
        }
    }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            viewModel.uploadFilmImage(
                film = film,
                imageUri = it,
                context = context
            )
        }
    }

    // Función interna para evitar repetir código al devolver el resultado
    fun returnEditResult(result: Int) {
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.set("edit_result", result)
        navController.popBackStack()
    }

    //SCAFFOLD
    Scaffold(
        //Barra navegacion superior
        topBar = {
            FilmotecaTopAppBar(
                title = "Editar película",
                showHomeIcon = true,
                onHomeClick = {
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("edit_result", Activity.RESULT_CANCELED)
                        Log.i(TAG, "Cambios descartados.")


                    navController.navigate("list") {
                        popUpTo("list") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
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
                //Cambia el carter por foto remota si existe
                if (film.imageUrl.isNotBlank()) {
                    AsyncImage(
                        model = film.imageUrl,
                        contentDescription = "Cartel de la película",
                        modifier = Modifier
                            .width(90.dp)
                            .height(90.dp),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(id = imagen),
                        contentDescription = "Cartel de la película",
                        modifier = Modifier
                            .width(90.dp)
                            .height(90.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                //BOTON CAPTURA FOTOGRAFIA
                Button(
                    onClick = {
                        if (!hasCameraPermission) {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        } else {
                            val uri = createImageUri(context)
                            capturedImageUri = uri

                            uri?.let {
                                cameraLauncher.launch(it)
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                ) {
                    Text(text = "Capturar fotografía")
                }
                //BOTON SELECIONAR IMAGEN
                Button(
                    onClick = {
                        imagePickerLauncher.launch("image/*")
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                ) {
                    Text(text = "Seleccionar imagen")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            //FORMULARIO text field
            TextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text(text = "Título") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = director,
                onValueChange = { nuevoValor -> director = nuevoValor },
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

            //GENERO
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

            //FORMATO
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
                            text = {
                                Text(text = item)
                            },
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
                //BOTON GUARDAR
                Button(
                    onClick = {
                        val updatedFilm = film.copy(
                            title = titulo,
                            director = director,
                            year = anyo.toIntOrNull() ?: film.year,
                            genre = genero,
                            format = formato,
                            imdbUrl = url,
                            imageName = imageName,
                            comments = comentarios
                        )

                        viewModel.updateFilm(updatedFilm)

                        Log.i(TAG, "Cambios guardados correctamente.")

                        returnEditResult(Activity.RESULT_OK)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Text(text = "Guardar")
                }

                Button(
                    onClick = {
                        Log.i(TAG, "Cambios descartados.")
                        returnEditResult(Activity.RESULT_CANCELED)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Text(text = "Cancelar")
                }
            }

        }
    }
}