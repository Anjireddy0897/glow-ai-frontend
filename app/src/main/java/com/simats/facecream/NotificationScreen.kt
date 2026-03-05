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
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingBag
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

data class NotificationItem(
    val title: String,
    val message: String,
    val time: String,
    val icon: ImageVector,
    val iconColor: Color,
    val iconBgColor: Color,
    val isUnread: Boolean
)

@Composable
fun NotificationScreen(onBack: () -> Unit) {
    val notifications = listOf(
        NotificationItem(
            "Skin Score Improved!",
            "Your skin score increased by 5 points this week. Keep up the great routine!",
            "2 hours ago",
            Icons.AutoMirrored.Filled.TrendingUp,
            Color(0xFF2E7D32),
            Color(0xFFE8F5E9),
            true
        ),
        NotificationItem(
            "Order Delivered",
            "Your HydraGlow Moisturizer has been delivered. Don't forget to leave a review!",
            "5 hours ago",
            Icons.Default.Inventory2,
            Color(0xFF1565C0),
            Color(0xFFE3F2FD),
            true
        ),
        NotificationItem(
            "New Product Match",
            "Based on your latest skin analysis, we found a 96% match product for you!",
            "1 day ago",
            Icons.Default.ShoppingBag,
            Color(0xFF0277BD),
            Color(0xFFE1F5FE),
            true
        ),
        NotificationItem(
            "Reminder: Reapply Cream",
            "It's time for your evening skincare routine. Don't skip tonight!",
            "2 days ago",
            Icons.Default.Notifications,
            Color(0xFF7B1FA2),
            Color(0xFFF3E5F5),
            false
        ),
        NotificationItem(
            "Product Running Low",
            "Your Radiance Renewal Cream is running low. Reorder now to avoid running out!",
            "3 days ago",
            Color(0xFFE65100),
            Color(0xFFFFF3E0),
            false
        ),
        NotificationItem(
            "Weekly Progress Report",
            "Your weekly skin progress report is ready. Check out your improvements!",
            "4 days ago",
            Icons.AutoMirrored.Filled.TrendingUp,
            Color(0xFF2E7D32),
            Color(0xFFE8F5E9),
            false
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // blue Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF2196F3))
                .padding(24.dp)
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Notifications",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = "You have 3 unread notifications",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(notifications) { notification ->
                NotificationCard(notification)
            }
        }
    }
}

@Composable
fun NotificationCard(notification: NotificationItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(notification.iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = notification.icon,
                    contentDescription = null,
                    tint = notification.iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = notification.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF1A1C1E),
                        modifier = Modifier.weight(1f)
                    )
                    if (notification.isUnread) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(Color(0xFF2196F3), CircleShape)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = notification.message,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = notification.time,
                    fontSize = 12.sp,
                    color = Color(0xFF9E9E9E)
                )
            }
        }
    }
}

// Overload for case where Icon is null or not provided, defaulting to Notifications icon for simplicity in list creation above
fun NotificationItem(
    title: String,
    message: String,
    time: String,
    iconColor: Color,
    iconBgColor: Color,
    isUnread: Boolean
) : NotificationItem {
    return NotificationItem(title, message, time, Icons.Default.Notifications, iconColor, iconBgColor, isUnread)
}
