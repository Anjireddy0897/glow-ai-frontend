package com.simats.facecream

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class RecommendedProduct(
    val name: String,
    val brand: String,
    val rating: Double,
    val price: String,
    val matchPercentage: Int,
    val isTopMatch: Boolean = false
)

@Composable
fun ProductMatchesScreen(
    skinType: String?,
    issue: String?,
    onBack: () -> Unit,
    onHomeClick: () -> Unit // Added Home callback
) {
    val products = remember(skinType, issue) {
        getFilteredProducts(skinType, issue)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        topBar = {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .padding(top = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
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

                    // Home Button
                    IconButton(
                        onClick = onHomeClick,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(0xFFE3F2FD), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home",
                            tint = Color(0xFF1976D2)
                        )
                    }
                }
                Text(
                    text = "Your Matches",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E),
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Text(
                    text = "Personalized recommendations based on your skin analysis",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 16.dp), thickness = 1.dp, color = Color(0xFFF5F5F5))
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products) { product ->
                RecommendationItem(product)
            }
        }
    }
}

@Composable
fun RecommendationItem(product: RecommendedProduct) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product Image Placeholder
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFCE4EC)),
                contentAlignment = Alignment.Center
            ) {
                if (product.isTopMatch) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .background(Color(0xFFD81B60), RoundedCornerShape(bottomEnd = 8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("TOP MATCH", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text("🧴", fontSize = 40.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = product.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Text(
                    text = product.brand,
                    color = Color.Gray,
                    fontSize = 14.sp
                )
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(16.dp))
                    Text(text = " ${product.rating}  •  ${product.price}", fontSize = 14.sp, color = Color.Black, fontWeight = FontWeight.Medium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                        contentDescription = null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = " ${product.matchPercentage}% Match",
                        color = Color(0xFF4CAF50),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

fun getFilteredProducts(skinType: String?, issue: String?): List<RecommendedProduct> {
    val sType = skinType?.lowercase() ?: "normal"
    val sIssue = issue?.lowercase() ?: "acne"

    val productsMap = mapOf(
        "acne" to mapOf(
            "oily" to listOf(
                RecommendedProduct("SA Smoothing Cleanser", "CeraVe", 4.8, "$45", 96, true),
                RecommendedProduct("Salicylic Acid 2% Solution", "The Ordinary", 4.6, "$12", 92),
                RecommendedProduct("Anthelios SPF 50+", "La Roche-Posay", 4.7, "$35", 89),
                RecommendedProduct("Hydro Boost Gel", "Neutrogena", 4.5, "$22", 85)
            ),
            "normal" to listOf(
                RecommendedProduct("Gentle Skin Cleanser", "Cetaphil", 4.7, "$15", 94, true),
                RecommendedProduct("Benzoyl Peroxide 2.5% Gel", "Generic", 4.5, "$10", 88)
            ),
            "dry" to listOf(
                RecommendedProduct("Hydrating Cleanser", "CeraVe", 4.8, "$16", 95, true),
                RecommendedProduct("Moisturizing Cream", "CeraVe", 4.9, "$18", 91)
            )
        ),
        "blackheads" to mapOf(
            "oily" to listOf(
                RecommendedProduct("Super Volcanic Pore Clay Mask", "Innisfree", 4.7, "$15", 96, true),
                RecommendedProduct("2% BHA Liquid Exfoliant", "Paula’s Choice", 4.8, "$32", 92)
            ),
            "normal" to listOf(
                RecommendedProduct("2% Salicylic Acid Serum", "Minimalist", 4.6, "$10", 94, true)
            ),
            "dry" to listOf(
                RecommendedProduct("Lactic Acid 5% + HA", "The Ordinary", 4.5, "$8", 93, true)
            )
        ),
        "darkspots" to mapOf(
            "normal" to listOf(
                RecommendedProduct("Vitamin C 15% Serum", "DermaCo", 4.7, "$25", 96, true),
                RecommendedProduct("SPF 50 Sunscreen", "Neutrogena", 4.6, "$18", 92),
                RecommendedProduct("Aloe Vera Gel", "PureSense", 4.5, "$8", 88)
            ),
            "oily" to listOf(
                RecommendedProduct("Niacinamide 10% Serum", "The Ordinary", 4.8, "$12", 95, true),
                RecommendedProduct("Vitamin C Serum", "Minimalist", 4.7, "$10", 91)
            ),
            "dry" to listOf(
                RecommendedProduct("Vitamin C + HA Serum", "SkinLux", 4.7, "$28", 94, true),
                RecommendedProduct("Ceramide Moisturizer", "CeraVe", 4.8, "$18", 90)
            )
        ),
        "pores" to mapOf(
            "oily" to listOf(
                RecommendedProduct("Niacinamide 10% Serum", "Minimalist", 4.7, "$10", 96, true),
                RecommendedProduct("Clay Mask", "Innisfree", 4.6, "$15", 92)
            ),
            "normal" to listOf(
                RecommendedProduct("Gentle AHA Exfoliant", "The Ordinary", 4.5, "$12", 94, true)
            ),
            "dry" to listOf(
                RecommendedProduct("Hydrating Toner", "Laneige", 4.7, "$22", 93, true)
            )
        ),
        "wrinkles" to mapOf(
            "dry" to listOf(
                RecommendedProduct("Retinol 0.5% Serum", "The Ordinary", 4.6, "$12", 96, true),
                RecommendedProduct("Hyaluronic Acid Serum", "L'Oreal", 4.7, "$25", 92),
                RecommendedProduct("SPF 50 Sunscreen", "La Roche-Posay", 4.8, "$35", 89)
            ),
            "normal" to listOf(
                RecommendedProduct("Vitamin C Serum", "Vichy", 4.7, "$30", 95, true),
                RecommendedProduct("Retinol Cream", "Neutrogena", 4.6, "$28", 91)
            ),
            "oily" to listOf(
                RecommendedProduct("Lightweight Retinol", "Paula's Choice", 4.7, "$42", 94, true),
                RecommendedProduct("Gel Moisturizer", "Clinique", 4.8, "$32", 90)
            )
        )
    )

    val issueProducts = productsMap[sIssue] ?: productsMap["acne"]!!
    return issueProducts[sType] ?: issueProducts["normal"] ?: issueProducts.values.first()
}
