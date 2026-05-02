package com.example.filmoteca.repository

import android.content.Context
import android.net.Uri
import android.util.Log
import com.example.filmoteca.models.Film
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

/**
 * Repository maneja las operaciones relacionadas con las películas en Firestore.
 *
 * Actúa de capa intermedia entre datos y ViewModel.
 */
class FilmRepository {

    // Instancia de Firestore
    private val db = FirebaseFirestore.getInstance()

    // Instancia de Firebase Storage para guardar imágenes
    private val storage = FirebaseStorage.getInstance()

    // Instancia de FirebaseAuth para obtener el usuario actual
    private val auth = FirebaseAuth.getInstance()

    // Colección de películas del usuario autenticado
    private fun getUserFilmsCollection() =
        auth.currentUser?.let { user ->
            db.collection("usuarios")
                .document(user.uid)
                .collection("films")
        }

    /**
     * Sube una imagen a Firebase Storage y actualiza la película en Firestore.
     */
    suspend fun uploadFilmImageAndUpdateFilm(
        film: Film,
        imageUri: Uri,
        context: Context
    ): String? {
        val collection = getUserFilmsCollection() ?: return null
        val userId = auth.currentUser?.uid ?: return null

        return try {
            val fileName = "film_${film.id}_${System.currentTimeMillis()}.jpg"

            val storageRef = storage.reference
                .child("usuarios")
                .child(userId)
                .child("films")
                .child(film.id)
                .child(fileName)

            storageRef.putFile(imageUri).await()

            val downloadUrl = storageRef.downloadUrl.await().toString()

            val updatedFilm = film.copy(imageUrl = downloadUrl)

            collection
                .document(film.id)
                .set(updatedFilm)
                .await()

            Log.i("FilmRepository", "Imagen subida correctamente: $downloadUrl")

            downloadUrl
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al subir imagen: ${exception.message}")
            null
        }
    }

    /**
     * Agrega una nueva película a Firestore dentro de la colección del usuario.
     */
    suspend fun addFilm(film: Film): String? {
        val collection = getUserFilmsCollection() ?: return null

        val newDocument = collection.document()
        val filmWithId = film.copy(id = newDocument.id)

        return try {
            newDocument.set(filmWithId).await()
            Log.i("FilmRepository", "Película añadida correctamente: ${newDocument.id}")
            newDocument.id
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al añadir película: ${exception.message}")
            null
        }
    }

    /**
     * Actualiza una película existente en la colección del usuario.
     */
    suspend fun updateFilm(film: Film) {
        val collection = getUserFilmsCollection() ?: return

        if (film.id.isNotBlank()) {
            try {
                collection.document(film.id).set(film).await()
                Log.i("FilmRepository", "Película actualizada correctamente: ${film.id}")
            } catch (exception: Exception) {
                Log.e("FilmRepository", "Error al actualizar película: ${exception.message}")
            }
        }
    }

    /**
     * Elimina una película por ID dentro de la colección del usuario.
     */
    suspend fun deleteFilm(filmId: String) {
        val collection = getUserFilmsCollection() ?: return

        if (filmId.isNotBlank()) {
            try {
                collection.document(filmId).delete().await()
                Log.i("FilmRepository", "Película eliminada correctamente: $filmId")
            } catch (exception: Exception) {
                Log.e("FilmRepository", "Error al eliminar película: ${exception.message}")
            }
        }
    }

    /**
     * Elimina varias películas seleccionadas usando WriteBatch.
     */
    suspend fun deleteMultipleFilms(films: List<Film>) {
        val collection = getUserFilmsCollection() ?: return

        val batch = db.batch()

        films.forEach { film ->
            if (film.id.isNotBlank()) {
                batch.delete(collection.document(film.id))
            }
        }

        try {
            batch.commit().await()
            Log.i("FilmRepository", "Películas eliminadas correctamente de Firestore")
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al eliminar películas: ${exception.message}")
        }
    }

    /**
     * Recupera todas las películas del usuario autenticado.
     */
    suspend fun getFilms(): List<Film> {
        val collection = getUserFilmsCollection() ?: return emptyList()

        return try {
            val snapshot = collection.get().await()

            snapshot.documents.mapNotNull { document ->
                document.toObject(Film::class.java)?.copy(id = document.id)
            }
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al obtener películas: ${exception.message}")
            emptyList()
        }
    }

    /**
     * Escucha cambios en tiempo real en la colección de películas del usuario.
     */
    fun listenToFilmsUpdates(onUpdate: (List<Film>) -> Unit) {
        val collection = getUserFilmsCollection()

        if (collection == null) {
            onUpdate(emptyList())
            return
        }

        collection.addSnapshotListener { snapshot, exception ->
            if (exception != null) {
                Log.e("FilmRepository", "Error al escuchar películas: ${exception.message}")
                return@addSnapshotListener
            }

            val films = snapshot?.documents?.mapNotNull { document ->
                document.toObject(Film::class.java)?.copy(id = document.id)
            } ?: emptyList()

            onUpdate(films)
        }
    }

    /**
     * Agrega múltiples películas en una sola operación usando WriteBatch.
     */
    suspend fun addMultipleFilms(films: List<Film>) {
        val collection = getUserFilmsCollection() ?: return

        val batch = db.batch()

        films.forEach { film ->
            val newDocRef = collection.document()
            batch.set(newDocRef, film.copy(id = newDocRef.id))
        }

        try {
            batch.commit().await()
            Log.i("FilmRepository", "Películas añadidas correctamente a Firestore")
        } catch (exception: Exception) {
            Log.e("FilmRepository", "Error al añadir películas: ${exception.message}")
        }
    }

    /**
     * Añade películas de ejemplo a la colección del usuario autenticado.
     */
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

        addMultipleFilms(examples)
    }
}