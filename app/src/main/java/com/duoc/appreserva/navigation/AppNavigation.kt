package com.duoc.appreserva.navigation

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

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    val navController = rememberNavController()
    val reservas = remember { mutableStateListOf<Reserva>() }
    
    // Obtenemos el error del ViewModel para pasarlo a la vista
    val loginError by authViewModel.loginError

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

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginView(
                onLogin = { email, pass ->
                    authViewModel.login(email, pass)
                    if (authViewModel.isLogged.value) {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                },
                onRegister = { /* Lógica de registro */ },
                error = loginError // Pasamos el error aquí
            )
        }

        composable("home") {
            HomeView(
                reservas = reservas,
                onSearch = { category ->
                    val route = if (category != null) "search?category=$category" else "search"
                    navController.navigate(route)
                },
                onToggleTheme = onToggleTheme,
                onLogout = {
                    authViewModel.logout()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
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
