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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CompareProductsScreen(onBack: () -> Unit, onViewIngredients: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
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
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Compare Products",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
                Text(
                    text = "Side by side comparison",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 8.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))
            }

            // Comparison Table
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 100.dp)
            ) {
                // Product Headers
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    // Spacer for row label
                     Spacer(modifier = Modifier.weight(1f))

                    // Product 1
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                         Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFFCE4EC)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🧴", fontSize = 24.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("HydraGlow", fontWeight = FontWeight.Bold, fontSize = 14.sp, textAlign = TextAlign.Center)
                        Text("SkinLux", fontSize = 10.sp, color = Color.Gray)
                        Text("$45", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("96% Match", fontSize = 10.sp, color = Color(0xFFA020F0), fontWeight = FontWeight.Bold)
                    }

                    // Product 2
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                         Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFFCE4EC)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🧴", fontSize = 24.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Radiance Renewal", fontWeight = FontWeight.Bold, fontSize = 14.sp, textAlign = TextAlign.Center, lineHeight = 16.sp)
                        Text("GlowEssence", fontSize = 10.sp, color = Color.Gray)
                        Text("$52", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("92% Match", fontSize = 10.sp, color = Color(0xFFA020F0), fontWeight = FontWeight.Bold)
                    }
                }
                
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE))

                // Feature Rows
                ComparisonRow("Hydrating Formula", true, true)
                ComparisonRow("Anti-Aging", true, true)
                ComparisonRow("Natural Ingredients", true, false)
                ComparisonRow("SPF Protection", false, true)
                ComparisonRow("Fragrance-Free", true, false)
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
                onClick = onViewIngredients,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("View Ingredients", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun ComparisonRow(feature: String, product1Has: Boolean, product2Has: Boolean) {
    Column {
        Row(
             modifier = Modifier
                 .fillMaxWidth()
                 .height(60.dp),
             verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = feature,
                fontSize = 14.sp,
                color = Color(0xFF424242),
                modifier = Modifier.weight(1f)
            )
            
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                if(product1Has) {
                    Icon(Icons.Default.Check, null, tint = Color(0xFF4CAF50))
                } else {
                    Icon(Icons.Default.Close, null, tint = Color(0xFFE0E0E0))
                }
            }

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                 if(product2Has) {
                    Icon(Icons.Default.Check, null, tint = Color(0xFF4CAF50))
                } else {
                    Icon(Icons.Default.Close, null, tint = Color(0xFFE0E0E0))
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE))
    }
}
