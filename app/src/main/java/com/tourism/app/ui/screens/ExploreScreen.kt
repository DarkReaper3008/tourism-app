package com.tourism.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.tourism.app.ui.theme.RatingAmber
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.data.DemoData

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
    val destinationState = rememberSaveable { mutableStateOf("Goa") }
    val destination = destinationState.value
    val datesState = rememberSaveable { mutableStateOf("12 Oct - 15 Oct") }
    val dates = datesState.value
    val travellersState = rememberSaveable { mutableStateOf("2 Travellers") }
    val travellers = travellersState.value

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
                            Icon(
                                imageVector = Icons.Default.Close,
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
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(emoji, fontSize = 20.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))

        SectionHeader(title = "Popular Destinations", action = "View all", onAction = {})
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DemoData.popularDestinations.forEach { dest ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Navy)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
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

        SectionHeader(title = "Quick Access")
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickAccessChip(label = "Exclusive Deals", emoji = "🏷️", onClick = onDeals, modifier = Modifier.weight(1f))
            QuickAccessChip(label = "My Bookings", emoji = "✈️", onClick = onBookings, modifier = Modifier.weight(1f))
            QuickAccessChip(label = "Safety Hub", emoji = "🛡️", onClick = onSafety, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun QuickAccessChip(label: String, emoji: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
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

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
