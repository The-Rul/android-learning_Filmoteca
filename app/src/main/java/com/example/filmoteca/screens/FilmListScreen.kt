package com.example.filmoteca.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.filmoteca.common.FilmotecaTopAppBar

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    navController.navigate("data/PeliculaA")
                },
                modifier = Modifier.width(180.dp)
            ) {
                Text(text = "Ver película A")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    navController.navigate("data/PeliculaB")
                },
                modifier = Modifier.width(180.dp)
            ) {
                Text(text = "Ver película B")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    navController.navigate("about")
                },
                modifier = Modifier.width(180.dp)
            ) {
                Text(text = "Acerca de")
            }
        }
    }
}