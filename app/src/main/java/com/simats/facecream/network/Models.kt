package com.simats.facecream.network

import com.google.gson.annotations.SerializedName

data class AuthRequest(
    val email: String,
    val password: String,
    @SerializedName("confirm_password") val confirmPassword: String? = null,
    @SerializedName("full_name") val fullName: String? = null,
    val age: Int? = null,
    val gender: String? = null
)

data class SurveyRequest(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("skin_type") val skinType: String,
    val concerns: List<String>,
    val sensitivity: String,
    val climate: String,
    val ingredients: List<String>,
    @SerializedName("restrictions") val allergies: List<String>
)

data class SurveyResponse(
    val status: String?,
    @SerializedName("skin_score") val skinScore: Int?
)

data class RecommendationResponse(
    val product: String?,
    @SerializedName("skin_score") val skinScore: Int?,
    val message: String?
)

data class RecommendProductRequest(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("skin_score") val skinScore: Int
)

data class ForgotPasswordRequest(
    val email: String
)

data class AnalysisResponse(
    val issue: String?,
    @SerializedName("skin_type") val skinType: String?,
    val confidence: String?,
    val recommendation: List<String>?
)
