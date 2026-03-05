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
import androidx.compose.material.icons.automirrored.filled.Launch
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
// Assuming you might use icons for retailers or generic store icons

@Composable
fun BuyNowScreen(onBack: () -> Unit) {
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
                    text = "Buy Now",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1C1E)
                )
            }
            Text(
                text = "Choose your preferred retailer",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 56.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(top = 24.dp), thickness = 1.dp, color = Color(0xFFEEEEEE))

            Spacer(modifier = Modifier.height(24.dp))

            // Product Summary
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF3E5F5).copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                 Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF8BBD0).copy(alpha = 0.5f)), // Placeholder for image
                    contentAlignment = Alignment.Center
                ) {
                    // Placeholder icon if no image resource
                   Icon(Icons.Default.ShoppingBag, null, tint = Color(0xFFE91E63).copy(alpha = 0.5f))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("HydraGlow Moisturizer", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Text("by SkinLux", fontSize = 14.sp, color = Color.Gray)
                    Text("50ml", fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Available at:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))

            // Retailer List
            RetailerCard(
                name = "Amazon",
                price = "$45.00",
                shipping = "Free",
                delivery = "Delivery: 2 days",
                buttonColor = Color(0xFFD500F9), // Purple gradient start simulation
                buttonGradient = Brush.horizontalGradient(listOf(Color(0xFFD500F9), Color(0xFFE91E63)))
            )

            RetailerCard(
                name = "Sephora",
                price = "$45.00",
                shipping = "Free over $50",
                delivery = "Delivery: 3-5 days",
                buttonColor = Color(0xFFD500F9),
                 buttonGradient = Brush.horizontalGradient(listOf(Color(0xFFD500F9), Color(0xFFE91E63)))
            )

            RetailerCard(
                name = "Ulta Beauty",
                price = "$44.99",
                shipping = "$5.99",
                delivery = "Delivery: 5-7 days",
                buttonColor = Color(0xFFD500F9),
                 buttonGradient = Brush.horizontalGradient(listOf(Color(0xFFD500F9), Color(0xFFE91E63)))
            )

             RetailerCard(
                name = "SkinLux Official",
                price = "$45.00",
                shipping = "Free",
                delivery = "Delivery: 3-4 days",
                buttonColor = Color(0xFFD500F9),
                 buttonGradient = Brush.horizontalGradient(listOf(Color(0xFFD500F9), Color(0xFFE91E63)))
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            // Disclaimer
             Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFE3F2FD))
                    .border(1.dp, Color(0xFFBBDEFB), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.Info, // LightMode as proxy for generic bulb/tip
                        contentDescription = null,
                        tint = Color(0xFFFFF9C4), // Yellow tint for bulb idea
                        modifier = Modifier.size(16.dp)
                    )
                     // Using emoji for bulb to match design potentially or just Update icon
                    Text(
                        text = "💡 Note: Prices and availability may vary. We redirect you to trusted retailers.",
                        color = Color(0xFF1565C0),
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun RetailerCard(
    name: String,
    price: String,
    shipping: String,
    delivery: String,
    buttonColor: Color,
    buttonGradient: Brush
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Store, null, tint = Color(0xFFD500F9), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
            }
            Text(price, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black, modifier = Modifier.padding(top = 4.dp))
            
            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                 Column(modifier = Modifier.weight(1f)) {
                     Text("Shipping:", fontSize = 12.sp, color = Color.Gray)
                     Text(shipping, fontSize = 14.sp, color = Color.Black)
                 }
                 Column(modifier = Modifier.weight(1f)) {
                     Text(delivery, fontSize = 14.sp, color = Color.Gray) // Label logic simplified
                 }
            }

            Button(
                onClick = { /* TODO: Open URL */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp), // Fully rounded
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues() // Needed for gradient background
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(buttonGradient)
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.ShoppingBag, null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Buy at $name", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.Launch, null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
