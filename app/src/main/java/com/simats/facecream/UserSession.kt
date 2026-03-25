package com.simats.facecream

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class UserSession(context: Context) {
    private val prefs: SharedPreferences = context.applicationContext.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_FULL_NAME = "full_name"
        private const val KEY_EMAIL = "email"
        private const val KEY_AGE = "age"
        private const val KEY_GENDER = "gender"
        private const val KEY_PROFILE_IMAGE_URI = "profile_image_uri"
        
        private const val KEY_SKIN_TYPE = "skin_type"
        private const val KEY_SKIN_CONCERNS = "skin_concerns"
        private const val KEY_SKIN_SENSITIVITY = "skin_sensitivity"
        private const val KEY_CLIMATE = "climate"
        private const val KEY_INGREDIENTS = "ingredients"
        private const val KEY_ALLERGIES = "allergies"
        private const val KEY_SKIN_SCORE = "skin_score"
    }

    fun saveUser(userId: Int, fullName: String?, email: String?, age: Int?, gender: String?) {
        Log.d("UserSession", "Saving user session: ID=$userId, Name=$fullName")
        val editor = prefs.edit()
        editor.putInt(KEY_USER_ID, userId)
        if (fullName != null) editor.putString(KEY_FULL_NAME, fullName)
        if (email != null) editor.putString(KEY_EMAIL, email)
        if (age != null && age != -1) editor.putInt(KEY_AGE, age)
        if (gender != null) editor.putString(KEY_GENDER, gender)
        editor.commit()
    }

    fun saveProfileImageUri(uriString: String?) {
        prefs.edit().putString(KEY_PROFILE_IMAGE_URI, uriString).apply()
    }

    fun getProfileImageUri(): String? {
        return prefs.getString(KEY_PROFILE_IMAGE_URI, null)
    }

    fun saveSurveyResult(
        skinType: String,
        concerns: List<String>,
        sensitivity: String,
        climate: String,
        ingredients: List<String>,
        allergies: List<String>,
        skinScore: Int? = null
    ) {
        Log.d("UserSession", "Saving survey results locally...")
        val editor = prefs.edit()
        editor.putString(KEY_SKIN_TYPE, skinType)
        editor.putString(KEY_SKIN_CONCERNS, gson.toJson(concerns))
        editor.putString(KEY_SKIN_SENSITIVITY, sensitivity)
        editor.putString(KEY_CLIMATE, climate)
        editor.putString(KEY_INGREDIENTS, gson.toJson(ingredients))
        editor.putString(KEY_ALLERGIES, gson.toJson(allergies))
        if (skinScore != null) editor.putInt(KEY_SKIN_SCORE, skinScore)
        val success = editor.commit() // Changed to commit() for immediate save
        Log.d("UserSession", "Survey save success: $success, Stored Score: ${getSkinScore()}")
    }

    fun getUserId(): Int = prefs.getInt(KEY_USER_ID, -1)
    fun getFullName(): String? = prefs.getString(KEY_FULL_NAME, null)
    fun getEmail(): String? = prefs.getString(KEY_EMAIL, null)
    fun getAge(): Int = prefs.getInt(KEY_AGE, -1)
    fun getGender(): String? = prefs.getString(KEY_GENDER, null)
    fun getSkinScore(): Int = prefs.getInt(KEY_SKIN_SCORE, -1)
    
    fun getSkinType(): String? = prefs.getString(KEY_SKIN_TYPE, null)
    
    fun getSkinConcerns(): List<String> {
        val json = prefs.getString(KEY_SKIN_CONCERNS, null) ?: return emptyList()
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(json, type)
    }

    fun getSkinSensitivity(): String? = prefs.getString(KEY_SKIN_SENSITIVITY, null)
    fun getClimate(): String? = prefs.getString(KEY_CLIMATE, null)
    
    fun getIngredients(): List<String> {
        val json = prefs.getString(KEY_INGREDIENTS, null) ?: return emptyList()
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(json, type)
    }

    fun getAllergies(): List<String> {
        val json = prefs.getString(KEY_ALLERGIES, null) ?: return emptyList()
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(json, type)
    }

    fun clearSession() {
        prefs.edit().clear().commit()
    }

    fun isLoggedIn(): Boolean = getUserId() != -1
}
