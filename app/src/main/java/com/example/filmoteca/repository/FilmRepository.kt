package com.example.filmoteca.repository

import android.util.Log
import com.example.filmoteca.models.Film
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

/**
 * Repository maneja las operaciones relacionadas con las peliculas en Firestor.
 *
 * Actua de capa intermedia entre datos y ViewModel
 */
class FilmRepository {

    //Obtiene instancia de la Firestore
    private val db = FirebaseFirestore.getInstance()

    //Referencia a la coleccion de Firestore
    private val filmsCollection = db.collection("films")

    /**
     * Agrega una nueva pelicula a Firestor.
     * Suspend: la funcion se ejecuta en un hilo de fondo sin bloquear UI
     */
    suspend fun addFilm(film: Film) {
        val newDocument = filmsCollection.document()
        val filmWithId = film.copy(id = newDocument.id)
        newDocument.set(filmWithId).await()
    }

    /**
     * Actualiza una peli existente.
     * set() sobrescrbe los datos en Firestor con la nueva info.
     */
    suspend fun updateFilm(film: Film) {
        if (film.id.isNotBlank()) {
            filmsCollection.document(film.id).set(film).await()
        }
    }

    /**
     * Elimina una peli por id
     */
    suspend fun deleteFilm(filmId: String) {
        if (filmId.isNotBlank()) {
            filmsCollection.document(filmId).delete().await()
        }
    }
    /**
     * Elimina varias pelis
     */

    suspend fun deleteMultipleFilms(films: List<Film>){
        val batch = db.batch()
        films.forEach{film ->
            film.id.let { filmId ->
                batch.delete(filmsCollection.document(filmId))
            }
        }
        try {
            batch.commit().await() // Ejecuta la eliminación de todos los hábitos en una sola operación
            Log.i("FilmRepository", "Peliculas eliminados correctamente de Firestore")
        } catch (e: Exception) {
            Log.e("FilmRepository", "Error al eliminar Peliculas: ${e.message}")
        }
    }

    /**
     * Recupera todos las peliculas almacenados en Firestor y los devuelve como una lista
     *
     * await() usado para esperar a Firestor devuelva datos antes de continuar.
     * Si hay error lista vacia
     */
    suspend fun getFilms(): List<Film> {
        return try {
            val snapshot = filmsCollection.get().await()

            snapshot.documents.mapNotNull { document ->
                document.toObject(Film::class.java)?.copy(id = document.id)
            }
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al obtener películas: ${exception.message}")
            emptyList()
        }
    }

    /**
     * Escucha cambios en tiempo real en la colecion de Firestore.
     * Si se detecta un cambio la lista de pelis se actualiza y se pasa callback.
     */
    fun listenToFilmsUpdates(onUpdate: (List<Film>) -> Unit) {
        filmsCollection.addSnapshotListener { snapshot, exception ->
            if (exception != null) {
                Log.e("FilmRepository", "Error al escuchar películas: ${exception.message}")
                return@addSnapshotListener
            }

            val films = snapshot?.documents?.mapNotNull { document ->
                document.toObject(Film::class.java)?.copy(id = document.id)
            } ?: emptyList()

            onUpdate(films) // Llamada al callback
        }
    }

    /**
     * Agrega múltiples hábitos en una sola operación usando `WriteBatch`.
     * Esto optimiza el rendimiento al reducir el número de peticiones individuales a Firestore.
     */
    suspend fun addMultipleFilms(films: List<Film>) {
        val batch = db.batch() // Crea un batch para realizar múltiples operaciones en una sola transacción

        films.forEach { habit ->
            val newDocRef = filmsCollection.document() // Crea un nuevo ID para cada pelicula
            batch.set(newDocRef, habit.copy(id = newDocRef.id)) // Guarda la pelicula con su nuevo ID
        }

        try {
            batch.commit().await() // Ejecuta la operación en Firestore
            Log.i("FilmRepository", " peliculas añadidos correctamente a Firestore")
        } catch (e: Exception) {
            Log.e("FilmRepository", "Error al añadir peliculas: ${e.message}")
        }
    }

    suspend fun addExampleFilms() {
        val examples = listOf(
            Film(
                title = "El padrino",
                director = "Francis Ford Coppola",
                year = 1972,
                genre = Film.GENRE_DRAMA,
                format = Film.FORMAT_BLURAY,
                imdbUrl = "https://www.imdb.com/title/tt0068646/",
                comments = "Película clásica sobre la familia Corleone.",
                imageName = "el_padrino_posters"
            ),
            Film(
                title = "Matrix",
                director = "Lana Wachowski, Lilly Wachowski",
                year = 1999,
                genre = Film.GENRE_SCIFI,
                format = Film.FORMAT_DIGITAL,
                imdbUrl = "https://www.imdb.com/title/tt0133093/",
                comments = "Ciencia ficción, realidad simulada y acción.",
                imageName = "matrix_posters"
            ),
            Film(
                title = "Interstellar",
                director = "Christopher Nolan",
                year = 2014,
                genre = Film.GENRE_SCIFI,
                format = Film.FORMAT_DVD,
                imdbUrl = "https://www.imdb.com/title/tt0816692/",
                comments = "Viajes espaciales, tiempo y supervivencia humana.",
                imageName = "interstellar_posters"
            )
        )

        examples.forEach { film ->
            addFilm(film)
        }
    }
}