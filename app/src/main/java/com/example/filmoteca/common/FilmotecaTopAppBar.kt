package com.example.filmoteca.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.ui.text.style.TextOverflow


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmotecaTopAppBar(
    title: String,
    canNavigateBack: Boolean = false,
    onBackClick: () -> Unit = {},
    // Menú de opciones
    userEmail: String? = null,
    showMenu: Boolean = false,
    onAddFilmClick: () -> Unit = {},
    onAddExampleFilmsClick: () -> Unit = {},
    onAboutClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {},
    // Boton home
    showHomeIcon: Boolean = false,
    onHomeClick: () -> Unit = {},
    // Botón eliminar selección
    showDeleteAction: Boolean = false,
    onDeleteSelectedClick: () -> Unit = {}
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
            when {
                showHomeIcon -> {
                    Box(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(48.dp)
                            .clickable {
                                onHomeClick()
                            },
                        contentAlignment = Alignment.Center

                    ) {
                        Icon(
                            imageVector = Icons.Filled.Home,
                            contentDescription = "Ir a la pantalla principal",
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                canNavigateBack -> {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                }
            }
        }, actions = { // ACCIONES //
            if (showDeleteAction) { //BOTON BORRAR PELIS (DELETE)
                IconButton(
                    onClick = onDeleteSelectedClick
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Eliminar peliculas seleccionadas"
                    )
                }
            }

            if (showMenu) {//BOTON MENU HAMBURGUESA
                userEmail?.let { email ->
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .widthIn(max = 180.dp)
                            .padding(end = 8.dp)
                    )
                }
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
                                contentDescription = "Botón añadir película",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }, onClick = {
                            expanded = false
                            onAddFilmClick()
                        })

                    DropdownMenuItem( //AÑADIR EJEMPLOS VARIOS
                        text = {
                            Text(text = "Añadir 3 ejempolos")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Añadir películas de ejemplo",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        onClick = {
                            expanded = false
                            onAddExampleFilmsClick()
                        }
                    )

                    DropdownMenuItem( //OPCIÓN "ACERCA DE"
                        text = {
                            Text(text = "Acerca de")
                        }, leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = "Opción acerca de autor",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }, onClick = {
                            expanded = false
                            onAboutClick()
                        }
                    )

                    DropdownMenuItem( //boton log out
                        text = {
                            Text(text = "Cerrar sesión")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Logout,
                                contentDescription = "Cerrar sesión",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        onClick = {
                            expanded = false
                            onLogoutClick()
                        }
                    )
                }
            }
        }
    )
}