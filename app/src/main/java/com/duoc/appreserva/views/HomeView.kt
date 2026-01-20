package com.duoc.appreserva.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.appreserva.model.Reserva
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun HomeView(
    reservas: List<Reserva>,
    onSearch: (String?) -> Unit,
    onToggleTheme: () -> Unit,
    onLogout: () -> Unit
) {
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    val localeCL = remember { Locale.forLanguageTag("es-CL") }
    var showCart by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("ClassBook", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.background(Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(Icons.Default.Settings, contentDescription = "Toggle Theme", tint = Color.White)
                    }
                    Spacer(Modifier.width(8.dp))
                    
                    // BOTÓN DE CARRITO CON BADGE (Muestra cantidad de reservas)
                    Box {
                        IconButton(
                            onClick = { showCart = true },
                            modifier = Modifier.background(Color.White.copy(alpha = 0.1f), CircleShape)
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito", tint = Color.White)
                        }
                        if (reservas.isNotEmpty()) {
                            Badge(
                                modifier = Modifier.align(Alignment.TopEnd).padding(2.dp),
                                containerColor = Color(0xFFFB7185) // Rosa Énfasis
                            ) {
                                Text(reservas.size.toString(), color = Color.White)
                            }
                        }
                    }

                    Spacer(Modifier.width(8.dp))
                    IconButton(
                        onClick = onLogout,
                        modifier = Modifier.background(Color.White.copy(alpha = 0.1f), CircleShape)
                    ) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout", tint = Color.White)
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Home, null) })
                NavigationBarItem(selected = false, onClick = { onSearch(null) }, icon = { Icon(Icons.Default.Search, null) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.DateRange, null) })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Person, null) })
            }
        }
    ) { padding ->
        // Mostrar Modal del Carrito si showCart es true
        if (showCart) {
            CartDialog(reservas = reservas, onDismiss = { showCart = false })
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text("Bienvenido/a", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Gestiona tus clases o encuentra un nuevo profesor", fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f))
            
            Spacer(Modifier.height(24.dp))

            // Tarjetas de Acceso Principal
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                MainActionCard("Calendario", Icons.Default.DateRange, Modifier.weight(1f)) { /* Navegación */ }
                Spacer(Modifier.width(12.dp))
                MainActionCard("Buscar", Icons.Default.Search, Modifier.weight(1f)) { onSearch(null) }
                Spacer(Modifier.width(12.dp))
                MainActionCard("Perfil", Icons.Default.Person, Modifier.weight(1f)) { /* Navegación */ }
            }

            Spacer(Modifier.height(32.dp))

            Text("Tu Calendario", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    val currentMonth = YearMonth.now()
                    Text(
                        text = "${currentMonth.month.getDisplayName(TextStyle.FULL, localeCL).replaceFirstChar { it.uppercase() }} ${currentMonth.year}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    
                    MiniCalendarGrid(
                        selectedDate = selectedDate,
                        onDateSelected = { selectedDate = it }
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            Text("Asignaturas", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                QuickActionCard("Matemáticas", Modifier.weight(1f)) { onSearch("Matemáticas") }
                Spacer(Modifier.width(8.dp))
                QuickActionCard("Inglés", Modifier.weight(1f)) { onSearch("Inglés") }
                Spacer(Modifier.width(8.dp))
                QuickActionCard("Física", Modifier.weight(1f)) { onSearch("Física") }
            }

            Spacer(Modifier.height(32.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Próximas Clases", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = {}) { Text("Ver todas >", color = MaterialTheme.colorScheme.secondary) }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Default.List, 
                        contentDescription = null, 
                        modifier = Modifier.size(64.dp), 
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text("No tienes clases próximas", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = { onSearch(null) }, 
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B5CF6)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Buscar Profesores", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun CartDialog(reservas: List<Reserva>, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(onClick = onDismiss) { Text("Cerrar") }
        },
        title = { Text("Mi Carrito (${reservas.size})", fontWeight = FontWeight.Bold) },
        text = {
            if (reservas.isEmpty()) {
                Text("No tienes clases reservadas aún.")
            } else {
                Column(modifier = Modifier.fillMaxWidth()) {
                    reservas.forEach { res ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Person, null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(res.profesor.nombre, fontWeight = FontWeight.Bold)
                                    Text("${res.fecha} a las ${res.hora}", fontSize = 12.sp)
                                    Text("${res.profesor.asignatura} - $${res.precio}", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Total: $${reservas.sumOf { it.precio }}",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End,
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp
                    )
                }
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun MiniCalendarGrid(selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit) {
    val yearMonth = YearMonth.now()
    val daysInMonth = yearMonth.lengthOfMonth()
    val firstOfMonth = yearMonth.atDay(1)
    val dayOfWeekOffset = firstOfMonth.dayOfWeek.value % 7

    val daysOfWeek = listOf("D", "L", "M", "X", "J", "V", "S")

    Column {
        Row(Modifier.fillMaxWidth()) {
            daysOfWeek.forEach { day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
        
        Spacer(Modifier.height(8.dp))

        val totalCells = daysInMonth + dayOfWeekOffset
        val rows = (totalCells + 6) / 7

        for (row in 0 until rows) {
            Row(Modifier.fillMaxWidth()) {
                for (col in 0 until 7) {
                    val cellIndex = row * 7 + col
                    val dayNum = cellIndex - dayOfWeekOffset + 1
                    
                    if (dayNum in 1..daysInMonth) {
                        val date = yearMonth.atDay(dayNum)
                        val isSelected = date == selectedDate
                        val isWeekend = col == 0 || col == 6
                        
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1.2f)
                                .padding(1.dp)
                                .background(
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        isWeekend -> Color(0xFFFB7185).copy(alpha = 0.1f)
                                        else -> Color.Transparent
                                    },
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { onDateSelected(date) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = dayNum.toString(),
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = when {
                                    isSelected -> Color.White
                                    isWeekend -> Color(0xFFFB7185)
                                    else -> MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun MainActionCard(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(140.dp),
        shape = RoundedCornerShape(20.dp),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFE879F9).copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color(0xFFE879F9), modifier = Modifier.size(30.dp))
            }
            Spacer(Modifier.height(12.dp))
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun QuickActionCard(title: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(45.dp),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Text(title, fontSize = 12.sp, maxLines = 1)
    }
}
