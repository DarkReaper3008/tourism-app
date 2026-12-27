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
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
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
fun StayScreen(
    onBook: (com.tourism.app.data.Stay) -> Unit,
    onDeals: () -> Unit,
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    val selectedCategoryState = rememberSaveable { mutableStateOf("All") }
    val selectedCategory = selectedCategoryState.value
    val filterOpenState = remember { mutableStateOf(false) }
    val filterOpen = filterOpenState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Book Your Stay",
            subtitle = "Goa · 12 Oct - 15 Oct · 2 Travellers",
            onBack = onBack,
            action = {
                IconButton(onClick = { filterOpenState.value = !filterOpenState.value }) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = "Filter",
                        tint = TextPrimary
                    )
                }
            }
        )

        Spacer(Modifier.height(12.dp))

        if (filterOpen) {
            TSCard(corner = 16, content = {
                Column {
                    SectionHeader(title = "Filters", action = "Clear", onAction = { selectedCategoryState.value = "All" })
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PillChip("All", selected = selectedCategory == "All") { selectedCategoryState.value = "All" }
                        PillChip("Hotels", selected = selectedCategory == "Hotels") { selectedCategoryState.value = "Hotels" }
                        PillChip("Resorts", selected = selectedCategory == "Resorts") { selectedCategoryState.value = "Resorts" }
                        PillChip("Homestays", selected = selectedCategory == "Homestays") { selectedCategoryState.value = "Homestays" }
                    }
                    Spacer(Modifier.height(10.dp))
                    SectionHeader(title = "Price Range")
                    Spacer(Modifier.height(6.dp))
                    PillChip("Under ₹5,000", selected = false, onClick = {})
                    PillChip("₹5,000 - ₹10,000", selected = false, onClick = {})
                    PillChip("Above ₹10,000", selected = false, onClick = {})
                    Spacer(Modifier.height(10.dp))
                    SectionHeader(title = "Property Type")
                    PillChip("Hotel", selected = false, onClick = {})
                    PillChip("Resort", selected = false, onClick = {})
                    PillChip("Homestay", selected = false, onClick = {})
                    Spacer(Modifier.height(16.dp))
                }
            })
            Spacer(Modifier.height(16.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PillChip("All", selected = selectedCategory == "All") { selectedCategoryState.value = "All" }
            PillChip("Hotels", selected = selectedCategory == "Hotels") { selectedCategoryState.value = "Hotels" }
            PillChip("Resorts", selected = selectedCategory == "Resorts") { selectedCategoryState.value = "Resorts" }
            PillChip("Homestays", selected = selectedCategory == "Homestays") { selectedCategoryState.value = "Homestays" }
        }
        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
                .background(ActionBlueSoft)
                .clip(RoundedCornerShape(10.dp))
        ) {
            Row(
                verticalAlignment = CenterVertically
            ) {
                Text("🧪", fontSize = 14.sp)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Demo Mode — Goa dataset. Prices and ratings are sample values.",
                    fontSize = 10.sp,
                    color = TextSecondary
                )
            }
        }
        Spacer(Modifier.height(12.dp))

        val filtered = if (selectedCategory == "All") DemoData.stays else DemoData.stays.filter { it.tag == selectedCategory }
        filtered.forEach { stay ->
            StayCard(
                stay = stay,
                onBook = { onBook(stay) }
            )
            Spacer(Modifier.height(10.dp))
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
                        Text("🏷️", fontSize = 16.sp)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("Unlock Exclusive Deals", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("Apply promo codes at checkout", fontSize = 11.sp, color = TextSecondary)
                        }
                        Spacer(Modifier.width(8.dp))
                        Text("→", fontSize = 16.sp, color = ActionBlue, modifier = Modifier.weight(1f).clickable { onDeals() })
                    }
                }
            },
            onClick = onDeals
        )
    }
}

@Composable
private fun StayCard(
    stay: com.tourism.app.data.Stay,
    onBook: () -> Unit
) {
    TSCard(
        corner = 16,
        onClick = onBook,
        content = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.Start
                ) {
                    Row(
                        verticalAlignment = CenterVertically
                    ) {
                        Text(stay.emoji, fontSize = 14.sp)
                        Spacer(Modifier.width(6.dp))
                        Text(stay.tag, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = ActionBlue)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(stay.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Spacer(Modifier.height(2.dp))
                    Text(stay.location, fontSize = 12.sp, color = TextSecondary)
                    Spacer(Modifier.height(6.dp))
                    Row(
                        verticalAlignment = CenterVertically
                    ) {
                        RatingRow(rating = stay.rating, reviews = stay.reviews, compact = true)
                        Spacer(Modifier.width(8.dp))
                        Text("₹${stay.pricePerNight} / night", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
                    }
                }
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalAlignment = CenterVertically
                ) {
                    Text("₹${stay.pricePerNight * 3}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = DealRed)
                    Text("3 nights", fontSize = 10.sp, color = TextSecondary)
                    Spacer(Modifier.height(8.dp))
                    PrimaryButton(
                        text = "Select",
                        modifier = Modifier.width(80.dp).height(36.dp),
                        onClick = onBook
                    ) {
                        Text("Select", fontSize = 11.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
