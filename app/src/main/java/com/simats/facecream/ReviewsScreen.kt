package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ReviewsScreen(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 80.dp) // Space for bottom button
        ) {
            // Header
            Row(
                modifier = Modifier.padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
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
                        text = "Reviews & Ratings",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1C1E)
                    )
                    Text(
                        text = "1,234 customer reviews",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }

            HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE))

            // Rating Summary
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF3E5F5).copy(alpha = 0.3f))
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "4.8",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(5) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFB300),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Based on 1,234 reviews",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Rating Bars
                RatingBarRow(5, 892, 1.0f)
                RatingBarRow(4, 246, 0.3f)
                RatingBarRow(3, 74, 0.1f)
                RatingBarRow(2, 12, 0.05f)
                RatingBarRow(1, 10, 0.02f)
            }

            HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE))

            // Reviews List
            Column(modifier = Modifier.padding(24.dp)) {
                ReviewItem(
                    name = "Sarah M.",
                    date = "Feb 8, 2026",
                    rating = 5,
                    comment = "Absolutely love this! My skin feels so hydrated and looks glowing.",
                    helpfulCount = 24
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
                
                ReviewItem(
                    name = "Jessica K.",
                    date = "Feb 5, 2026",
                    rating = 5,
                    comment = "Best moisturizer I've ever used. Worth every penny!",
                    helpfulCount = 18
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

                ReviewItem(
                    name = "Emily R.",
                    date = "Feb 1, 2026",
                    rating = 4,
                    comment = "Great product! Slight fragrance but doesn't irritate my sensitive skin.",
                    helpfulCount = 12
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))

                ReviewItem(
                    name = "Amanda L.",
                    date = "Jan 28, 2026",
                    rating = 5,
                    comment = "Noticed improvement in just 2 weeks. Highly recommend!",
                    helpfulCount = 30
                )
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
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("Back to Product", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun RatingBarRow(star: Int, count: Int, progress: Float) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$star",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(16.dp)
        )
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = Color(0xFF1A1C1E),
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        
        // Progress Bar
        Box(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFEEEEEE))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .background(Color(0xFFFFB300))
            )
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = "$count",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.width(30.dp)
        )
    }
}

@Composable
fun ReviewItem(name: String, date: String, rating: Int, comment: String, helpfulCount: Int) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFFE8F5E9))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text("Verified", fontSize = 10.sp, color = Color(0xFF2E7D32))
            }
        }
        
        Row(
            modifier = Modifier.padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(5) { index ->
                Icon(
                    imageVector = if (index < rating) Icons.Default.Star else Icons.Outlined.StarOutline,
                    contentDescription = null,
                    tint = Color(0xFFFFB300),
                    modifier = Modifier.size(14.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(date, fontSize = 12.sp, color = Color.Gray)
        }
        
        Text(
            text = comment,
            fontSize = 14.sp,
            color = Color(0xFF424242),
            modifier = Modifier.padding(vertical = 8.dp),
            lineHeight = 20.sp
        )
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.ThumbUp,
                contentDescription = "Helpful",
                tint = Color.Gray,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Helpful ($helpfulCount)",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
