package com.duoc.appreserva.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Profesor(
    val id: Int,
    val nombre: String,
    val asignatura: String,
    val modalidad: String,
    val rating: Int
) : Parcelable