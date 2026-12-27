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
import androidx.compose.material3.Text
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabSelectedIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.SectionHeader
import com.tourism.app.ui.components.TSCard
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
import com.tourism.app.ui.theme.DealRed
import com.tourism.app.data.DemoData

@Composable
fun RentScreen(
    onBook: (com.tourism.app.data.Vehicle) -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    val selectedCategoryState = rememberSaveable { mutableStateOf("Bike") }
    val selectedCategory = selectedCategoryState.value

    val vehicles = DemoData.vehicles.filter { it.category == selectedCategory }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Vehicle Rentals",
            subtitle = "Goa · 12 Oct - 15 Oct · 3 Days",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        TabRow(
            selectedTabIndex = if (selectedCategory == "Bike") 0 else 1,
            modifier = Modifier.fillMaxWidth(),
            indicator = { androidx.compose.material3.TabSelectedIndicator() }
        ) {
            Tab(
                text = { Text("Bikes & Scooters", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                label = { Text("Bikes & Scooters", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                onClick = { selectedCategoryState.value = "Bike" }
            )
            Tab(
                text = { Text("Cars", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                label = { Text("Cars", fontSize = 13.sp, fontWeight = FontWeight.Medium) },
                onClick = { selectedCategoryState.value = "Car" }
            )
        }
        Spacer(Modifier.height(16.dp))

        vehicles.forEach { vehicle ->
            VehicleCard(
                vehicle = vehicle,
                onBook = { onBook(vehicle) }
            )
            Spacer(Modifier.height(10.dp))
        }

        Spacer(Modifier.height(20.dp))

        InfoCard(
            title = "Why rent?",
            body = "Freedom to explore, reach hidden places, and flexible rental periods.",
            icon = "🛵"
        )
        Spacer(Modifier.height(10.dp))
        InfoCard(
            title = "Booking Tip",
            body = "Book early during peak season for better rates and availability.",
            icon = "💡"
        )
    }
}

@Composable
private fun VehicleCard(
    vehicle: com.tourism.app.data.Vehicle,
    onBook: () -> Unit
) {
    TSCard(
        corner = 16,
        onClick = onBook,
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
                            Text(vehicle.emoji, fontSize = 14.sp)
                            Spacer(Modifier.width(6.dp))
                            Text(vehicle.category, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = ActionBlue)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(vehicle.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(2.dp))
                        RatingRow(rating = vehicle.rating, compact = true)
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalAlignment = CenterVertically
                    ) {
                        Text("₹${vehicle.pricePerDay} / day", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text("3 days = ₹${vehicle.pricePerDay * 3}", fontSize = 11.sp, color = TextSecondary)
                        Spacer(Modifier.height(8.dp))
                        PrimaryButton(
                            text = "Book",
                            modifier = Modifier.width(70.dp).height(34.dp),
                            onClick = onBook
                        ) {
                            Text("Book", fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String, icon: String) {
    TSCard(
        corner = 14,
        content = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = CenterVertically
                ) {
                    Text(icon, fontSize = 16.sp)
                    Spacer(Modifier.width(8.dp))
                    Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                }
                Spacer(Modifier.height(6.dp))
                Text(body, fontSize = 12.sp, color = TextSecondary)
            }
        }
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}

@Composable
private fun RatingRow(rating: Double, compact: Boolean = false) {
    Row(
        verticalAlignment = CenterVertically
    ) {
        Text("⭐", fontSize = if (compact) 10.sp else 12.sp)
        Spacer(Modifier.width(3.dp))
        Text(
            text = "$rating",
            fontSize = if (compact) 11.sp else 12.sp,
            color = TextPrimary,
            fontWeight = FontWeight.Medium
        )
    }
}
