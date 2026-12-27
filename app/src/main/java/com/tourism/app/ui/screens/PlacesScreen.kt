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
import com.tourism.app.ui.components.PillChip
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
fun PlacesScreen(
    onAddToItinerary: (com.tourism.app.data.Place) -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    val selectedFilterState = rememberSaveable { mutableStateOf("All") }
    val selectedFilter = selectedFilterState.value

    val filtered = if (selectedFilter == "All") DemoData.places else DemoData.places.filter { it.category == selectedFilter }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Explore Goa",
            subtitle = "Places and activities near you",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "Beaches", "Forts", "Nature", "Heritage").forEach { chip ->
                PillChip(
                    label = chip,
                    selected = selectedFilter == chip,
                    onClick = { selectedFilterState.value = chip }
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        filtered.forEach { place ->
            PlaceCard(
                place = place,
                onAddToItinerary = { onAddToItinerary(place) }
            )
            Spacer(Modifier.height(10.dp))
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun PlaceCard(
    place: com.tourism.app.data.Place,
    onAddToItinerary: () -> Unit
) {
    TSCard(
        corner = 16,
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
                            Text(place.emoji, fontSize = 14.sp)
                            Spacer(Modifier.width(6.dp))
                            Text(place.category, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = ActionBlue)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(place.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(2.dp))
                        RatingRow(rating = place.rating, compact = true)
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalAlignment = CenterVertically
                    ) {
                        Text(place.price, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                        Spacer(Modifier.height(8.dp))
                        PrimaryButton(
                            text = "Add",
                            modifier = Modifier.width(60.dp).height(32.dp),
                            onClick = onAddToItinerary
                        ) {
                            Text("Add", fontSize = 10.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    InfoPill(text = "Add to Itinerary", icon = "📅")
                    InfoPill(text = "Share", icon = "↗️")
                }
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
