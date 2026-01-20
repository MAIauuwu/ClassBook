package com.duoc.appreserva

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.duoc.appreserva.model.Profesor
import com.duoc.appreserva.model.Reserva
import com.duoc.appreserva.viewmodel.AuthViewModel
import com.duoc.appreserva.views.*
import com.duoc.appreserva.ui.theme.ClassBookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkMode by remember { mutableStateOf(false) }
            val authViewModel = remember { AuthViewModel() }
            val reservas = remember { mutableStateListOf<Reserva>() }

            val profesores = listOf(
                Profesor(1, "Ana Pérez", "Matemáticas", "Online", 4),
                Profesor(2, "Carlos Soto", "Física", "Presencial", 5),
                Profesor(3, "María López", "Inglés", "Online", 4),
                Profesor(4, "Juan Pérez", "Matemáticas", "Presencial", 3),
                Profesor(5, "Elena Gómez", "Química", "Online", 5),
                Profesor(6, "Roberto Díaz", "Historia", "Presencial", 4),
                Profesor(7, "Lucía Fernández", "Biología", "Online", 4),
                Profesor(8, "Andrés Morales", "Programación", "Presencial", 5)
            )

            ClassBookTheme(darkTheme = darkMode) {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    composable("login") {
                        LoginView(
                            onLogin = { email, pass ->
                                authViewModel.login(email, pass)
                                navController.navigate("home")
                            },
                            onRegister = { /* Lógica de registro */ }
                        )
                    }

                    composable("home") {
                        HomeView(
                            reservas = reservas,
                            onSearch = { category ->
                                val route = if (category != null) "search?category=$category" else "search"
                                navController.navigate(route)
                            },
                            onToggleTheme = { darkMode = !darkMode },
                            onLogout = {
                                authViewModel.logout()
                                navController.navigate("login") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(
                        route = "search?category={category}",
                        arguments = listOf(navArgument("category") { 
                            type = NavType.StringType
                            nullable = true
                            defaultValue = null 
                        })
                    ) { backStackEntry ->
                        val category = backStackEntry.arguments?.getString("category")
                        SearchView(
                            profesores = profesores, 
                            initialCategory = category,
                            onBack = { navController.popBackStack() },
                            onSelect = { profesor ->
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("profesor", profesor)
                                navController.navigate("profile")
                            }
                        )
                    }

                    composable("profile") {
                        val profesor = navController.previousBackStackEntry
                            ?.savedStateHandle
                            ?.get<Profesor>("profesor")

                        profesor?.let { p ->
                            ProfileView(
                                profesor = p, 
                                onBack = { navController.popBackStack() },
                                onAddReserva = { reserva ->
                                    reservas.add(reserva)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
