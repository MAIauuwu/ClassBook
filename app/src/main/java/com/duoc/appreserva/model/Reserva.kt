package com.duoc.appreserva.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.time.LocalDate

@Parcelize
data class Reserva(
    val profesor: Profesor,
    val fecha: LocalDate,
    val hora: String,
    val precio: Int = 12000
) : Parcelable
