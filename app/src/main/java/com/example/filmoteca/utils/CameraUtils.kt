package com.example.filmoteca.utils

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.util.Log
import androidx.core.content.FileProvider
import java.io.File
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun createImageUri(context: Context): Uri? {
    return try {
        val timeStamp = SimpleDateFormat(
            "yyyyMMdd_HHmmss",
            Locale.getDefault()
        ).format(Date())

        val storageDir: File? = context.getExternalFilesDir(
            Environment.DIRECTORY_PICTURES
        )

        val file = File.createTempFile(
            "IMG_${timeStamp}_",
            ".jpg",
            storageDir
        )

        FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )
    } catch (exception: IOException) {
        Log.e("CameraUtils", "Error al crear archivo de imagen", exception)
        null
    }
}