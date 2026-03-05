package com.simats.facecream

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.simats.facecream.network.AnalysisResponse
import com.simats.facecream.network.RetrofitClient
import com.simats.facecream.network.SurveyRequest
import com.simats.facecream.ui.theme.FacecreamTheme
import kotlinx.coroutines.launch
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FacecreamTheme {
                val navController = rememberNavController()
                MainNavigation(navController)
            }
        }
    }
}

@Composable
fun MainNavigation(navController: NavHostController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val userSession = remember { UserSession(context) }
    
    // Check login state dynamically
    val startDestination = if (userSession.isLoggedIn()) "home" else "welcome"
    
    // Survey State Holders
    var skinType by remember { mutableStateOf("") }
    val skinConcerns = remember { mutableStateListOf<String>() }
    var skinSensitivity by remember { mutableStateOf("") }
    var climateLocation by remember { mutableStateOf("") }
    val ingredientPreferences = remember { mutableStateListOf<String>() }

    // AI Analysis State
    var lastAnalysisResult by remember { mutableStateOf<AnalysisResponse?>(null) }

    NavHost(navController = navController, startDestination = startDestination) {
        composable("home") {
            // Re-fetch user session details whenever this screen is composed
            val userName = remember { userSession.getFullName() ?: "User" }
            val skinScore = remember { userSession.getSkinScore() }
            
            HomeScreen(
                fullName = userName,
                skinScore = if (skinScore != -1) skinScore else null,
                onAnalysisClick = { navController.navigate("skin_analysis") },
                onViewDetails = { navController.navigate("skin_health_score") },
                onRecommendationsClick = { navController.navigate("product_matches") },
                onProgressClick = { navController.navigate("progress_tracker") },
                onSurveyClick = { navController.navigate("skin_type") },
                onNotificationsClick = { navController.navigate("notifications") },
                onLogoutClick = { navController.navigate("logout") },
                onProfileClick = { navController.navigate("profile") },
                onHelpSupportClick = { navController.navigate("help_support") },
                onViewAllClick = { navController.navigate("product_matches") }
            )
        }
        
        composable("profile") { 
            ProfileScreen(
                onBack = { navController.popBackStack() }, 
                onLogout = { 
                    userSession.clearSession()
                    navController.navigate("welcome_back") { popUpTo(0) } 
                }, 
                onNotificationsClick = {}, 
                onHelpSupportClick = {}, 
                onProfileInfoClick = { navController.navigate("user_info") }
            ) 
        }
        
        composable("user_info") { UserInfoScreen(onBack = { navController.popBackStack() }) }
        composable("welcome") { WelcomeScreen(onNext = { navController.navigate("login") }, onLogin = { navController.navigate("login") }) }
        composable("welcome_back") { WelcomeBackScreen(onLogin = { navController.navigate("login") }, onSignUp = { navController.navigate("create_account") }) }
        
        composable("login") { 
            LoginScreen(
                onLogin = {
                    navController.navigate("home") {
                        popUpTo(0) { inclusive = true }
                    }
                }, 
                onSignUp = { navController.navigate("create_account") }, 
                onForgotPassword = { navController.navigate("forgot_password") }, 
                onBack = { navController.popBackStack() }
            ) 
        }
        
        composable("forgot_password") {
            ForgotPasswordScreen(
                onSendLink = { navController.navigate("password_reset_success") },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("password_reset_success") {
            PasswordResetSuccessScreen(
                onBackToLogin = { navController.navigate("welcome_back") { popUpTo(0) } },
                onResend = { navController.navigate("forgot_password") }
            )
        }

        composable("create_account") { 
            CreateAccountScreen(
                onSignUp = { 
                    // Navigate directly to home after registration
                    navController.navigate("home") {
                        popUpTo(0) { inclusive = true }
                    }
                }, 
                onLogin = { navController.navigate("login") }, 
                onBack = { navController.popBackStack() }
            ) 
        }

        // --- SURVEY SCREENS ---
        composable("skin_type") {
            SkinTypeScreen(
                onContinue = { selected ->
                    skinType = selected
                    navController.navigate("skin_concerns")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("skin_concerns") {
            SkinConcernsScreen(
                onContinue = { selected ->
                    skinConcerns.clear()
                    skinConcerns.addAll(selected)
                    navController.navigate("skin_sensitivity")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("skin_sensitivity") {
            SkinSensitivityScreen(
                onContinue = { selected ->
                    skinSensitivity = selected
                    navController.navigate("climate_location")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("climate_location") {
            ClimateLocationScreen(
                onContinue = { selected ->
                    climateLocation = selected
                    navController.navigate("ingredient_preferences")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("ingredient_preferences") {
            IngredientPreferencesScreen(
                onContinue = { selected ->
                    ingredientPreferences.clear()
                    ingredientPreferences.addAll(selected)
                    navController.navigate("allergies_restrictions")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("allergies_restrictions") {
            AllergiesRestrictionsScreen(
                onComplete = { selectedAllergies ->
                    val currentUserId = userSession.getUserId()
                    Log.d("Survey", "Submitting for UserID: $currentUserId")
                    
                    if (currentUserId != -1) {
                        scope.launch {
                            try {
                                val request = SurveyRequest(
                                    userId = currentUserId,
                                    skinType = skinType,
                                    concerns = skinConcerns.toList(),
                                    sensitivity = skinSensitivity,
                                    climate = climateLocation,
                                    ingredients = ingredientPreferences.toList(),
                                    allergies = selectedAllergies
                                )
                                
                                val response = RetrofitClient.instance.submitSurvey(request)
                                if (response.isSuccessful) {
                                    val surveyResponse = response.body()
                                    userSession.saveSurveyResult(
                                        skinType = skinType,
                                        concerns = skinConcerns.toList(),
                                        sensitivity = skinSensitivity,
                                        climate = climateLocation,
                                        ingredients = ingredientPreferences.toList(),
                                        allergies = selectedAllergies,
                                        skinScore = surveyResponse?.skinScore
                                    )
                                    
                                    Toast.makeText(context, "Profile Saved!", Toast.LENGTH_SHORT).show()
                                    // Move to Home and clear backstack
                                    navController.navigate("home") {
                                        popUpTo(0) { inclusive = true }
                                    }
                                } else {
                                    Toast.makeText(context, "Failed to save profile", Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, "Connection error", Toast.LENGTH_LONG).show()
                            }
                        }
                    } else {
                        // If user_id is -1 (placeholder from registration), we still want to go home
                        // but normally user should be logged in. 
                        // For now, navigate to home as requested.
                        navController.navigate("home") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("skin_analysis") { AISkinAnalysisScreen(onStartAnalysis = { navController.navigate("camera_access") }, onBack = { navController.popBackStack() }) }
        composable("camera_access") { CameraAccessScreen(onAllowAccess = { navController.navigate("scan_instructions") }, onBack = { navController.popBackStack() }) }
        composable("scan_instructions") { ScanInstructionsScreen(onReadyClick = { navController.navigate("face_scan") }, onBack = { navController.popBackStack() }) }
        composable("face_scan") {
            FaceScanScreen(
                onCapture = { uri ->
                    val encodedUri = URLEncoder.encode(uri.toString(), StandardCharsets.UTF_8.toString())
                    navController.navigate("captured_photo/$encodedUri")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = "captured_photo/{imageUri}",
            arguments = listOf(navArgument("imageUri") { type = NavType.StringType })
        ) { backStackEntry ->
            val imageUriString = backStackEntry.arguments?.getString("imageUri")
            val imageUri = imageUriString?.let { Uri.parse(Uri.decode(it)) }
            CapturedPhotoScreen(
                imageUri = imageUri, 
                onRetake = { navController.popBackStack() }, 
                onAnalysisComplete = { result ->
                    lastAnalysisResult = result
                    navController.navigate("analysis_results")
                }, 
                onBack = { navController.popBackStack() }
            )
        }
        composable("analysis_results") { 
            AnalysisResultsScreen(
                results = lastAnalysisResult,
                onViewScore = { navController.navigate("skin_health_score") }, 
                onBackHome = { navController.navigate("home") { popUpTo(0) } }, 
                onTakeNewPhoto = { navController.navigate("camera_access") }
            ) 
        }
        composable("product_matches") { 
            ProductMatchesScreen(
                skinType = lastAnalysisResult?.skinType,
                issue = lastAnalysisResult?.issue,
                onBack = { navController.popBackStack() }
            ) 
        }
        composable("top_recommendation") {
            TopRecommendationScreen(
                onBack = { navController.popBackStack() },
                onViewDetails = { navController.navigate("product_details") },
                onSeeAlternatives = { navController.popBackStack() }
            )
        }
        composable("product_details") {
            ProductDetailsScreen(
                onBack = { navController.popBackStack() },
                onViewIngredients = {},
                onWhyThisProduct = {},
                onHowToUse = {},
                onBuyNow = { navController.navigate("buy_now") },
                onReadReviews = {}
            )
        }
        composable("buy_now") { BuyNowScreen(onBack = { navController.popBackStack() }) }
        composable("notifications") { NotificationScreen(onBack = { navController.popBackStack() }) }
        composable("help_support") { HelpSupportScreen(onBack = { navController.popBackStack() }) }
        composable("order_history") { OrderHistoryScreen(onBack = { navController.popBackStack() }, onLeaveReview = {}, onReorder = {}) }
        composable("progress_tracker") { 
            ProgressTrackerScreen(
                onBack = { navController.popBackStack() }, 
                onViewBeforeAfter = { navController.navigate("before_after") }
            ) 
        }
        composable("before_after") {
            BeforeAfterScreen(
                onBack = { navController.popBackStack() },
                onTakeNewPhoto = { navController.navigate("camera_access") }
            )
        }
        composable("skin_health_score") { 
            val skinScore = userSession.getSkinScore()
            SkinHealthScoreScreen(
                skinScore = if (skinScore != -1) skinScore else 0,
                onBack = { navController.popBackStack() }, 
                onGetRecommendations = { navController.navigate("product_matches") }
            ) 
        }
        composable("logout") { ProfileScreen(onBack = { navController.popBackStack() }, onLogout = { userSession.clearSession(); navController.navigate("welcome_back") { popUpTo(0) } }, onNotificationsClick = {}, onHelpSupportClick = {}, onProfileInfoClick = {}, showLogoutDialogInitial = true) }
    }
}

@Composable
fun HomeScreen(fullName: String, skinScore: Int?, onAnalysisClick: () -> Unit, onViewDetails: () -> Unit, onRecommendationsClick: () -> Unit, onProgressClick: () -> Unit, onSurveyClick: () -> Unit, onNotificationsClick: () -> Unit, onLogoutClick: () -> Unit, onProfileClick: () -> Unit, onHelpSupportClick: () -> Unit, onViewAllClick: () -> Unit) {
    Scaffold(
        bottomBar = { BottomNavBar(onAnalysisClick, onProfileClick) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFF8F9FA))
        ) {
            item { HomeHeader(fullName, onNotificationsClick, onLogoutClick) }
            item { SkinScoreCard(skinScore, onViewDetails) }
            item { QuickActions(onAnalysisClick, onRecommendationsClick, onProgressClick, onSurveyClick) }
            item { TopMatchHeader(onViewAllClick) }
            items(sampleProducts) { product ->
                ProductItem(product)
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun HomeHeader(fullName: String, onNotificationsClick: () -> Unit, onLogoutClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF1976D2), Color(0xFF2196F3))
                )
            )
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {
        Column {
            Text(
                text = "Hello, ${fullName.split(" ").firstOrNull() ?: "User"}! 👋",
                color = Color.Black,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Ready for your glow-up?",
                color = Color.Black.copy(alpha = 0.8f),
                fontSize = 16.sp
            )
        }

        Row(
            modifier = Modifier.align(Alignment.TopEnd),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onNotificationsClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
            ) {
                BadgedBox(badge = { Badge { Text("3", color = Color.White) } }) {
                    Icon(Icons.Default.Notifications, "Notifications", tint = Color.Black)
                }
            }
            IconButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, "Logout", tint = Color.Black)
            }
        }
    }
}

@Composable
fun SkinScoreCard(skinScore: Int?, onViewDetails: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .offset(y = (-40).dp)
            .shadow(10.dp, RoundedCornerShape(16.dp))
            .clickable(onClick = onViewDetails),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Current Skin Score", color = Color.Black.copy(alpha = 0.6f), fontSize = 14.sp)
                Text(
                    text = if (skinScore != null) "$skinScore/100" else "--/100",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                if (skinScore != null) {
                    Text("+5 this week", color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                }
                Text(
                    text = "View Details", 
                    color = Color.Black, 
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun QuickActions(onAnalysisClick: () -> Unit, onRecommendationsClick: () -> Unit, onProgressClick: () -> Unit, onSurveyClick: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .offset(y = (-20).dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            QuickActionItem("Skin Analysis", Icons.Default.CenterFocusWeak, Modifier.weight(1f), onClick = onAnalysisClick)
            QuickActionItem("Recommendations", Icons.Default.ShoppingBag, Modifier.weight(1f), onClick = onRecommendationsClick)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            QuickActionItem("Progress", Icons.AutoMirrored.Filled.TrendingUp, Modifier.weight(1f), onClick = onProgressClick)
            QuickActionItem("Retake Survey", Icons.AutoMirrored.Filled.Assignment, Modifier.weight(1f), onClick = onSurveyClick)
        }
    }
}

@Composable
fun QuickActionItem(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(100.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE3F2FD)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = Color.Black, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
        }
    }
}

@Composable
fun TopMatchHeader(onViewAllClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Your Top Match", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text(
            text = "View All", 
            color = Color.Black, 
            fontSize = 14.sp,
            modifier = Modifier.clickable(onClick = onViewAllClick)
        )
    }
}

data class Product(val name: String, val brand: String, val price: String, val match: String)

val sampleProducts = listOf(
    Product("HydraGlow Moisturizer", "by SkinLux", "$45", "96% MATCH"),
    Product("Radiance Renewal Cream", "by DermaLux", "$52", "94% MATCH"),
    Product("Deep Hydra Boost", "by AquaGlow", "$38", "92% MATCH"),
    Product("Vitamin C Brightening", "by GlowLab", "$48", "91% MATCH")
)

@Composable
fun ProductItem(product: Product) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF5F5F5)),
                contentAlignment = Alignment.Center
            ) {
                Text("🧴", fontSize = 30.sp)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color(0xFFE3F2FD))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(product.match, color = Color.Black, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(product.brand, color = Color.Black.copy(alpha = 0.6f), fontSize = 12.sp)
                Text(product.price, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun BottomNavBar(onScanClick: () -> Unit, onProfileClick: () -> Unit) {
    Box(contentAlignment = Alignment.BottomCenter) {
        NavigationBar(
            containerColor = Color.White,
            modifier = Modifier.height(80.dp),
            tonalElevation = 8.dp
        ) {
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = { Icon(Icons.Default.Home, "Home") },
                label = { Text("Home", color = Color.Black) },
                colors = NavigationBarItemDefaults.colors(selectedIconColor = Color.Black, unselectedIconColor = Color.Black.copy(alpha = 0.4f))
            )
            
            Spacer(Modifier.width(156.dp))

            NavigationBarItem(
                selected = false,
                onClick = onProfileClick,
                icon = { Icon(Icons.Default.Person, "Profile") },
                label = { Text("Profile", color = Color.Black) },
                colors = NavigationBarItemDefaults.colors(unselectedIconColor = Color.Black.copy(alpha = 0.4f))
            )
        }
        
        IconButton(
            onClick = onScanClick,
            modifier = Modifier
                .offset(y = (-30).dp)
                .size(64.dp)
                .shadow(8.dp, CircleShape)
                .background(Color(0xFF2196F3), CircleShape)
        ) {
            Icon(Icons.Default.CenterFocusStrong, "Scan", tint = Color.White, modifier = Modifier.size(32.dp))
        }
        Text(
            "Scan",
            fontSize = 12.sp,
            color = Color.Black,
            modifier = Modifier.offset(y = (-5).dp)
        )
    }
}
