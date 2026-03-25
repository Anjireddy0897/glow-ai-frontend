package com.simats.facecream

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class FAQItem(
    val question: String,
    val answer: String
)

@Composable
fun HelpSupportScreen(onBack: () -> Unit) {
    val faqs = listOf(
        FAQItem(
            "How accurate is the AI skin analysis?",
            "Our AI is trained on thousands of dermatological images. While highly accurate for identifying common skin concerns, it is meant for guidance and not as a medical diagnosis. Always consult a professional for serious conditions."
        ),
        FAQItem(
            "How should I take a photo for analysis?",
            "For best results, take the photo in natural daylight, without makeup, and ensure your face is centered within the oval guide. Avoid harsh shadows or very dark rooms."
        ),
        FAQItem(
            "How is my skin health score calculated?",
            "Your score is based on several factors detected in your scan, including hydration levels, oiliness, texture evenness, and presence of spots or acne, combined with your survey responses."
        ),
        FAQItem(
            "Can I use the app if I have sensitive skin?",
            "Yes! In fact, the app helps identify ingredients that might trigger sensitivity. Make sure to specify your sensitivity level in the initial survey."
        ),
        FAQItem(
            "How often should I scan my skin?",
            "We recommend scanning once a week to track your progress and see how your products are working for you."
        )
    )

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2196F3))
                    .padding(top = 32.dp, bottom = 24.dp, start = 24.dp, end = 24.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.Black)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Help & Support", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("How can we help you today?", color = Color.White.copy(alpha = 0.8f))
            }
        },
        containerColor = Color(0xFFF8F9FA)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    "Frequently Asked Questions",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(faqs) { faq ->
                FAQCard(faq)
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                ContactSupportSection()
            }
        }
    }
}

@Composable
fun FAQCard(faq: FAQItem) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = faq.question,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = faq.answer,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 12.dp),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun ContactSupportSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Still need help?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("Our support team is available 24/7", color = Color.Gray, fontSize = 14.sp)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SupportAction(
                icon = Icons.Default.Mail,
                label = "Email Us",
                modifier = Modifier.weight(1f),
                color = Color(0xFF1976D2)
            )
            SupportAction(
                icon = Icons.Default.HeadsetMic,
                label = "Live Chat",
                modifier = Modifier.weight(1f),
                color = Color(0xFF4CAF50)
            )
        }
    }
}

@Composable
fun SupportAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, modifier: Modifier, color: Color) {
    OutlinedButton(
        onClick = { /* Handle Support Action */ },
        modifier = modifier.height(50.dp),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color)
    ) {
        Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(label, color = color, fontSize = 14.sp)
    }
}
