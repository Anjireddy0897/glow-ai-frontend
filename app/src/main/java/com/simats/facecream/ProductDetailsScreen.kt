package com.simats.facecream

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProductDetailsScreen(onBack: () -> Unit, onViewIngredients: () -> Unit, onWhyThisProduct: () -> Unit, onHowToUse: () -> Unit, onBuyNow: () -> Unit, onReadReviews: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 100.dp) // Padding for bottom buttons
        ) {
            // Header Image Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(Color(0xFFFAE8F5)) // Light pink background
            ) {
                // Back Button
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .padding(top = 48.dp, start = 16.dp)
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .align(Alignment.TopStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }

                // Favorite Button
                IconButton(
                    onClick = { /* TODO */ },
                    modifier = Modifier
                        .padding(top = 48.dp, end = 16.dp)
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = Color.Black
                    )
                }

                // Product Image Placeholder
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🧴", fontSize = 100.sp)
                }
            }

            // Product Info Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "SkinLux",
                        color = Color(0xFFA020F0), // Purple color
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$45",
                        color = Color.Black,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "HydraGlow Moisturizer",
                    color = Color.Black,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(5) { // 4 full stars + 1 partial/placeholder
                             Icon(
                                 imageVector = Icons.Default.Star,
                                 contentDescription = null,
                                 tint = if(it < 4) Color(0xFFFFB300) else Color(0xFFFFB300), // All gold for now
                                 modifier = Modifier.size(18.dp)
                             )
                        }
                    }
                    Text(
                        text = " 4.8",
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Text(
                        text = " (1,234 reviews)",
                        color = Color(0xFFA020F0),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                // In Stock Badge
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFE8F5E9))
                        .border(1.dp, Color(0xFF4CAF50), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                     Icon(
                         imageVector = Icons.Default.LocalShipping, // Using LocalShipping as a proxy for box icon
                         contentDescription = null,
                         tint = Color(0xFF2E7D32),
                         modifier = Modifier.size(16.dp)
                     )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "In Stock - Fast Shipping",
                        color = Color(0xFF2E7D32),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Description",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "Experience deep hydration with our advanced HydraGlow formula. Powered by hyaluronic acid and natural botanicals, this lightweight moisturizer absorbs quickly while providing 24-hour hydration. Perfect for combination skin.",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Size Card
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA))
                    ) {
                         Column(
                             modifier = Modifier.padding(16.dp)
                         ) {
                             Text("Size", fontSize = 12.sp, color = Color.Gray)
                             Spacer(modifier = Modifier.height(4.dp))
                             Text("50ml", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                         }
                    }

                    // Match Score Card
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(onClick = onWhyThisProduct),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Match Score", fontSize = 12.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("96%", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFFA020F0))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Info Chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SuggestionChip(
                         onClick = { },
                         label = { Text("Brand Info") },
                         colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFFF5F5F5))
                    )
                    SuggestionChip(
                        onClick = onViewIngredients,
                        label = { Text("Ingredients") },
                        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFFF5F5F5))
                    )
                    SuggestionChip(
                        onClick = onHowToUse,
                        label = { Text("How to Use") },
                        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color(0xFFF5F5F5))
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Why This Product Navigation Option
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF3E5F5)) // Light purple background
                        .clickable(onClick = onWhyThisProduct)
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                         Icon(
                             imageVector = Icons.Default.Lightbulb,
                             contentDescription = null,
                             tint = Color(0xFFA020F0),
                             modifier = Modifier.size(24.dp)
                         )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Why This Product?",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = "See why it's a 96% match for you",
                            fontSize = 12.sp,
                            color = Color(0xFFA020F0)
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color(0xFFA020F0)
                    )
                }
            }
        }

        // Bottom Buttons
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .background(Color.White)
                .padding(24.dp)
                .shadow(elevation = 16.dp, spotColor = Color.Black.copy(alpha = 0.1f)) // Subtle shadow for elevation effect
        ) {
            Button(
                onClick = onBuyNow,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("Buy Now", fontSize = 16.sp, color = Color.White)
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onReadReviews,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF2196F3))
            ) {
                Text("Read Reviews", fontSize = 16.sp, color = Color(0xFF2196F3))
            }
        }
    }
}
