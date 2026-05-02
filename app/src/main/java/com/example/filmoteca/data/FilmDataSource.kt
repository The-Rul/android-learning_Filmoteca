package com.example.filmoteca.data

import androidx.compose.runtime.mutableStateListOf
import com.example.filmoteca.R

object FilmDataSource {


    // Cambio a mutableStateListof para se refresque la lista
    val films = mutableStateListOf<Film>()

    init {
        val f1 = Film()
        f1.id = films.size
        f1.title = "Harry Potter y la piedra filosofal"
        f1.director = "Chris Columbus"
        f1.imageResId = R.drawable.sleepy_hollow_posters
        f1.comments = "Una aventura mágica en Hogwarts."
        f1.format = Film.FORMAT_DVD
        f1.genre = Film.GENRE_ACTION
        f1.imdbUrl = "http://www.imdb.com/title/tt0241527"
        f1.year = 2001
        films.add(f1)

        val f2 = Film()
        f2.id = films.size
        f2.title = "Regreso al futuro"
        f2.director = "Robert Zemeckis"
        f2.imageResId = R.drawable.pesadilla_antes_de_navidad_posters
        f2.comments = ""
        f2.format = Film.FORMAT_DIGITAL
        f2.genre = Film.GENRE_SCIFI
        f2.imdbUrl = "http://www.imdb.com/title/tt0088763"
        f2.year = 1985
        films.add(f2)

        val f3 = Film()
        f3.id = films.size
        f3.title = "El rey león"
        f3.director = "Roger Allers, Rob Minkoff"
        f3.imageResId = R.drawable.perfil
        f3.comments = "Una historia de crecimiento y responsabilidad."
        f3.format = Film.FORMAT_BLURAY
        f3.genre = Film.GENRE_DRAMA
        f3.imdbUrl = "http://www.imdb.com/title/tt0110357"
        f3.year = 1994
        films.add(f3)
    }
    /**
     * Elimina de la lista las películas seleccionadas y reajusta sus identificadores.
     *
     * @param selectedFilms Lista de películas que se van a eliminar.
     */
    fun deleteFilms(selectedFilms: List<Film>) {
        films.removeAll(selectedFilms)

        films.forEachIndexed { index, film ->
            film.id = index
        }
    }

    /**
     * Crea una película con datos por defecto y la añade a la lista [films].
     */
    fun addDefaultFilm() {
        val film = Film()

        film.id = films.size
        film.title = "Nueva película"
        film.director = "Director desconocido"
        film.imageResId = R.drawable.sleepy_hollow_posters
        film.comments = "Sin comentarios."
        film.format = Film.FORMAT_DVD
        film.genre = Film.GENRE_ACTION
        film.imdbUrl = "https://www.imdb.com"
        film.year = 1999

        films.add(film)
    }
}