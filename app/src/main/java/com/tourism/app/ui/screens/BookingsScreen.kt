package com.tourism.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabSelectedIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.StatusBadge
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.InfoPill
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.Navy
import com.tourism.app.ui.theme.ConfirmedBg
import com.tourism.app.ui.theme.ConfirmedText
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.data.DemoData

@Composable
fun BookingsScreen(
    onBookingTap: (com.tourism.app.data.BookingItem) -> Unit,
    onCancel: (String) -> Unit,
    onTripReady: () -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    var selectedTab by rememberSaveable { mutableStateOf("Upcoming") }

    val upcoming = DemoData.bookings.filter { it.status == "Confirmed" }
    val past = DemoData.bookings.filter { it.status != "Confirmed" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "My Bookings",
            subtitle = "Track your upcoming trips",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        // Tabs
        TabRow(
            selectedTabIndex = if (selectedTab == "Upcoming") 0 else 1,
            modifier = Modifier.fillMaxWidth(),
            indicator = { TabSelectedIndicator() }
        ) {
            Tab(
                selected = selectedTab == "Upcoming",
                onClick = { selectedTab = "Upcoming" },
                text = { Text("Upcoming", fontSize = 13.sp, fontWeight = FontWeight.Medium) }
            )
            Tab(
                selected = selectedTab == "Past",
                onClick = { selectedTab = "Past" },
                text = { Text("Past", fontSize = 13.sp, fontWeight = FontWeight.Medium) }
            )
        }
        Spacer(Modifier.height(16.dp))

        val items = if (selectedTab == "Upcoming") upcoming else past

        if (items.isEmpty()) {
            com.tourism.app.ui.components.PlaceholderNote(
                emoji = if (selectedTab == "Upcoming") "📭" else "🗂️",
                title = "No ${selectedTab.lowercase()} bookings",
                body = if (selectedTab == "Upcoming") "Book a stay, transport, or rental to see it here." else "Your past trips will appear here."
            )
        } else {
            items.forEach { booking ->
                BookingCard(
                    booking = booking,
                    onTap = { onBookingTap(booking) },
                    onCancel = { if (booking.status == "Confirmed") onCancel(booking.id) }
                )
                Spacer(Modifier.height(10.dp))
            }
        }

        Spacer(Modifier.height(24.dp))

        PrimaryButton(
            text = "View Trip Summary",
            onClick = onTripReady
        )
    }
}

/** Individual booking card. */
@Composable
private fun BookingCard(
    booking: com.tourism.app.data.BookingItem,
    onTap: () -> Unit,
    onCancel: () -> Unit
) {
    TSCard(
        corner = 16,
        onClick = onTap,
        content = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Row(
                            verticalAlignment = CenterVertically
                        ) {
                            Text(booking.emoji, fontSize = 16.sp)
                            Spacer(Modifier.width(8.dp))
                            Text(booking.title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(booking.subtitle, fontSize = 12.sp, color = TextSecondary)
                        Spacer(Modifier.height(6.dp))
                        Row(
                            verticalAlignment = CenterVertically
                        ) {
                            StatusBadge(
                                text = booking.status,
                                color = if (booking.status == "Confirmed") ConfirmedText else TextSecondary
                            )
                            if (booking.dateRange != null) {
                                Spacer(Modifier.width(8.dp))
                                Text(booking.dateRange, fontSize = 11.sp, color = TextSecondary)
                            }
                        }
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalAlignment = CenterVertically
                    ) {
                        Text("₹${booking.price}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(8.dp))
                        if (booking.status == "Confirmed") {
                            PrimaryButton(
                                text = "Cancel",
                                modifier = Modifier.width(70.dp).height(32.dp),
                                onClick = onCancel
                            ) {
                                Text("Cancel", fontSize = 10.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Inline spacer helper. */
@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
