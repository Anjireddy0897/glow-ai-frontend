package com.simats.facecream

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.simats.facecream.ui.theme.FacecreamTheme

class OnboardingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FacecreamTheme {
                val navController = rememberNavController()
                OnboardingNavigation(navController) {
                    // When onboarding is finished, go to MainActivity
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
            }
        }
    }
}

@Composable
fun OnboardingNavigation(navController: NavHostController, onFinish: () -> Unit) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onTimeout = {
                navController.navigate("welcome") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }
        composable("welcome") {
            WelcomeScreen(
                onNext = { navController.navigate("analysis") }, // Navigate to AI Skin Analysis
                onLogin = { navController.navigate("login") }
            )
        }
        composable("login") {
            LoginScreen(
                onLogin = onFinish, // Login navigates to Home (MainActivity)
                onSignUp = { navController.navigate("signup") },
                onForgotPassword = { navController.navigate("forgot_password") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("forgot_password") {
            ForgotPasswordScreen(
                onSendLink = { navController.navigate("reset_success") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("reset_success") {
            PasswordResetSuccessScreen(
                onBackToLogin = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onResend = { navController.navigate("forgot_password") }
            )
        }
        composable("analysis") {
            AnalysisScreen(
                onNext = { navController.navigate("results") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("results") {
            PersonalizedResultsScreen(
                onGetStarted = { navController.navigate("signup") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("signup") {
            CreateAccountScreen(
                onSignUp = { navController.navigate("skin_type") }, // Sign up navigates to Survey (Skin Type)
                onLogin = { navController.navigate("login") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("skin_type") {
            SkinTypeScreen(
                onContinue = { navController.navigate("skin_concerns") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("skin_concerns") {
            SkinConcernsScreen(
                onContinue = { navController.navigate("skin_sensitivity") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("skin_sensitivity") {
            SkinSensitivityScreen(
                onContinue = { navController.navigate("climate_location") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("climate_location") {
            ClimateLocationScreen(
                onContinue = { navController.navigate("ingredient_preferences") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("ingredient_preferences") {
            IngredientPreferencesScreen(
                onContinue = { navController.navigate("allergies_restrictions") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("allergies_restrictions") {
            AllergiesRestrictionsScreen(
                onComplete = { _ -> onFinish() },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
