package com.example.filmoteca.screens

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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

@Composable
fun FilmEditScreen(navController: NavHostController) {

    //Funcion interna para evitar repeticion de codigo en
    fun returnEditResult(result: Int) {
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.set("edit_result", result)

        navController.popBackStack()
    }

    Scaffold(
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Editando película",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    returnEditResult(Activity.RESULT_OK)
                },
                modifier = Modifier.width(150.dp)
            ) {
                Text(text = "Guardar")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    returnEditResult(Activity.RESULT_CANCELED)
                },
                modifier = Modifier.width(150.dp)
            ) {
                Text(text = "Cancelar")
            }
        }
    }
}