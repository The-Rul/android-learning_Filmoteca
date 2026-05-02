package com.example.filmoteca.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.filmoteca.R
import androidx.navigation.NavHostController
import androidx.compose.material3.Scaffold
import com.example.filmoteca.common.FilmotecaTopAppBar
import com.example.filmoteca.components.VideoItem


@Composable
fun AboutScreen(navController: NavHostController) {
    val context = LocalContext.current
    // Vals. for messages
    val notImplementedMessage = stringResource(R.string.not_implemented)
    val emailSubject = stringResource(R.string.support_email_subject)

    Scaffold(
        topBar = {
            FilmotecaTopAppBar(
                title = "Filmoteca",
                showHomeIcon = true,
                onHomeClick = {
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.created_by),
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter = painterResource(id = R.drawable.perfil),
                contentDescription = stringResource(R.string.profile_image_description),
                modifier = Modifier.height(90.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        abrirPaginaWeb(
                            url = "https://www.google.es",
                            context = context
                        )
                    },
                    modifier = Modifier.width(150.dp)
                ) {
                    Text(text = stringResource(R.string.go_to_website))
                }

                Button(
                    onClick = {
                        mandarEmail(
                            context = context,
                            email = "eagullof@campusdigitalfp.es",
                            asunto = emailSubject
                        )
                    },
                    modifier = Modifier.width(150.dp)
                ) {
                    Text(text = stringResource(R.string.get_support))
                }
            }

            Row {
                Button(
                    onClick = {
                        navController.popBackStack()
                    },
                    modifier = Modifier.width(150.dp)
                ) {
                    Text(text = stringResource(R.string.back))
                }
            }
            VideoItem(
                videoUrl = "https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4"
            )
        }
    }
}

fun abrirPaginaWeb(url: String, context: Context) {
    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse(url)
    }

    context.startActivity(intent)
}

fun mandarEmail(context: Context, email: String, asunto: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$email")
        putExtra(Intent.EXTRA_SUBJECT, asunto)
    }

    context.startActivity(intent)
}

fun showToast(context: Context, mensaje: String) {
    Toast.makeText(
        context,
        mensaje,
        Toast.LENGTH_SHORT
    ).show()
}
