package com.duoc.appreserva.views

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duoc.appreserva.components.PrimaryButton
import com.duoc.appreserva.model.Profesor
import com.duoc.appreserva.model.Reserva
import com.duoc.appreserva.components.StarRating
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun ProfileView(
    profesor: Profesor, 
    onBack: () -> Unit,
    onAddReserva: (Reserva) -> Unit
) {
    var ratingState by remember { mutableIntStateOf(profesor.rating) }
    val today = LocalDate.now()
    var selectedDate by remember { mutableStateOf(today) }
    var selectedTime by remember { mutableStateOf("11:00") }
    var commentText by remember { mutableStateOf("") }
    
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val localeCL = remember { Locale.forLanguageTag("es-CL") }

    val times = listOf("09:00", "10:00", "11:00", "12:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00")

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                }
                Spacer(Modifier.width(16.dp))
                Text("Agendar con ${profesor.nombre}", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
        ) {
            Column(Modifier.padding(16.dp)) {
                // Sección Calendario
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            text = "${today.month.getDisplayName(TextStyle.FULL, localeCL).replaceFirstChar { it.uppercase() }} ${today.year}",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(16.dp))
                        
                        CalendarGrid(
                            selectedDate = selectedDate,
                            onDateSelected = { selectedDate = it },
                            locale = localeCL
                        )
                        
                        Spacer(Modifier.height(24.dp))
                        Text(
                            "Selecciona un horario",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            fontSize = 16.sp
                        )
                        Spacer(Modifier.height(12.dp))

                        val chunks = times.chunked(4)
                        chunks.forEach { rowTimes ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                rowTimes.forEach { time ->
                                    TimeSlot(
                                        time = time,
                                        isSelected = time == selectedTime,
                                        modifier = Modifier.weight(1f)
                                    ) { selectedTime = time }
                                }
                                repeat(4 - rowTimes.size) { Spacer(Modifier.weight(1f)) }
                            }
                            Spacer(Modifier.height(8.dp))
                        }

                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f))
                        Spacer(Modifier.height(16.dp))

                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column {
                                val diaNombre = selectedDate.dayOfWeek.getDisplayName(TextStyle.FULL, localeCL).replaceFirstChar { it.uppercase() }
                                Text("$diaNombre ${selectedDate.dayOfMonth}", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                                Text(selectedTime, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
                            }
                            Text("$12.000", fontWeight = FontWeight.Black, fontSize = 22.sp, color = MaterialTheme.colorScheme.primary)
                        }

                        Spacer(Modifier.height(24.dp))
                        PrimaryButton(
                            text = "Añadir al Carrito",
                            onClick = {
                                val nuevaReserva = Reserva(profesor, selectedDate, selectedTime)
                                onAddReserva(nuevaReserva)
                                scope.launch {
                                    snackbarHostState.showSnackbar("¡Clase añadida al carrito!")
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Sección Calificar
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(24.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Calificar a ${profesor.nombre}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        
                        Spacer(Modifier.height(12.dp))
                        StarRating(
                            rating = ratingState,
                            onRate = { newRating -> ratingState = newRating }
                        )

                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(
                            value = commentText,
                            onValueChange = { commentText = it },
                            placeholder = { Text("Escribe tu comentario...") },
                            modifier = Modifier.fillMaxWidth().height(120.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                            )
                        )

                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = {
                                if (commentText.isNotEmpty()) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Se ha enviado tu comentario correctamente")
                                        commentText = ""
                                    }
                                }
                            },
                            modifier = Modifier.align(Alignment.End),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                            enabled = commentText.isNotEmpty(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Enviar Calificación")
                            Spacer(Modifier.width(8.dp))
                            Icon(Icons.AutoMirrored.Filled.Send, null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalendarGrid(selectedDate: LocalDate, onDateSelected: (LocalDate) -> Unit, locale: Locale) {
    val yearMonth = YearMonth.from(LocalDate.now())
    val daysInMonth = yearMonth.lengthOfMonth()
    val firstOfMonth = yearMonth.atDay(1)
    val dayOfWeekOffset = firstOfMonth.dayOfWeek.value % 7

    val daysOfWeek = listOf("D", "L", "M", "X", "J", "V", "S")

    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            daysOfWeek.forEachIndexed { index, day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (index == 0 || index == 6) Color(0xFFFB7185) else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
        
        Spacer(Modifier.height(12.dp))

        val totalCells = daysInMonth + dayOfWeekOffset
        val rows = (totalCells + 6) / 7

        for (row in 0 until rows) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                for (col in 0 until 7) {
                    val cellIndex = row * 7 + col
                    val dayNum = cellIndex - dayOfWeekOffset + 1
                    
                    if (dayNum in 1..daysInMonth) {
                        val date = yearMonth.atDay(dayNum)
                        val isSelected = date == selectedDate
                        val isSunday = col == 0
                        val isSaturday = col == 6
                        
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .padding(2.dp)
                                .background(
                                    color = when {
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        isSunday || isSaturday -> Color(0xFFFB7185).copy(alpha = 0.1f)
                                        dayNum % 7 == 0 -> Color(0xFFC4B5FD).copy(alpha = 0.2f)
                                        else -> Color.Transparent
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable { onDateSelected(date) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = dayNum.toString(),
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = when {
                                    isSelected -> Color.White
                                    isSunday || isSaturday -> Color(0xFFFB7185)
                                    else -> MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    } else {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
        }
    }
}

@Composable
fun TimeSlot(time: String, isSelected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        border = if (isSelected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = time,
                fontSize = 13.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
