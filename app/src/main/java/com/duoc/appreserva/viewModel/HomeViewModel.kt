package com.duoc.appreserva.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.duoc.appreserva.model.RetrofitClient
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    var advice = mutableStateOf("Cargando consejo del día...")
        private set

    init {
        fetchAdvice()
    }

    fun fetchAdvice() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getDailyAdvice()
                advice.value = response.slip.advice
            } catch (e: Exception) {
                advice.value = "Mantén la calma y sigue estudiando."
            }
        }
    }
}
