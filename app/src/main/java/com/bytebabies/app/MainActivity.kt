package com.bytebabies.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Chat
import androidx.compose.material.icons.outlined.ChildFriendly
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.Gesture
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Inventory
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.LayoutDirection
import com.bytebabies.app.ui.theme.ByteBabiesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ByteBabiesTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ByteBabiesAppScreen()
                }
            }
        }
    }
}

data class DashboardMetric(
    val label: String,
    val value: String,
    val accent: Color
)

data class ByteBabiesSection(
    val title: String,
    val description: String,
    val iconTint: Color,
    val background: Brush,
    val content: @Composable () -> Unit
)

@Composable
fun ByteBabiesAppScreen() {
    val dashboardMetrics = remember {
        listOf(
            DashboardMetric("Happy Children", "48", Color(0xFFF48FB1)),
            DashboardMetric("Today Check-ins", "36", Color(0xFFCE93D8)),
            DashboardMetric("Events This Week", "5", Color(0xFF80CBC4)),
            DashboardMetric("Pending Tasks", "9", Color(0xFFFFCC80))
        )
    }

    val sections = remember {
        listOf(
            ByteBabiesSection(
                title = "Family Profiles",
                description = "Manage child dossiers, guardians, allergies, and milestones in one safe hub.",
                iconTint = Color(0xFFF06292),
                background = gradientOf(Color(0xFFFFF1F8), Color(0xFFF8BBD0))
            ) { ProfilesSection() },
            ByteBabiesSection(
                title = "Attendance & Health",
                description = "Tap to mark arrivals, log naps, meds, and share wellness snapshots instantly.",
                iconTint = Color(0xFF9575CD),
                background = gradientOf(Color(0xFFEBF3FF), Color(0xFFC5CAE9))
            ) { AttendanceSection() },
            ByteBabiesSection(
                title = "Events & Enrichment",
                description = "Plan field trips, theme days, and enrichment with consent tracking built in.",
                iconTint = Color(0xFF4FC3F7),
                background = gradientOf(Color(0xFFE3F9FF), Color(0xFFB3E5FC))
            ) { EventsSection() },
            ByteBabiesSection(
                title = "Payments & Billing",
                description = "Track invoices, subsidies, and payment status with quick reminders to families.",
                iconTint = Color(0xFFFFB74D),
                background = gradientOf(Color(0xFFFFF3E0), Color(0xFFFFE0B2))
            ) { PaymentsSection() },
            ByteBabiesSection(
                title = "Messaging & Updates",
                description = "Broadcast announcements, share daily moments, and chat with families securely.",
                iconTint = Color(0xFF64B5F6),
                background = gradientOf(Color(0xFFE8F4FF), Color(0xFFBBDEFB))
            ) { MessagingSection() },
            ByteBabiesSection(
                title = "Media Gallery",
                description = "Curate albums and highlight reels so parents never miss a memory.",
                iconTint = Color(0xFFA1887F),
                background = gradientOf(Color(0xFFFFF8F0), Color(0xFFD7CCC8))
            ) { MediaSection() },
            ByteBabiesSection(
                title = "Meals & Nutrition",
                description = "Preview bright menus, log portions, and capture allergy-safe meal notes.",
                iconTint = Color(0xFF4DB6AC),
                background = gradientOf(Color(0xFFE3FFF6), Color(0xFFB2DFDB))
            ) { MealsSection() }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ByteBabies",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Text(
                            text = "Nurturing bright futures",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                        )
                    }
                },
                modifier = Modifier.background(MaterialTheme.colorScheme.primary),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentPadding = padding.plus(PaddingValues(horizontal = 20.dp, vertical = 16.dp)),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                DashboardSection(metrics = dashboardMetrics)
            }
            items(sections) { section ->
                ByteBabiesSectionCard(section = section)
            }
            item {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
private fun DashboardSection(metrics: List<DashboardMetric>) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Today's Snapshot",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                metrics.forEach { metric ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = metric.accent.copy(alpha = 0.15f),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(vertical = 14.dp)
                    ) {
                        Text(
                            text = metric.value,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = metric.accent
                        )
                        Text(
                            text = metric.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF4F4F4F)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ByteBabiesSectionCard(section: ByteBabiesSection) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(section.background)
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .background(section.iconTint.copy(alpha = 0.2f), CircleShape)
                            .padding(12.dp)
                    ) {
                        SectionIcon(section = section)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = section.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF263238)
                        )
                        Text(
                            text = section.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF37474F)
                        )
                    }
                }
                section.content()
            }
        }
    }
}

@Composable
private fun SectionIcon(section: ByteBabiesSection) {
    val icon = when (section.title) {
        "Family Profiles" -> Icons.Outlined.ChildFriendly
        "Attendance & Health" -> Icons.Outlined.Gesture
        "Events & Enrichment" -> Icons.Outlined.Celebration
        "Payments & Billing" -> Icons.Outlined.Payments
        "Messaging & Updates" -> Icons.Outlined.Chat
        "Media Gallery" -> Icons.Outlined.Inventory
        "Meals & Nutrition" -> Icons.Outlined.Fastfood
        else -> Icons.Outlined.Groups
    }
    Icon(
        imageVector = icon,
        contentDescription = section.title,
        tint = section.iconTint
    )
}

@Composable
private fun ProfilesSection() {
    val children = listOf(
        "Ava M." to "Butterflies Room",
        "Noah K." to "Sunbeams Room",
        "Zara L." to "Explorers Room"
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        children.forEach { (name, room) ->
            HighlightChip(label = name, supporting = room, color = Color(0xFFF06292))
        }
        Text(
            text = "Upload developmental milestones, emergency contacts, and allergy tags in seconds.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF37474F)
        )
    }
}

@Composable
private fun AttendanceSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatusPill(label = "Check-ins", value = "36", color = Color(0xFF7E57C2))
            StatusPill(label = "Naps Logged", value = "28", color = Color(0xFF5C6BC0))
            StatusPill(label = "Health Alerts", value = "2", color = Color(0xFFAB47BC))
        }
        Text(
            text = "Smart prompts remind staff to capture temperature checks and medication notes.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF283593)
        )
    }
}

@Composable
private fun EventsSection() {
    val events = listOf(
        "STEM Discovery Day" to "Thu 9:30 AM",
        "Family Picnic" to "Sat 11:00 AM",
        "Yoga & Mindfulness" to "Mon 3:00 PM"
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        events.forEach { (title, time) ->
            HighlightChip(label = title, supporting = time, color = Color(0xFF4FC3F7))
        }
        Text(
            text = "Consent forms auto-sync to guardians and archive once collected.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF01579B)
        )
    }
}

@Composable
private fun PaymentsSection() {
    val payments = listOf(
        Triple("Invoice #245", "$540", "Due in 2 days"),
        Triple("Sibling Discount", "-$40", "Applied"),
        Triple("Supplies Fee", "$25", "Paid")
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        payments.forEach { (label, amount, status) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = label, fontWeight = FontWeight.SemiBold, color = Color(0xFFEF6C00))
                    Text(text = status, color = Color(0xFF8D6E63), fontSize = 12.sp)
                }
                Text(text = amount, fontWeight = FontWeight.Bold, color = Color(0xFFD84315))
            }
        }
        Text(
            text = "Send gentle nudges or receipts with one tap.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF6D4C41)
        )
    }
}

@Composable
private fun MessagingSection() {
    val updates = listOf(
        "Sunbeams Room posted 6 new photos",
        "Reminder: Pajama Day tomorrow!",
        "Daily note sent to Ava's guardians"
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        updates.forEach { message ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Chat,
                    contentDescription = null,
                    tint = Color(0xFF1E88E5)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = message, color = Color(0xFF1A237E))
            }
        }
        Text(
            text = "Two-way messaging keeps families in the loop in real time.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF1E3A5F)
        )
    }
}

@Composable
private fun MediaSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Album ${index + 1}",
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF5D4037)
                    )
                }
            }
        }
        Text(
            text = "Secure cloud storage with easy share links and download controls.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF4E342E)
        )
    }
}

@Composable
private fun MealsSection() {
    val meals = listOf(
        Triple("Rainbow Fruit Bowls", "Breakfast", "Allergy friendly"),
        Triple("Garden Pasta", "Lunch", "Veggie packed"),
        Triple("Mini Energy Bites", "Snack", "Nut free")
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        meals.forEach { (name, time, note) ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Text(text = name, fontWeight = FontWeight.Bold, color = Color(0xFF00695C))
                Text(text = time, color = Color(0xFF00897B))
                Text(text = note, color = Color(0xFF26A69A), fontSize = 12.sp)
            }
        }
        Text(
            text = "Parents can pre-select meals and flag dietary notes instantly.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF2E7D32)
        )
    }
}

@Composable
private fun StatusPill(label: String, value: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .weight(1f)
            .background(color.copy(alpha = 0.2f), RoundedCornerShape(18.dp))
            .padding(vertical = 12.dp)
    ) {
        Text(text = value, fontWeight = FontWeight.Bold, color = color, fontSize = 20.sp)
        Text(text = label, color = color.copy(alpha = 0.8f), fontSize = 12.sp)
    }
}

@Composable
private fun HighlightChip(label: String, supporting: String, color: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White.copy(alpha = 0.55f), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold, color = color)
        Text(text = supporting, color = color.copy(alpha = 0.8f))
    }
}

private fun gradientOf(start: Color, end: Color): Brush = Brush.linearGradient(
    colors = listOf(start, end)
)

private fun PaddingValues.plus(other: PaddingValues): PaddingValues {
    val start = calculateStartPadding(LayoutDirection.Ltr) + other.calculateStartPadding(LayoutDirection.Ltr)
    val top = calculateTopPadding() + other.calculateTopPadding()
    val end = calculateEndPadding(LayoutDirection.Ltr) + other.calculateEndPadding(LayoutDirection.Ltr)
    val bottom = calculateBottomPadding() + other.calculateBottomPadding()
    return PaddingValues(start = start, top = top, end = end, bottom = bottom)
}
