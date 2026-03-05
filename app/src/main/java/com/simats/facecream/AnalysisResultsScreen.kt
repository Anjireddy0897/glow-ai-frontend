package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.simats.facecream.network.AnalysisResponse

@Composable
fun AnalysisResultsScreen(
    results: AnalysisResponse?,
    onViewScore: () -> Unit, 
    onBackHome: () -> Unit, 
    onTakeNewPhoto: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "Analysis Results",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1C1E)
            )
            
            Text(
                text = "Here's what our AI found about your skin",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (results != null) {
                ResultCard(
                    icon = Icons.Default.BugReport,
                    iconColor = Color(0xFFFF5722),
                    title = "Primary Issue",
                    value = results.issue?.replaceFirstChar { it.uppercase() } ?: "Unknown",
                    status = "Detected with ${results.confidence} confidence"
                )
                
                ResultCard(
                    icon = Icons.Default.Face,
                    iconColor = Color(0xFF9C27B0),
                    title = "Skin Type",
                    value = results.skinType?.replaceFirstChar { it.uppercase() } ?: "Unknown",
                    status = "Inferred from analysis"
                )

                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Recommendations",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                results.recommendation?.forEach { rec ->
                    RecommendationTip(text = rec)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            } else {
                Text("No analysis results available.", color = Color.Red)
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onViewScore,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF03A9F4))
            ) {
                Text("View Skin Health Score", fontSize = 16.sp, color = Color.White)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            OutlinedButton(
                onClick = onTakeNewPhoto,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF03A9F4))
            ) {
                Text("Take New Photo", fontSize = 16.sp, color = Color(0xFF03A9F4))
            }

            Spacer(modifier = Modifier.height(12.dp))
            
            OutlinedButton(
                onClick = onBackHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF03A9F4))
            ) {
                Text("Back to Home", fontSize = 16.sp, color = Color(0xFF03A9F4))
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ResultCard(icon: ImageVector, iconColor: Color, title: String, value: String, status: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconColor.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor)
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(text = title, fontSize = 14.sp, color = Color.Gray)
                Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = status, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun RecommendationTip(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFE3F2FD))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            color = Color(0xFF0D47A1),
            fontSize = 14.sp,
            lineHeight = 20.sp
        )
    }
}
