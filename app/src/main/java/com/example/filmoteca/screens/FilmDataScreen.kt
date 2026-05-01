package com.example.filmoteca.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import android.app.Activity
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.filmoteca.common.FilmotecaTopAppBar

@Composable
fun FilmDataScreen(navController: NavHostController, filmName: String) {

    //Traer estado de editScreen
    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle

    val editResult by savedStateHandle
        ?.getLiveData<Int>("edit_result")
        ?.observeAsState(initial = null)
        ?: remember { mutableStateOf<Int?>(null) }

    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                title = "Datos de película",
                canNavigateBack = true,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    ) {
        paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = filmName,
                style = MaterialTheme.typography.bodyLarge
            )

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
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Button(
                onClick = {
                    navController.navigate("data/Pelicula Relacionada")
                },
                modifier = Modifier.width(220.dp)
            ) {
                Text(text = "Ver película relacionada")
            }

            Spacer(modifier = Modifier.height(8.dp))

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
                Text(text = "Volver a la principal")
            }
        }
    }
}