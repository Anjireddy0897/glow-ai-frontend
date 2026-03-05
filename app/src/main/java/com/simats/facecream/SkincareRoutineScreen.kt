package com.simats.facecream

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
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SkincareRoutineScreen(onBack: () -> Unit, onViewProductDetails: () -> Unit) {
    var selectedTab by remember { mutableStateOf(RoutineTab.Morning) }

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
                    text = "Skincare Routine",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
            }
            Text(
                text = "Personalized daily routine",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 56.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(top = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            Spacer(modifier = Modifier.height(24.dp))

            // Tab Switcher
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(Color(0xFFF5F5F5), RoundedCornerShape(12.dp))
                    .padding(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TabButton(
                    text = "Morning",
                    icon = Icons.Default.WbSunny,
                    isSelected = selectedTab == RoutineTab.Morning,
                    selectedColor = Color(0xFFFFA000), // Orange
                    modifier = Modifier.weight(1f),
                    onClick = { selectedTab = RoutineTab.Morning }
                )
                TabButton(
                    text = "Night",
                    icon = Icons.Default.Bedtime,
                    isSelected = selectedTab == RoutineTab.Night,
                    selectedColor = Color(0xFF3F51B5), // Indigo
                    modifier = Modifier.weight(1f),
                    onClick = { selectedTab = RoutineTab.Night }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Steps List
            val steps = if (selectedTab == RoutineTab.Morning) morningSteps else nightSteps
            steps.forEachIndexed { index, step ->
                RoutineStepItem(
                    index = index + 1,
                    step = step,
                    color = if (selectedTab == RoutineTab.Morning) Color(0xFFFFA000) else Color(0xFF3F51B5)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Total Time Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF3E5F5).copy(alpha = 0.3f))
                    .border(1.dp, Color(0xFFA020F0).copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LightMode, // Using LightMode as proxy for generic bulb/tip
                        contentDescription = null,
                        tint = Color(0xFFA020F0).copy(alpha = 0.6f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Total time: ${if (selectedTab == RoutineTab.Morning) "35" else "45"} minutes",
                        color = Color(0xFFA020F0),
                        fontSize = 14.sp
                    )
                }
            }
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
                onClick = onViewProductDetails,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("View Product Details", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun TabButton(
    text: String,
    icon: ImageVector,
    isSelected: Boolean,
    selectedColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) selectedColor else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) Color.White else Color.Gray,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                color = if (isSelected) Color.White else Color.Gray,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun RoutineStepItem(index: Int, step: RoutineStep, color: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(index.toString(), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(step.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                Text(step.duration, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

enum class RoutineTab {
    Morning, Night
}

data class RoutineStep(val name: String, val duration: String)

val morningSteps = listOf(
    RoutineStep("Gentle Cleanser", "1 min"),
    RoutineStep("Toner", "30 sec"),
    RoutineStep("Vitamin C Serum", "1 min"),
    RoutineStep("HydraGlow Moisturizer", "2 min"),
    RoutineStep("SPF 50 Sunscreen", "1 min")
)

val nightSteps = listOf(
    RoutineStep("Oil Cleanser", "2 min"),
    RoutineStep("Gentle Cleanser", "1 min"),
    RoutineStep("Toner", "30 sec"),
    RoutineStep("Retinol Serum", "1 min"),
    RoutineStep("HydraGlow Moisturizer", "2 min"),
    RoutineStep("Eye Cream", "1 min")
)
