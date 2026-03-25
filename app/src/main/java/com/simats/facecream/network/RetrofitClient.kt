package com.simats.facecream.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Corrected IP based on Postman history (192.168.3.48)
    // If using Emulator, remember to use http://10.0.2.2:5000/
    private const val BASE_URL = "http://192.168.168.48:5000/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
