package com.simats.facecream.network

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    val status: String?,
    val message: String? = null,
    @SerializedName("user_id") val userId: Int?,
    @SerializedName("full_name") val fullName: String?,
    val id: Int?,
    val user: User?
)

data class User(
    val id: Int?,
    val userId: Int?,
    val fullName: String?
)
