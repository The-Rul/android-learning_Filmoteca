package com.example.filmoteca.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.filmoteca.models.Film
import com.example.filmoteca.repository.FilmRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.content.Context
import android.net.Uri

/**
 * ViewModel que gestiona la lógica de la aplicación relacionada con las peliculas
 *.
 * Se comunica con el repositorio, intermediar,  para realizar operaciones en Firestore.
 */

class FilmViewModel : ViewModel() {

    // Instancia de nuestro respositorio que maneja las operaciones con Firestore.
    private val repository = FilmRepository()

    //_films almacena la lista de pelis de forma interna y permite modificacion
    private val _films = MutableStateFlow<List<Film>>(emptyList())

    // expone las pelis a la UI sin permitier modificacion directas
    val films: StateFlow<List<Film>> get() = _films

    // Variable para decir  ala app que estamos en estado de cargo
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading

    // recoge la info del error de firestor
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> get() = _errorMessage

    // activa la escucha de cambios
    init {
        listenToFilms()
    }


    /**
     * Sube una imagen tomada por el usuario.
     */
    fun uploadFilmImage(
        film: Film,
        imageUri: Uri,
        context: Context
    ) {
        viewModelScope.launch {
            try {
                _errorMessage.value = null

                repository.uploadFilmImageAndUpdateFilm(
                    film = film,
                    imageUri = imageUri,
                    context = context
                )
            } catch (exception: Exception) {
                _errorMessage.value = "Error al subir la imagen de la película."
            }
        }
    }
    /**
     * Escucha de cambios en la colección de Films en tiempo reas, UI se actualiza
     */
    fun listenToFilms() {
        repository.listenToFilmsUpdates { updatedFilms ->
            _films.value = updatedFilms
        }
    }

    fun loadFilms() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _films.value = repository.getFilms()
            } catch (exception: Exception) {
                _errorMessage.value = "Error al cargar películas."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addFilm(film: Film) {
        viewModelScope.launch {
            try {
                repository.addFilm(film)
            } catch (exception: Exception) {
                _errorMessage.value = "Error al añadir la película."
            }
        }
    }

    fun updateFilm(film: Film) {
        viewModelScope.launch {
            try {
                repository.updateFilm(film)
            } catch (exception: Exception) {
                _errorMessage.value = "Error al actualizar la película."
            }
        }
    }

    fun deleteFilm(filmId: String) {
        viewModelScope.launch {
            try {
                repository.deleteFilm(filmId)
            } catch (exception: Exception) {
                _errorMessage.value = "Error al eliminar la película."
            }
        }
    }

    fun addExampleFilms() {
        viewModelScope.launch {
            try {
                repository.addExampleFilms()
            } catch (exception: Exception) {
                _errorMessage.value = "Error al añadir películas de ejemplo."
            }
        }
    }

    fun deleteSelectedFilms(selectedFilms: List<Film>){
        viewModelScope.launch {
            repository.deleteMultipleFilms(selectedFilms)
            fetchFilms()
        }
    }

    /**
     * Recupera la lista de hábitos desde Firestore y actualiza `_habits`.
     * Se ejecuta dentro de `viewModelScope.launch` para evitar bloquear la UI.
     */
    private fun fetchFilms() {
        viewModelScope.launch {
            _films.value = repository.getFilms()
        }
    }

    /**
     * Añade una pelicula por defecto
     */
    fun addDefaultFilm() {
        val film = Film(
            title = "Nueva película",
            director = "Director desconocido",
            imageName = "sleepy_hollow_posters",
            comments = "Sin comentarios.",
            format = Film.FORMAT_DVD,
            genre = Film.GENRE_ACTION,
            imdbUrl = "https://www.imdb.com",
            year = 1999
        )

        viewModelScope.launch {
            repository.addFilm(film)
        }
    }

    fun clearFilms() {
        _films.value = emptyList()
    }
}