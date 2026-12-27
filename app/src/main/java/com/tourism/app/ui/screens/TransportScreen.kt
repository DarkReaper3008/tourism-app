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
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabSelectedIndicator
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
import com.tourism.app.ui.components.SectionHeader
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.RatingRow
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.components.InfoPill
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.Navy
import com.tourism.app.ui.theme.RatingAmber
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.ui.theme.DealRed
import com.tourism.app.data.DemoData

@Composable
fun TransportScreen(
    onBook: (com.tourism.app.data.TransportItem) -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    var selectedMode by rememberSaveable { mutableStateOf("Flights") }

    val items = when (selectedMode) {
        "Flights" -> DemoData.flights
        "Trains" -> DemoData.trains
        else -> DemoData.buses
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Find Your Transport",
            subtitle = "Mumbai → Goa · 12 Oct · 2 Travellers",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        // Mode tabs
        TabRow(
            selectedTabIndex = when (selectedMode) {
                "Flights" -> 0
                "Trains" -> 1
                else -> 2
            },
            modifier = Modifier.fillMaxWidth(),
            indicator = { TabSelectedIndicator() }
        ) {
            Tab(
                text = { Text("Flights", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                icon = { /* no icon */ },
                label = { Text("Flights", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                onClick = { selectedMode = "Flights" }
            )
            Tab(
                text = { Text("Trains", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                icon = { /* no icon */ },
                label = { Text("Trains", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                onClick = { selectedMode = "Trains" }
            )
            Tab(
                text = { Text("Buses", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                icon = { /* no icon */ },
                label = { Text("Buses", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                onClick = { selectedMode = "Buses" }
            )
        }
        Spacer(Modifier.height(16.dp))

        // Combo offer note
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
                .background(ActionBlueSoft)
                .clip(RoundedCornerShape(10.dp))
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("💡", fontSize = 14.sp)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Combo offer: Book flight + hotel together for extra savings.",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }
        Spacer(Modifier.height(12.dp))

        // Transport list
        items.forEach { item ->
            TransportCard(
                item = item,
                onBook = { onBook(item) }
            )
            Spacer(Modifier.height(10.dp))
        }

        if (items.isEmpty()) {
            com.tourism.app.ui.components.PlaceholderNote(
                emoji = "🚫",
                title = "No $selectedMode options available",
                body = "Try switching to another transport mode."
            )
        }

        Spacer(Modifier.height(24.dp))
    }
}

/** Individual transport card. */
@Composable
private fun TransportCard(
    item: com.tourism.app.data.TransportItem,
    onBook: () -> Unit
) {
    TSCard(
        corner = 16,
        onClick = onBook,
        content = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(item.color).copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = item.mode.substring(0, 1),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(item.color)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text(item.carrier, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text(item.mode, fontSize = 11.sp, color = TextSecondary)
                    }
                    Spacer(Modifier.width(8.dp))
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("₹${item.price}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text("Book now", fontSize = 10.sp, color = ActionBlue, fontWeight = FontWeight.Medium)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(item.depart, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    Text("→", fontSize = 12.sp, color = TextSecondary)
                    Text(item.arrive, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(ActionBlueSoft)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(item.duration, fontSize = 10.sp, color = ActionBlue, fontWeight = FontWeight.Medium)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    InfoPill(text = "Non-stop", icon = "🔹")
                    if (item.mode == "Trains" || item.mode == "Buses") {
                        InfoPill(text = "AC Coach", icon = "❄️")
                    }
                }
            }
        }
    )
}

/** Inline spacer helper. */
@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
