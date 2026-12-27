package com.tourism.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.SectionHeader
import com.tourism.app.ui.components.PillChip
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.InfoPill
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.DealRed
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.data.DemoData

@Composable
fun DealsScreen(
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    val selectedFilterState = rememberSaveable { mutableStateOf("All") }
    val selectedFilter = selectedFilterState.value
    val context: Context = LocalContext.current
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    val filtered = if (selectedFilter == "All") DemoData.deals else DemoData.deals.filter { it.category == selectedFilter }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Exclusive Deals",
            subtitle = "Partner offers for your trip",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "Hotels", "Flights", "Activities", "Rent").forEach { chip ->
                PillChip(
                    label = chip,
                    selected = selectedFilter == chip,
                    onClick = { selectedFilterState.value = chip }
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        filtered.forEach { deal ->
            DealCard(
                deal = deal,
                onCopyCode = { code ->
                    clipboard.setText(ClipData.newPlainText("deal_code", code))
                }
            )
        }

        Spacer(Modifier.height(24.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("ℹ️", fontSize = 16.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "How it works",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Tap a deal code to copy it to your clipboard. Apply it at the partner's website or app during checkout. Travel Shield earns a commission from partner businesses when you book through their offers.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        )
    }
}

@Composable
private fun DealCard(
    deal: com.tourism.app.data.Deal,
    onCopyCode: (String) -> Unit
) {
    val copiedState = remember { mutableStateOf(false) }
    val copied = copiedState.value

    TSCard(
        corner = 16,
        content = {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(deal.emoji, fontSize = 20.sp)
                    Spacer(Modifier.width(10.dp))
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(deal.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Spacer(Modifier.height(2.dp))
                        Text(deal.subtitle, fontSize = 11.sp, color = TextSecondary)
                    }
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(deal.code, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DealRed)
                        Spacer(Modifier.height(4.dp))
                        PrimaryButton(
                            text = if (copied) "Copied!" else "Copy",
                            modifier = Modifier.width(70.dp).height(30.dp),
                            enabled = !copied,
                            onClick = {
                                onCopyCode(deal.code)
                                copiedState.value = true
                            }
                        ) {
                            Text(if (copied) "Copied!" else "Copy", fontSize = 10.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    InfoPill(text = deal.category, icon = "🏷️")
                    DiscountBadgeInline(text = "LIMITED TIME")
                }
            }
        }
    }
}

@Composable
private fun DiscountBadgeInline(text: String) {
    androidx.compose.foundation.layout.Box(
        modifier = androidx.compose.foundation.layout.Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(DealRed)
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(text, fontSize = 9.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
