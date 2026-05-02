package com.example.filmoteca.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _isUserLoggedIn = MutableStateFlow(auth.currentUser != null)
    val isUserLoggedIn: StateFlow<Boolean> get() = _isUserLoggedIn

    private val _authErrorMessage = MutableStateFlow<String?>(null)
    val authErrorMessage: StateFlow<String?> get() = _authErrorMessage

    fun loginUser(
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            _authErrorMessage.value = "El correo y la contraseña no pueden estar vacíos."
            onResult(false)
            return
        }

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authErrorMessage.value = null
                    _isUserLoggedIn.value = true
                    onResult(true)
                } else {
                    _authErrorMessage.value = translateErrorFirebase(task.exception)
                    onResult(false)
                }
            }
    }

    fun registerUser(
        email: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            _authErrorMessage.value = "El correo y la contraseña no pueden estar vacíos."
            onResult(false)
            return
        }

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authErrorMessage.value = null
                    _isUserLoggedIn.value = true
                    onResult(true)
                } else {
                    _authErrorMessage.value = translateErrorFirebase(task.exception)
                    onResult(false)
                }
            }
    }

    fun logoutUser() {
        auth.signOut()
        _isUserLoggedIn.value = false
        _authErrorMessage.value = null
    }

    fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }

    fun getCurrentUserEmail(): String? {
        return auth.currentUser?.email
    }

    private fun translateErrorFirebase(exception: Exception?): String {
        return when ((exception as? FirebaseAuthException)?.errorCode) {
            "ERROR_INVALID_EMAIL" -> "El correo electrónico no tiene un formato válido."
            "ERROR_WRONG_PASSWORD" -> "La contraseña es incorrecta."
            "ERROR_USER_NOT_FOUND" -> "No existe una cuenta con este correo."
            "ERROR_USER_DISABLED" -> "Esta cuenta ha sido deshabilitada."
            "ERROR_TOO_MANY_REQUESTS" -> "Has realizado demasiados intentos. Inténtalo más tarde."
            "ERROR_EMAIL_ALREADY_IN_USE" -> "Este correo ya está registrado."
            "ERROR_NETWORK_REQUEST_FAILED" -> "No se pudo conectar a la red."
            "ERROR_WEAK_PASSWORD" -> "La contraseña es demasiado débil. Usa una contraseña más segura."
            "ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL" -> "Este correo ya está registrado con otro método de inicio de sesión."
            else -> exception?.message ?: "Ocurrió un error desconocido."
        }
    }
}