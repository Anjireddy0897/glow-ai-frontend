package com.simats.facecream.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("api/register/")
    suspend fun register(@Body request: AuthRequest): Response<AuthResponse>

    @POST("api/login/")
    suspend fun login(@Body request: AuthRequest): Response<AuthResponse>

    @POST("api/submit_survey/") // Changed from skin-score to api/submit_survey/
    suspend fun submitSurvey(@Body request: SurveyRequest): Response<SurveyResponse>

    @POST("api/update_profile/")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): Response<AuthResponse>

    @POST("api/recommend_products/")
    suspend fun recommendProducts(@Body request: RecommendProductRequest): Response<AuthResponse>

    @GET("api/get_recommendation/{user_id}")
    suspend fun getRecommendation(@Path("user_id") userId: Int): Response<RecommendationResponse>

    @POST("forgot-password")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<AuthResponse>

    @Multipart
    @POST("analyze")
    suspend fun analyzeImage(
        @Part image: MultipartBody.Part,
        @Part("user_id") userId: RequestBody
    ): Response<AnalysisResponse>
}
