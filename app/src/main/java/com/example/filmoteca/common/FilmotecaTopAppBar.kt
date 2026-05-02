package com.example.filmoteca.common

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmotecaTopAppBar(
    title: String,
    canNavigateBack: Boolean = false,
    onBackClick: () -> Unit = {},
    showMenu: Boolean = false,
    onAddFilmClick: () -> Unit = {},
    onAboutClick: () -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
    ), title = {
        Text(text = title)
    },
        // BOTON FLECHA ATRÁS
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(
                    onClick = onBackClick
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBackIosNew, contentDescription = "Atrás"
                    )
                }
            }
        }, actions = {
            if (showMenu) {//BOTON MENU HAMBURGUESA
                IconButton(
                    onClick = {
                        expanded = true
                    }) {
                    Icon(
                        imageVector = Icons.Filled.Menu, contentDescription = "Menú de opciones"
                    )
                }
                //DROP MENU OPCIONES
                DropdownMenu(
                    expanded, onDismissRequest = {
                        expanded = false
                    }) {
                    DropdownMenuItem( //OPCIÓN AÑADIR PELICULA
                        text = {
                            Text(text = "Añadir pelicula")
                        }, leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Botón añadir película"
                            )
                        }, onClick = {
                            expanded = false
                            onAddFilmClick()
                        })
                    DropdownMenuItem( //OPCIÓN "ACERCA DE"
                        text = {
                            Text(text = "Acerca de")
                        }, leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "Opción acerca de autor"
                            )
                        }, onClick = {
                            expanded = false
                            onAboutClick()
                        }
                    )
                }
            }
        }
    )
}