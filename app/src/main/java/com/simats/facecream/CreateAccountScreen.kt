package com.simats.facecream

import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.simats.facecream.network.AuthRequest
import com.simats.facecream.network.AuthResponse
import com.simats.facecream.network.RetrofitClient
import kotlinx.coroutines.launch

@Composable
fun CreateAccountScreen(onSignUp: () -> Unit, onLogin: () -> Unit, onBack: () -> Unit) {
    // Colors
    val primaryBlue = Color(0xFF1E88E5)
    val lightBlue = Color(0xFF42A5F5)
    val fieldBackgroundColor = Color(0xFFF9FAFB)
    val errorColor = Color.Red
    val successColor = Color(0xFF4CAF50)

    // Form States
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    // Touched States for validation
    var isNameTouched by remember { mutableStateOf(false) }
    var isEmailTouched by remember { mutableStateOf(false) }
    var isAgeTouched by remember { mutableStateOf(false) }
    var isGenderTouched by remember { mutableStateOf(false) }
    var isPasswordTouched by remember { mutableStateOf(false) }
    var isConfirmPasswordTouched by remember { mutableStateOf(false) }

    // UI States
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val userSession = remember { UserSession(context) }

    // Validation Rules
    val nameRegex = "^[a-zA-Z\\s]{2,}\$".toRegex()
    val isNameValid = fullName.matches(nameRegex)
    
    val isAgeValid = age.isNotEmpty() && age.all { it.isDigit() } && (age.toIntOrNull() ?: 100) < 99
    
    val isEmailValid = email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    
    val isPasswordValid = password.length >= 8 &&
                          password.any { it.isUpperCase() } &&
                          password.any { it.isLowerCase() } &&
                          password.any { it.isDigit() } &&
                          password.any { !it.isLetterOrDigit() }
                          
    val isConfirmPasswordValid = confirmPassword.isNotEmpty() && confirmPassword == password
    
    val isGenderValid = gender.isNotEmpty()

    val isFormValid = isNameValid && isAgeValid && isEmailValid && isPasswordValid && isConfirmPasswordValid && isGenderValid

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .size(40.dp)
                    .shadow(2.dp, CircleShape)
                    .background(Color.White, CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Gray)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Create Account", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D1B2A))
            Text(text = "Sign up to get started with GlowAI", fontSize = 16.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))

            Spacer(modifier = Modifier.height(32.dp))

            // 1. Full Name
            Text("Full Name", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it; isNameTouched = true },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder = { Text("Enter your full name", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    if (isNameTouched) {
                        if (isNameValid) Icon(Icons.Default.CheckCircle, "Valid", tint = successColor)
                        else Icon(Icons.Default.Error, "Invalid", tint = errorColor)
                    }
                },
                isError = isNameTouched && !isNameValid,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    errorBorderColor = errorColor,
                    unfocusedContainerColor = fieldBackgroundColor,
                    focusedContainerColor = fieldBackgroundColor
                )
            )
            if (isNameTouched && !isNameValid) {
                Text(
                    text = "Name must contain only alphabets and be at least 2 characters long",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Age
            Text("Age", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = age,
                onValueChange = { 
                    if (it.isEmpty() || it.all { char -> char.isDigit() }) {
                        age = it
                        isAgeTouched = true
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder = { Text("Enter your age", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    if (isAgeTouched) {
                        if (isAgeValid) Icon(Icons.Default.CheckCircle, "Valid", tint = successColor)
                        else Icon(Icons.Default.Error, "Invalid", tint = errorColor)
                    }
                },
                isError = isAgeTouched && !isAgeValid,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    errorBorderColor = errorColor,
                    unfocusedContainerColor = fieldBackgroundColor,
                    focusedContainerColor = fieldBackgroundColor
                )
            )
            if (isAgeTouched && !isAgeValid) {
                Text(
                    text = if (age.isEmpty()) "Age is required" else "Age must be a valid number less than 99",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3. Gender Selection
            Text("Gender", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Female", "Male", "Other").forEach { option ->
                    val isSelected = gender == option
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) Color.White else fieldBackgroundColor)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) primaryBlue else if (isGenderTouched && !isGenderValid) errorColor else Color(0xFFE0E0E0),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { 
                                gender = option
                                isGenderTouched = true
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option, 
                            color = if (isSelected) primaryBlue else Color.Gray, 
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
            if (isGenderTouched && !isGenderValid) {
                Text(
                    text = "Please select a gender",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Email
            Text("Email", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; isEmailTouched = true },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder = { Text("your.email@example.com", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    if (isEmailTouched) {
                        if (isEmailValid) Icon(Icons.Default.CheckCircle, "Valid", tint = successColor)
                        else Icon(Icons.Default.Error, "Invalid", tint = errorColor)
                    }
                },
                isError = isEmailTouched && !isEmailValid,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    errorBorderColor = errorColor,
                    unfocusedContainerColor = fieldBackgroundColor,
                    focusedContainerColor = fieldBackgroundColor
                )
            )
            if (isEmailTouched && !isEmailValid) {
                Text(
                    text = "Please enter a valid email format",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 5. Password
            Text("Password", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; isPasswordTouched = true },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder = { Text("••••••••", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (isPasswordTouched) {
                            if (isPasswordValid) Icon(Icons.Default.CheckCircle, "Valid", tint = successColor)
                            else Icon(Icons.Default.Error, "Invalid", tint = errorColor)
                        }
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff, null, tint = Color.LightGray)
                        }
                    }
                },
                isError = isPasswordTouched && !isPasswordValid,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    errorBorderColor = errorColor,
                    unfocusedContainerColor = fieldBackgroundColor,
                    focusedContainerColor = fieldBackgroundColor
                )
            )
            if (isPasswordTouched && !isPasswordValid) {
                Text(
                    text = "Must be ≥ 8 chars, 1 uppercase, 1 lowercase, 1 number, 1 special char",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 6. Confirm Password
            Text("Confirm Password", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it; isConfirmPasswordTouched = true },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                placeholder = { Text("••••••••", color = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (isConfirmPasswordTouched) {
                            if (isConfirmPasswordValid) Icon(Icons.Default.CheckCircle, "Valid", tint = successColor)
                            else Icon(Icons.Default.Error, "Invalid", tint = errorColor)
                        }
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(if (confirmPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff, null, tint = Color.LightGray)
                        }
                    }
                },
                isError = isConfirmPasswordTouched && !isConfirmPasswordValid,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = primaryBlue,
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    errorBorderColor = errorColor,
                    unfocusedContainerColor = fieldBackgroundColor,
                    focusedContainerColor = fieldBackgroundColor
                )
            )
            if (isConfirmPasswordTouched && !isConfirmPasswordValid) {
                Text(
                    text = if (confirmPassword.isEmpty()) "Please confirm your password" else "Passwords do not match",
                    color = errorColor,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sign Up Button
            Button(
                onClick = {
                    isNameTouched = true
                    isAgeTouched = true
                    isGenderTouched = true
                    isEmailTouched = true
                    isPasswordTouched = true
                    isConfirmPasswordTouched = true
                    
                    if (isFormValid) {
                        isLoading = true
                        scope.launch {
                            try {
                                val request = AuthRequest(email, password, confirmPassword, fullName, age.toIntOrNull(), gender)
                                val response = RetrofitClient.instance.register(request)
                                
                                val body = response.body()
                                if (response.isSuccessful && body?.status == "success") {
                                    val userId = body.userId ?: body.id ?: body.user?.userId ?: body.user?.id
                                    if (userId != null) {
                                        userSession.saveUser(userId, fullName, email, age.toIntOrNull(), gender)
                                        Toast.makeText(context, "Welcome, $fullName!", Toast.LENGTH_SHORT).show()
                                        onSignUp()
                                    } else {
                                        userSession.saveUser(999, fullName, email, age.toIntOrNull(), gender)
                                        onSignUp()
                                    }
                                } else {
                                    val errorJson = response.errorBody()?.string()
                                    val serverRes = if (errorJson != null) Gson().fromJson(errorJson, AuthResponse::class.java) else body
                                    val errorMsg = serverRes?.message ?: (serverRes?.errors?.get("password") as? List<*>)?.firstOrNull()?.toString() ?: "Registration Failed"
                                    Toast.makeText(context, errorMsg, Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Connection error: ${e.message}", Toast.LENGTH_SHORT).show()
                            } finally {
                                isLoading = false
                            }
                        }
                    } else {
                        Toast.makeText(context, "Please fix the validation errors", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp).shadow(4.dp, RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFormValid) primaryBlue else Color.LightGray,
                    disabledContainerColor = Color.LightGray
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = !isLoading && isFormValid
            ) {
                if (isLoading) CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                else Text("Sign Up", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            // Login Button
            OutlinedButton(
                onClick = onLogin,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp).height(56.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, primaryBlue),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Login", color = primaryBlue, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
