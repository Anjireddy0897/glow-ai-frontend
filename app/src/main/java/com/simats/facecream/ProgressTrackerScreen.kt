package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.border
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProgressTrackerScreen(onBack: () -> Unit, onViewBeforeAfter: () -> Unit) {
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
                .padding(bottom = 24.dp)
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
                Column {
                    Text(
                        text = "Progress Tracker",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1C1E)
                    )
                    Text(
                        text = "Your skincare journey",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            // 4 Week Progress
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CalendarToday, null, tint = Color(0xFFD500F9), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("4 Week Progress", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Chart Placeholder
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        ChartBar("Week 1", "65", 0.65f)
                        ChartBar("Week 2", "70", 0.70f)
                        ChartBar("Week 3", "74", 0.74f)
                        ChartBar("Week 4", "78", 0.78f)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Key Improvements
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.TrendingUp, null, tint = Color(0xFF2E7D32), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Key Improvements", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
            }
            Spacer(modifier = Modifier.height(16.dp))

            ImprovementCard("Hydration", "+23%", 60, 85, Color(0xFFD500F9))
            Spacer(modifier = Modifier.height(12.dp))
            ImprovementCard("Texture", "+14%", 50, 70, Color(0xFFD500F9))
            Spacer(modifier = Modifier.height(12.dp))
            ImprovementCard("Radiance", "+12%", 70, 82, Color(0xFFD500F9))
            Spacer(modifier = Modifier.height(12.dp))
            ImprovementCard("Clarity", "+13%", 55, 68, Color(0xFFD500F9))

            Spacer(modifier = Modifier.height(32.dp))

            // Tip Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF3E5F5).copy(alpha = 0.3f))
                    .border(1.dp, Color(0xFFE1BEE7), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "✨ Great progress! Keep using HydraGlow for continued improvement",
                    color = Color(0xFF7B1FA2),
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Action Buttons
            Button(
                onClick = onViewBeforeAfter,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("View Before & After", fontSize = 16.sp, color = Color.White)
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = { /* TODO: Retake Analysis */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF2196F3))
            ) {
                Text("Retake Skin Analysis", fontSize = 16.sp, color = Color(0xFF2196F3))
            }
        }
    }
}

@Composable
fun ChartBar(label: String, value: String, heightPct: Float) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
         // Bar
         Box(
            modifier = Modifier
                .width(40.dp)
                .height((150 * heightPct).dp) // Scaling factor
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .background(Color(0xFFF3E5F5).copy(alpha = 0.5f)) // Lighter background
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 10.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD500F9))
    }
}


@Composable
fun ImprovementCard(title: String, improvement: String, scoreBefore: Int, scoreNow: Int, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontSize = 16.sp, color = Color.Black)
                Text(improvement, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
            }
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Before:", fontSize = 10.sp, color = Color.Gray)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFF90A4AE)) // Grey for before
                    ) {
                         Box(modifier = Modifier.fillMaxWidth(scoreBefore / 100f).fillMaxHeight().background(Color(0xFF90A4AE)))
                    }
                    Text(scoreBefore.toString(), fontSize = 10.sp, color = Color(0xFF90A4AE), modifier = Modifier.padding(top=2.dp))

                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    
                     Text("Now:", fontSize = 10.sp, color = Color.Gray)
                     Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color(0xFFEEEEEE))
                    ) {
                        Box(
                             modifier = Modifier
                                 .fillMaxWidth(scoreNow / 100f)
                                 .fillMaxHeight()
                                 .background(
                                     brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                                         listOf(color, color.copy(alpha = 0.7f))
                                     )
                                 )
                         )
                    }
                    Text(scoreNow.toString(), fontSize = 10.sp, color = color, modifier = Modifier.padding(top=2.dp))
                }
            }
        }
    }
}
