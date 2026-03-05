package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Opacity
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun HowToUseScreen(onBack: () -> Unit, onViewFullRoutine: () -> Unit) {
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
                .padding(bottom = 80.dp) // Space for bottom button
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
                    text = "How to Use",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
            }
            Text(
                text = "Step-by-step application guide",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 56.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(top = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            Spacer(modifier = Modifier.height(24.dp))

            // Steps
            StepItem(
                number = "1",
                icon = Icons.Default.Face,
                color = Color(0xFFD500F9), // Purple
                title = "Cleanse Your Face",
                description = "Start with clean, slightly damp skin"
            )
            
            StepItem(
                number = "2",
                icon = Icons.Default.Opacity,
                color = Color(0xFFD500F9),
                title = "Apply Small Amount",
                description = "Use a pea-sized amount for entire face"
            )

            StepItem(
                number = "3",
                icon = Icons.Default.PanTool,
                color = Color(0xFFD500F9),
                title = "Gentle Massage",
                description = "Massage in upward circular motions"
            )

            StepItem(
                number = "4",
                icon = Icons.Default.AccessTime,
                color = Color(0xFFD500F9),
                title = "Wait to Absorb",
                description = "Allow 2-3 minutes before makeup"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Frequency Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)), // Light Blue
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBBDEFB))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Frequency", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Use twice daily - morning and night for best results", fontSize = 14.sp, color = Color(0xFF424242))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Pro Tip Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7)), // Light Yellow
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFF59D))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Pro Tip", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Apply while skin is still slightly damp to lock in extra moisture", fontSize = 14.sp, color = Color(0xFF424242))
                }
            }
             Spacer(modifier = Modifier.height(16.dp))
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
                onClick = onViewFullRoutine,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("View Full Routine", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun StepItem(number: String, icon: ImageVector, color: Color, title: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Number Circle
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(
                    brush = androidx.compose.ui.graphics.Brush.linearGradient(
                        colors = listOf(color, color.copy(alpha = 0.7f))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(number, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        // Content Card
        Card(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5).copy(alpha = 0.3f)), // Very light purple
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
               Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
               Spacer(modifier = Modifier.width(12.dp))
               Column {
                   Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
                   Text(description, fontSize = 12.sp, color = Color.Gray)
               }
            }
        }
    }
}
