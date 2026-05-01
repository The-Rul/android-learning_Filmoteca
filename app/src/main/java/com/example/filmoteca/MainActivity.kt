package com.example.filmoteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.filmoteca.ui.theme.FilmotecaTheme
import android.content.Context
import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FilmotecaTheme {
                AboutScreen()
            }
        }
    }
}

@Composable
fun AboutScreen() {
    val context = LocalContext.current
    val notImplementedMessage = stringResource(R.string.not_implemented)

    Column(
        modifier = Modifier
            .fillMaxSize()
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
                    showToast(context, mensaje = notImplementedMessage)
                },
                modifier = Modifier.width(150.dp)
            ) {
                Text(text = stringResource(R.string.go_to_website))
            }

            Button(
                onClick = {
                    showToast(context, mensaje = notImplementedMessage)
                },
                modifier = Modifier.width(150.dp)
            ) {
                Text(text = stringResource(R.string.get_support))
            }
        }
        Row {
            Button(
                onClick = {
                    showToast(context, mensaje = notImplementedMessage)
                },
                modifier = Modifier.width(150.dp)
            ) {
                Text(text = stringResource(R.string.go_to_website))
            }
        }
    }
}

fun showToast(context: Context, mensaje: String) {
    Toast.makeText(
        context,
        mensaje,
        Toast.LENGTH_SHORT
    ).show()
}