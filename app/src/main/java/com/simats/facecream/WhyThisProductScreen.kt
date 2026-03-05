package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WhyThisProductScreen(onBack: () -> Unit, onHowToUse: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
                .padding(bottom = 80.dp)
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color(0xFFF5F5F5), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "Why This Product?",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
            }
            
            Text(
                text = "AI-powered recommendation explained",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 56.dp) // Align with title text
            )

            HorizontalDivider(modifier = Modifier.padding(top = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            Spacer(modifier = Modifier.height(24.dp))

            // Match Score Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFA020F0), Color(0xFFE040FB))
                        )
                    )
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "96%",
                        fontSize = 60.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Overall Match Score",
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Based on your skin analysis, profile, and preferences",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Reason Cards
            WhyCard(
                icon = Icons.Default.Lightbulb, // Using LightBulb as proxy for target/focus
                iconBg = Color(0xFFE1BEE7), // Light purple
                iconTint = Color(0xFF8E24AA),
                title = "Matches Your Skin Type",
                description = "Formulated specifically for combination skin with balanced hydration",
                percentage = 0.98f,
                percentText = "98%"
            )

            WhyCard(
                icon = Icons.Default.FavoriteBorder,
                iconBg = Color(0xFFF8BBD0),
                iconTint = Color(0xFFC2185B),
                title = "Addresses Your Concerns",
                description = "Targets dryness, fine lines, and uneven texture effectively",
                percentage = 0.95f,
                percentText = "95%"
            )

             WhyCard(
                icon = Icons.Default.ThumbUp, // Using ThumbUp as proxy for ribbon/preference
                iconBg = Color(0xFFE1BEE7),
                iconTint = Color(0xFF8E24AA),
                title = "Meets Your Preferences",
                description = "Natural, cruelty-free, and paraben-free formula",
                percentage = 0.92f,
                percentText = "92%"
            )

             WhyCard(
                icon = Icons.Default.TrendingUp,
                iconBg = Color(0xFFE3F2FD),
                iconTint = Color(0xFF1976D2),
                title = "Proven Results",
                description = "94% of users saw improvement within 4 weeks",
                percentage = 0.94f,
                percentText = "90%" 
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Bottom Button
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White)
                .padding(24.dp)
                .shadow(elevation = 16.dp, spotColor = Color.Black.copy(alpha = 0.05f))
        ) {
            Button(
                onClick = onHowToUse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("How to Use", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun WhyCard(icon: ImageVector, iconBg: Color, iconTint: Color, title: String, description: String, percentage: Float, percentText: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(iconBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = iconTint, modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(description, fontSize = 14.sp, color = Color(0xFF616161), lineHeight = 20.sp)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                 LinearProgressIndicator(
                    progress = { percentage },
                    modifier = Modifier
                        .weight(1f)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = iconTint, // Use the icon tint color for progress bar
                    trackColor = Color(0xFFEEEEEE)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(percentText, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = iconTint)
            }
        }
    }
}
