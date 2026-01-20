package com.duoc.appreserva.model

import retrofit2.http.GET

interface ApiService {
    @GET("advice")
    suspend fun getDailyAdvice(): AdviceResponse
}
