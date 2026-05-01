package com.example.filmoteca.screens

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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

@Composable
fun FilmEditScreen(navController: NavHostController) {

    //Funcion interna para evitar repeticion de codigo en
    fun returnEditResult(result: Int) {
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.set("edit_result", result)
        navController.popBackStack()
    }

    //Variable de info de peliculas. para tratar en el formulario
    val context = LocalContext.current

    var titulo by remember { mutableStateOf("") }
    var director by remember { mutableStateOf("") }
    var anyo by remember { mutableStateOf("1999") }
    var url by remember { mutableStateOf("") }
    var comentarios by remember { mutableStateOf("") }

    var expandedGenero by remember { mutableStateOf(false) }
    var expandedFormato by remember { mutableStateOf(false) }

    val generoList = remember {
        context.resources.getStringArray(R.array.genero_list).toList()
    }

    val formatoList = remember {
        context.resources.getStringArray(R.array.formato_list).toList()
    }

    var genero by remember { mutableIntStateOf(0) }
    var formato by remember { mutableIntStateOf(0) }

    //SCAFFOLD
    Scaffold(
        //Barra navegacion superior
        topBar = {
            FilmotecaTopAppBar(
                title = "Editar película",
                canNavigateBack = true,
                onBackClick = {
                    returnEditResult(Activity.RESULT_CANCELED)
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
            verticalArrangement = Arrangement.Center
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.sleepy_hollow_posters),
                    contentDescription = "Cartel de la película",
                    modifier = Modifier
                        .width(90.dp)
                        .height(90.dp),
                    contentScale = ContentScale.Fit
                )
                Button(
                    onClick = {
                        // Funcionalidad pendiente para próximos ejercicios
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                ) {
                    Text(text = "Capturar fotografía")
                }

                Button(
                    onClick = {
                        //Funcionalidad iimagen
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
                    anyo = nuevoValor.filter { it.isDigit() }                },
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
                        .clickable{ expandedGenero = true}
                )
            }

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
                        .clickable{ expandedFormato = true}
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

                Button(
                    onClick = {
                        returnEditResult(Activity.RESULT_OK)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                ) {
                    Text(text = "Guardar")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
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