package com.duoc.appreserva.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {

    var isLogged = mutableStateOf(false)
        private set

    var loginError = mutableStateOf<String?>(null)
        private set

    fun login(email: String, password: String) {
        val validEmail = "mau.ramirez@duocuc.cl"
        val validPasswordPrefix = "12345678"
        val specialChars = "[!@#$%^&*(),.?\":{}|<>]".toRegex()

        // El usuario pidió que la contraseña sea 12345678 PERO que tenga un caracter especial.
        // Así que validaremos que sea 12345678 seguido de algún símbolo, o que simplemente lo contenga.
        // Para que sea funcional con su instrucción exacta:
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
