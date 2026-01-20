package com.duoc.appreserva

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.duoc.appreserva.navigation.AppNavigation
import com.duoc.appreserva.ui.theme.ClassBookTheme
import com.duoc.appreserva.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkMode by remember { mutableStateOf(false) }
            val authViewModel = remember { AuthViewModel() }

            ClassBookTheme(darkTheme = darkMode) {
                AppNavigation(
                    authViewModel = authViewModel,
                    darkMode = darkMode,
                    onToggleTheme = { darkMode = !darkMode }
                )
            }
        }
    }
}
