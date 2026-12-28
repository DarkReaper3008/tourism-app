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
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.SectionHeader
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
import com.tourism.app.ui.theme.DealRed
import com.tourism.app.data.DemoData

@Composable
fun SafetyScreen(
    onBack: () -> Unit,
    onNavigateBottomTab: (String) -> Unit,
    currentRoute: String
) {
    val trustedSharingState = rememberSaveable { mutableStateOf(false) }
    val trustedSharing = trustedSharingState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        TSTopBar(
            title = "Safety Hub",
            subtitle = "Travel Shield Safety & Assistance",
            onBack = onBack
        )

        Spacer(Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp)
                .background(DealRed.copy(alpha = 0.10f))
                .border(1.dp, DealRed.copy(alpha = 0.30f), RoundedCornerShape(10.dp))
        ) {
            Text(
                text = "⚠️ Travel Shield is not a replacement for police, hospitals, emergency responders, insurance companies, or professional services.",
                fontSize = 11.sp,
                color = DealRed,
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(Modifier.height(12.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    SectionHeader(title = "Trip Profile", action = "Edit", onAction = {})
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        InfoPill(text = "Goa · 12 Oct - 15 Oct", icon = "📍")
                        Spacer(Modifier.width(8.dp))
                        InfoPill(text = "3 Days · 2 Travellers", icon = "👥")
                        Spacer(Modifier.width(8.dp))
                        InfoPill(text = "Demo Mode", icon = "🧪")
                    }
                }
            }
        )
        Spacer(Modifier.height(12.dp))

        SectionHeader(title = "Emergency Contact Hub")
        Spacer(Modifier.height(8.dp))
        DemoData.emergencyContacts.forEach { contact ->
            EmergencyRow(contact = contact)
            Spacer(Modifier.height(6.dp))
        }
        Spacer(Modifier.height(12.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        Text("👥", fontSize = 16.sp)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("Trusted Contact Sharing", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("Share live trip status with family", fontSize = 11.sp, color = TextSecondary)
                        }
                        Spacer(Modifier.width(8.dp))
                        Switch(
                            checked = trustedSharing,
                            onCheckedChange = { trustedSharingState.value = it },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = ActionBlue,
                                checkedThumbColor = Color.White,
                                uncheckedTrackColor = BorderSoft
                            )
                        )
                    }
                }
            }
        )
        Spacer(Modifier.height(12.dp))

        SectionHeader(title = "Travel Document Vault")
        Spacer(Modifier.height(8.dp))
        DemoData.docChecklist.forEachIndexed { index, doc ->
            DocRow(doc = doc, onCheckedChange = { checked ->
                // state handled in parent via DemoStateRepository
            })
            Spacer(Modifier.height(6.dp))
        }
        Spacer(Modifier.height(12.dp))

        SectionHeader(title = "Travel Alerts")
        Spacer(Modifier.height(8.dp))
        AlertCard(
            title = "Weather Alert",
            message = "Heavy rain expected in Goa this weekend. Plan indoor activities.",
            type = "weather"
        )
        Spacer(Modifier.height(8.dp))
        AlertCard(
            title = "Route Advisory",
            message = "Goa-Mumbai highway partial closure near Ratnagiri. Allow extra travel time.",
            type = "route"
        )
        Spacer(Modifier.height(12.dp))

        SectionHeader(title = "Assistance Directory")
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AssistanceChip(label = "Police", icon = "👮", modifier = Modifier.weight(1f))
            AssistanceChip(label = "Ambulance", icon = "🚑", modifier = Modifier.weight(1f))
            AssistanceChip(label = "Fire", icon = "🔥", modifier = Modifier.weight(1f))
            AssistanceChip(label = "Tourist Help", icon = "📞", modifier = Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))

        SectionHeader(title = "Emergency Checklist")
        Spacer(Modifier.height(8.dp))
        EmergencyChecklistItem(text = "Save emergency numbers to contacts", checked = true)
        EmergencyChecklistItem(text = "Share trip itinerary with trusted contact", checked = trustedSharing)
        EmergencyChecklistItem(text = "Carry ID and insurance documents", checked = false)
        EmergencyChecklistItem(text = "Know nearest hospital location", checked = false)
        Spacer(Modifier.height(12.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    SectionHeader(title = "Premium Planning (Planning Assumption)", action = "Upgrade", onAction = {})
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        Column {
                            Text("Free", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("₹0", fontSize = 11.sp, color = TextSecondary)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Premium Monthly", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("₹99/month", fontSize = 11.sp, color = TextSecondary)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Premium Annual", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("₹799/year", fontSize = 11.sp, color = TextSecondary)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Institutional", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("Custom", fontSize = 11.sp, color = TextSecondary)
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Pricing tiers are planning assumptions pending user testing. Not final.",
                        fontSize = 10.sp,
                        color = TextSecondary
                    )
                }
            }
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun EmergencyRow(contact: com.tourism.app.data.EmergencyContact) {
    TSCard(
        corner = 12,
        content = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(contact.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text("${contact.relation} · ${contact.phone}", fontSize = 11.sp, color = TextSecondary)
                }
                Box(
                    modifier = Modifier
                        .clickable { /* simulated call confirmation */ }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .background(ActionBlueSoft)
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Text("Call", fontSize = 11.sp, color = ActionBlue, fontWeight = FontWeight.Bold)
                }
            }
        }
    )
}

@Composable
private fun DocRow(doc: com.tourism.app.data.DocItem, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = CenterVertically
    ) {
        Checkbox(
            checked = doc.checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = ActionBlue,
                uncheckedColor = BorderSoft
            )
        )
        Spacer(Modifier.width(8.dp))
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(doc.title, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
            Text(doc.subtitle, fontSize = 11.sp, color = TextSecondary)
        }
    }
}

@Composable
private fun AlertCard(title: String, message: String, type: String) {
    val accent = when (type) {
        "weather" -> Color(0xFF1A6FE8)
        "route" -> Color(0xFFF5A623)
        else -> Color(0xFF607085)
    }
    TSCard(
        corner = 12,
        content = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(28.dp).clip(RoundedCornerShape(7.dp)).background(accent.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (type == "weather") "🌧️" else "⚠️", fontSize = 14.sp)
                }
                Spacer(Modifier.width(8.dp))
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Text(message, fontSize = 11.sp, color = TextSecondary)
                }
            }
        }
    )
}

@Composable
private fun AssistanceChip(label: String, icon: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(44.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
            .border(1.dp, BorderSoft, RoundedCornerShape(10.dp))
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(icon, fontSize = 16.sp)
            Spacer(Modifier.width(6.dp))
            Text(label, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
        }
    }
}

@Composable
private fun EmergencyChecklistItem(text: String, checked: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { /* demo only */ },
            colors = CheckboxDefaults.colors(
                checkedColor = ConfirmedText,
                uncheckedColor = BorderSoft
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 13.sp, color = TextPrimary)
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
