package com.duoc.appreserva.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.appreserva.model.Reserva
import androidx.lifecycle.viewmodel.compose.viewModel
import com.duoc.appreserva.viewmodel.HomeViewModel

@Composable
fun HomeView(
    reservas: List<Reserva>,
    onSearch: (String?) -> Unit,
    onToggleTheme: () -> Unit,
    onLogout: () -> Unit,
    homeViewModel: HomeViewModel = viewModel() // Inyectamos el ViewModel de la API
) {
    val advice by homeViewModel.advice

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("ClassBook", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Row {
                    IconButton(onClick = onToggleTheme) {
                        Icon(Icons.Default.Settings, null, tint = Color.White)
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.ExitToApp, null, tint = Color.White)
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Inicio") })
                NavigationBarItem(selected = false, onClick = { onSearch(null) }, icon = { Icon(Icons.Default.Search, null) }, label = { Text("Buscar") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.DateRange, null) }, label = { Text("Calendario") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Perfil") })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text("¡Bienvenido/a!", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold)
            
            // TARJETA DE API EXTERNA (Punto IE 3.1.4 de la rúbrica)
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Consejo para tu estudio (API)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "\"$advice\"",
                        fontStyle = FontStyle.Italic,
                        fontSize = 15.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Text("Asignaturas Populares", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                QuickActionCard("Matemáticas", Icons.Default.Add, Modifier.weight(1f)) { onSearch("Matemáticas") }
                Spacer(Modifier.width(8.dp))
                QuickActionCard("Inglés", Icons.Default.Email, Modifier.weight(1f)) { onSearch("Inglés") }
                Spacer(Modifier.width(8.dp))
                QuickActionCard("Física", Icons.Default.Star, Modifier.weight(1f)) { onSearch("Física") }
            }

            Spacer(Modifier.height(24.dp))
            Text("Tus Próximas Clases", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            if (reservas.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth().height(150.dp).padding(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.1f))
                ) {
                    Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                        Text("Aún no tienes clases agendadas", color = Color.Gray)
                        TextButton(onClick = { onSearch(null) }) { Text("Buscar profesor") }
                    }
                }
            } else {
                reservas.forEach { reserva ->
                    ReservaCard(reserva)
                }
            }
        }
    }
}

@Composable
fun ReservaCard(reserva: com.duoc.appreserva.model.Reserva) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(50.dp).background(MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)), Alignment.Center) {
                Text(reserva.fecha.dayOfMonth.toString(), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(reserva.profesor.nombre, fontWeight = FontWeight.Bold)
                Text("${reserva.profesor.asignatura} • ${reserva.hora}", fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun QuickActionCard(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(16.dp),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.1f))
    ) {
        Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(8.dp))
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
