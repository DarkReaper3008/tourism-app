package com.tourism.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.TSSearchBar
import com.tourism.app.ui.components.SectionHeader
import com.tourism.app.ui.components.PillChip
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.RatingRow
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.InfoPill
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.Navy
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.ui.theme.RatingAmber
import com.tourism.app.ui.theme.ActionBlueSoft

@Composable
fun ExploreScreen(
    onSearch: () -> Unit,
    onPlan: () -> Unit,
    onDeals: () -> Unit,
    onBookings: () -> Unit,
    onSafety: () -> Unit,
    onStay: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    var destination by rememberSaveable { mutableStateOf("Goa") }
    var dates by rememberSaveable { mutableStateOf("12 Oct - 15 Oct") }
    var travellers by rememberSaveable { mutableStateOf("2 Travellers") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Where to next?",
            subtitle = "Discover your next destination",
            action = { /* notifications placeholder */ }
        )

        Spacer(Modifier.height(12.dp))

        // Interactive search card
        TSCard(
            corner = 20,
            content = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("📍", fontSize = 18.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = destination,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            modifier = Modifier.weight(1f).clickable { /* open destination picker */ }
                        )
                        IconButton(onClick = { /* clear */ }) {
                            androidx.compose.material3.Icon(
                                imageVector = androidx.compose.material.icons.Icons.Default.Close,
                                contentDescription = "Clear destination",
                                tint = TextSecondary
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        InfoPill(text = dates, icon = "📅")
                        InfoPill(text = travellers, icon = "👥")
                    }
                }
            }
        )
        Spacer(Modifier.height(16.dp))

        PrimaryButton(
            text = "Search",
            onClick = onSearch
        )
        Spacer(Modifier.height(20.dp))

        // Category shortcut strip
        SectionHeader(title = "Quick Access", action = "View all", onAction = {})
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val categories = listOf(
                Pair("Stay", "🏨"),
                Pair("Travel", "✈️"),
                Pair("Rent", "🚗"),
                Pair("Explore", "📍"),
                Pair("Activities", "🎯"),
                Pair("Food", "🍽️"),
                Pair("Plan", "🗺️")
            )
            categories.forEach { (label, emoji) ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(70.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                        .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
                        .clickable { when (label) {
                            "Stay" -> onStay()
                            "Plan" -> onPlan()
                            else -> { /* no-op for demo */ }
                        } }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(emoji, fontSize = 20.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(label, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))

        // Popular destinations
        SectionHeader(title = "Popular Destinations", action = "View all", onAction = {})
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            com.tourism.app.data.DemoData.popularDestinations.forEach { dest ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            androidx.compose.ui.graphics.Brush.linearGradient(
                                colors = listOf(Navy.copy(alpha = 0.85f), ActionBlue.copy(alpha = 0.75f))
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(dest.emoji, fontSize = 28.sp)
                        Spacer(Modifier.height(6.dp))
                        Text(dest.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Spacer(Modifier.height(2.dp))
                        Text(dest.badge, fontSize = 10.sp, color = Color(0xFFCFE3F7))
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))

        // Quick access row
        SectionHeader(title = "Quick Access")
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickAccessChip(label = "Exclusive Deals", emoji = "🏷️", onClick = onDeals)
            QuickAccessChip(label = "My Bookings", emoji = "✈️", onClick = onBookings)
            QuickAccessChip(label = "Safety Hub", emoji = "🛡️", onClick = onSafety)
        }
    }
}

/** Quick access chip pill. */
@Composable
private fun QuickAccessChip(label: String, emoji: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .weight(1f)
            .height(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White)
            .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(emoji, fontSize = 18.sp)
            Spacer(Modifier.width(8.dp))
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
        }
    }
}

/** Inline spacer helper. */
@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
