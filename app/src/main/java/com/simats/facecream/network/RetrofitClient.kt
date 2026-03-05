package com.simats.facecream.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // 10.0.2.2 is the alias for your computer's localhost in the Android Emulator
    // Use your actual computer IP (e.g., 192.168.x.x) if testing on a real device
    private const val BASE_URL = "http://10.218.114.48:5000/"
    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
