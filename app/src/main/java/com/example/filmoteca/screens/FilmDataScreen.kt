package com.example.filmoteca.screens

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.filmoteca.R
import com.example.filmoteca.common.FilmotecaTopAppBar

@Composable
fun FilmDataScreen(navController: NavHostController, filmName: String) {
    val context = LocalContext.current

    //Datos de prueeba
    val title = "Sleepy Hollow"
    val director = "Tim Burton"
    val year = "1999"
    val genre = "Terror / Misterio"
    val format = "Blu-ray"
    val imdbUrl = "https://www.imdb.com/title/tt0181689/"
    val comments = "Una adaptación gótica y visualmente impactante del cuento de Washington Irving."

    //Traer estado de editScreen
    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle

    val editResult by savedStateHandle
        ?.getLiveData<Int>("edit_result")
        ?.observeAsState(initial = null)
        ?: remember { mutableStateOf<Int?>(null) }

    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                title = "Ficha pelicula",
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
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = com.example.filmoteca.R.drawable.sleepy_hollow_posters),
                    contentDescription = "Poster película",
                    modifier = Modifier
                        .weight(1f)
                        .height(260.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit //se adapta a tamaño movil .
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier.weight(1.2f)
            ) {
                Text(
                    text = filmName,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                FilmInfoText(label = "Director", value = director)
                FilmInfoText(label = "Año", value = year)
                FilmInfoText(label = "Género", value = genre)
                FilmInfoText(label = "Formato", value = format)
                FilmInfoText(label = "Comentario", value = comments)


            }
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    abrirImdb(
                        url = imdbUrl,
                        context = context
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(text = "Ver en IMDB")
            }

            Spacer(modifier = Modifier.height(16.dp))

            editResult?.let { result ->
                val resultMessage = when (result) {
                    Activity.RESULT_OK -> "Editada correctamente"
                    Activity.RESULT_CANCELED -> "Edición cancelada"
                    else -> ""
                }

                if (resultMessage.isNotEmpty()) {
                    Text(
                        text = resultMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {


                Button(
                    onClick = {
                        navController.navigate("edit")
                    },
                    modifier = Modifier.width(220.dp)
                ) {
                    Text(text = "Editar película")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        navController.navigate("list") {
                            popUpTo("list") {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    },
                    modifier = Modifier.width(220.dp)
                ) {
                    Text(text = "Volver")
                }
            }
        }
    }
}

@Composable
fun FilmInfoText(label: String, value: String) {
    Text(
        text = buildAnnotatedString {
            withStyle(
                style = SpanStyle(fontWeight = FontWeight.Bold)
            ) {
                append("$label: ")
            }

            append(value)
        },
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}

fun abrirImdb(url: String, context: Context) {
    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse(url)
    }

    context.startActivity(intent)
}