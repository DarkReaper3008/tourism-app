package com.tourism.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Text
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.StatusBadge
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
fun ItineraryScreen(
    onAddActivity: () -> Unit,
    onTripReady: () -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String,
    itineraryItems: List<com.tourism.app.data.ItineraryItem> = emptyList()
) {
    val selectedDayState = rememberSaveable { mutableStateOf(1) }
    val selectedDay = selectedDayState.value

    val dayItems = listOf(
        Pair(1, "Day 1"),
        Pair(2, "Day 2"),
        Pair(3, "Day 3")
    )

    val activitiesForDay = itineraryItems.filter { it.day == selectedDay }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "My Itinerary — Goa",
            subtitle = "12 Oct - 15 Oct · 3 Days",
            onBack = onBack,
            action = {
                androidx.compose.material3.IconButton(onClick = { /* share */ }) {
                    androidx.compose.material3.Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share itinerary",
                        tint = TextPrimary
                    )
                }
            }
        )

        Spacer(Modifier.height(12.dp))

        TabRow(
            selectedTabIndex = selectedDay - 1,
            modifier = Modifier.fillMaxWidth()
        ) {
            dayItems.forEach { (dayNum, label) ->
                Tab(
                    selected = selectedDay == dayNum,
                    text = { Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                    onClick = { selectedDayState.value = dayNum }
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        if (activitiesForDay.isEmpty()) {
            com.tourism.app.ui.components.PlaceholderNote(
                emoji = "📭",
                title = "No activities planned for Day $selectedDay",
                body = "Tap + Add Activity to start building your day."
            )
        } else {
            activitiesForDay.withIndex().forEach { (index, item) ->
                TimelineItem(
                    item = item,
                    isFirst = index == 0,
                    isLast = index == activitiesForDay.size - 1
                )
                if (index < activitiesForDay.size - 1) {
                    Spacer(Modifier.height(12.dp))
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        Text("🧠", fontSize = 16.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Smart Suggestions",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "We can suggest routes, timings, and activities based on your interests.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        )
        Spacer(Modifier.height(16.dp))

        PrimaryButton(
            text = "+ Add Activity",
            onClick = onAddActivity
        )
        Spacer(Modifier.height(12.dp))

        PrimaryButton(
            text = "Trip Ready",
            onClick = onTripReady
        )
    }
}

@Composable
private fun TimelineItem(
    item: com.tourism.app.data.ItineraryItem,
    isFirst: Boolean,
    isLast: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = Modifier.width(60.dp)
            ) {
                Text(item.time, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(item.subtitle, fontSize = 10.sp, color = TextSecondary)
            }
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(32.dp)
                    .background(BorderSoft)
                    .align(Alignment.CenterVertically)
            ) { }
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = CenterVertically
                ) {
                    Text(item.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    Spacer(Modifier.width(8.dp))
                    StatusBadge(
                        text = if (item.completed) "Done" else "Pending",
                        color = if (item.completed) ConfirmedText else ActionBlue
                    )
                }
            }
        }
        if (!isLast) {
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
