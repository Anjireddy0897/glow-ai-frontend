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

data class AuthResponse(
    val status: String?,
    val message: String? = null,
    @SerializedName("user_id") val userId: Int? = null,
    val id: Int? = null,
    @SerializedName("full_name") val fullName: String? = null,
    val age: Int? = null,
    val gender: String? = null,
    val user: UserData? = null,
    val errors: Map<String, Any>? = null // Added for detailed errors
)

data class UserData(
    val id: Int?,
    @SerializedName("user_id") val userId: Int?,
    @SerializedName("full_name") val fullName: String?
)

data class SurveyRequest(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("skin_type") val skinType: String,
    val concerns: List<String>,
    val sensitivity: String,
    val climate: String,
    val ingredients: List<String>,
    @SerializedName("allergies") val allergies: List<String>
)

data class UpdateProfileRequest(
    @SerializedName("user_id") val userId: Int,
    @SerializedName("full_name") val fullName: String,
    val email: String,
    val age: Int?,
    val gender: String?
)

data class SurveyResponse(
    val status: String?,
    @SerializedName("skin_score") val skinScore: Int?
)

data class RecommendationResponse(
    val status: String?,
    @SerializedName("skin_score") val skinScore: Int?,
    @SerializedName("skin_type") val skinType: String?,
    val source: String?,
    val product: String?,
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
    val recommendation: List<String>?,
    @SerializedName("skin_score") val skinScore: Int? = null
)
