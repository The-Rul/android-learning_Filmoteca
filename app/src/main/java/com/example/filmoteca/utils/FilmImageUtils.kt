package com.example.filmoteca.utils

import android.content.Context
import android.content.res.Resources
import androidx.annotation.DrawableRes
import com.example.filmoteca.R
import java.text.Normalizer
import java.util.Locale

object FilmImageUtils {

    private const val POSTER_SUFFIX = "_posters"
    private const val DEFAULT_IMAGE_NAME = "default_posters"

    @DrawableRes
    private val DEFAULT_IMAGE_RES = R.drawable.ic_launcher_foreground

    /**
     * Convierte un título de película en un nombre válido para drawable y Firestore.
     *
     * Ejemplos:
     * "Matrix" -> "matrix_poster"
     * "El padrino" -> "el_padrino_poster"
     * "La vida es bella" -> "la_vida_es_bella_poster"
     */
    fun titleToPosterImageName(title: String?): String {
        val normalizedTitle = normalizeResourceName(title)

        return if (normalizedTitle.endsWith(POSTER_SUFFIX)) {
            normalizedTitle
        } else {
            "${normalizedTitle}${POSTER_SUFFIX}"
        }
    }

    /**
     * Convierte el nombre guardado en Firestore en un recurso drawable.
     *
     * Firestore:
     * imageName = "matrix_poster"
     *
     * Android busca:
     * R.drawable.matrix_poster
     */
    @DrawableRes
    fun imageNameToDrawableRes(
        context: Context,
        imageName: String?
    ): Int {
        val safeImageName = cleanImageName(imageName)

        val resourceId = context.resources.getIdentifier(
            safeImageName,
            "drawable",
            context.packageName
        )

        return if (resourceId != 0) {
            resourceId
        } else {
            DEFAULT_IMAGE_RES
        }
    }

    /**
     * Convierte un recurso drawable en el nombre que podríamos guardar en Firestore.
     *
     * R.drawable.matrix_poster -> "matrix_poster"
     */
    fun drawableResToImageName(
        context: Context,
        @DrawableRes drawableResId: Int
    ): String {
        return try {
            context.resources.getResourceEntryName(drawableResId)
        } catch (exception: Resources.NotFoundException) {
            DEFAULT_IMAGE_NAME
        }
    }

    /**
     * Limpia un nombre que viene de Firestore.
     *
     * Permite que aunque alguien escriba "matrix_poster.png",
     * lo convirtamos a "matrix_poster".
     */
    private fun cleanImageName(imageName: String?): String {
        if (imageName.isNullOrBlank()) {
            return DEFAULT_IMAGE_NAME
        }

        return imageName
            .trim()
            .removeSuffix(".png")
            .removeSuffix(".jpg")
            .removeSuffix(".jpeg")
            .removeSuffix(".webp")
            .lowercase(Locale.getDefault())
    }

    /**
     * Convierte texto libre en nombre válido para recurso Android.
     */
    private fun normalizeResourceName(text: String?): String {
        if (text.isNullOrBlank()) {
            return "unknown"
        }

        val withoutAccents = Normalizer
            .normalize(text, Normalizer.Form.NFD)
            .replace("\\p{Mn}+".toRegex(), "")

        val normalized = withoutAccents
            .lowercase(Locale.getDefault())
            .replace("[^a-z0-9]+".toRegex(), "_")
            .trim('_')

        return normalized.ifBlank { "unknown" }
    }
}