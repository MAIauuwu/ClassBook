package com.duoc.appreserva.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {

    var isLogged = mutableStateOf(false)
        private set

    var loginError = mutableStateOf<String?>(null)
        private set

    fun login(email: String, password: String) {
        val validEmail = "mau.ramirezn@duocuc.cl"
        val validPasswordPrefix = "12345678!"
        val specialChars = "[!@#$%^&*(),.?\":{}|<>]".toRegex()

        if (email != validEmail) {
            loginError.value = "Correo electrónico incorrecto"
            return
        }

        if (!password.startsWith(validPasswordPrefix) || !password.contains(specialChars)) {
            if (!password.contains(specialChars)) {
                loginError.value = "La contraseña debe tener al menos un carácter especial (ej: !)"
            } else {
                loginError.value = "Contraseña incorrecta"
            }
            return
        }

        isLogged.value = true
        loginError.value = null
    }

    fun logout() {
        isLogged.value = false
        loginError.value = null
    }
}
