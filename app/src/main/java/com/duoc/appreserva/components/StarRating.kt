package com.duoc.appreserva.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StarRating(
    rating: Int,
    modifier: Modifier = Modifier,
    onRate: (Int) -> Unit
) {
    Row(modifier = modifier) {
        for (i in 1..5) {
            val isFilled = i <= rating
            IconButton(
                onClick = { onRate(i) },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = if (isFilled) Icons.Default.Star else Icons.Outlined.Star,
                    contentDescription = "Calificar con $i estrellas",
                    tint = if (isFilled) {
                        if (rating == 5) Color(0xFFFFD700) else MaterialTheme.colorScheme.primary
                    } else {
                        Color.LightGray
                    }
                )
            }
        }
    }
}
