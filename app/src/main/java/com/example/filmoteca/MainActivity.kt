package com.example.filmoteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.filmoteca.ui.theme.FilmotecaTheme
import com.example.filmoteca.navigation.Navigation
import android.util.Log
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.filmoteca.viewmodel.AuthViewModel
import com.example.filmoteca.viewmodel.FilmViewModel
import com.google.firebase.FirebaseApp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val firebaseApp = FirebaseApp.initializeApp(this)

        if (firebaseApp != null) {
            Log.d("FirebaseCheck", "Firebase inicializado correctamente")
        } else {
            Log.e("FirebaseCheck", "Firebase no se ha inicializado")
        }

        enableEdgeToEdge()
        setContent {
            FilmotecaTheme {
                val filmViewModel: FilmViewModel = viewModel()
                val authViewModel: AuthViewModel = viewModel()

                Navigation(filmViewModel,authViewModel)
            }
        }
    }
}
