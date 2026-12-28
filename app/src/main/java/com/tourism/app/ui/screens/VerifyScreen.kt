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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.StatusBadge
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.ConfirmedBg
import com.tourism.app.ui.theme.ConfirmedText
import com.tourism.app.data.DemoData

@Composable
fun VerifyScreen(
    onVerify: () -> Unit,
    onBack: () -> Unit
) {
    val phoneState = rememberSaveable { mutableStateOf(DemoData.DEMO_PHONE) }
    val phone = phoneState.value
    val otpDigitsState = rememberSaveable { mutableStateOf(listOf("", "", "", "", "", "")) }
    val otpDigits = otpDigitsState.value
    val secondsRemainingState = remember { mutableStateOf(45) }
    val secondsRemaining = secondsRemainingState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        TSTopBar(
            title = "Verify Your Number",
            subtitle = phone,
            onBack = onBack
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Enter the 6-digit OTP sent to",
            fontSize = 14.sp,
            color = TextSecondary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = phone,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(6) { index ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .border(1.dp, if (otpDigits[index].isNotEmpty()) ActionBlue else BorderSoft, RoundedCornerShape(12.dp))
                ) {
                    Text(
                        text = otpDigits[index],
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = CenterVertically
        ) {
            Text(
                text = "Resend OTP in ${secondsRemaining}s",
                fontSize = 12.sp,
                color = if (secondsRemaining > 0) TextSecondary else ActionBlue,
                fontWeight = if (secondsRemaining > 0) FontWeight.Normal else FontWeight.Bold
            )
        }
        Spacer(Modifier.height(24.dp))

        PrimaryButton(
            text = "Verify",
            enabled = otpDigits.all { it.isNotEmpty() },
            onClick = { onVerify() }
        )
        Spacer(Modifier.height(20.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    Text(
                        text = "Complete Your Profile",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        CheckboxRow(
                            label = "Add profile photo",
                            checked = true,
                            onCheckedChange = {}
                        )
                        Spacer(Modifier.width(16.dp))
                        CheckboxRow(
                            label = "Add travel preferences",
                            checked = false,
                            onCheckedChange = {}
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    CheckboxRow(
                        label = "Set location (optional)",
                        checked = false,
                        onCheckedChange = {}
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = CenterVertically
                    ) {
                        Text("Traveler", fontSize = 14.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "/ Edit Profile",
                            fontSize = 12.sp,
                            color = ActionBlue,
                            modifier = Modifier.clickable {}
                        )
                    }
                }
            }
        )
    }
}

@Composable
private fun CheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { onCheckedChange(it) },
            colors = CheckboxDefaults.colors(
                checkedColor = ActionBlue,
                uncheckedColor = BorderSoft
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(label, fontSize = 13.sp, color = TextPrimary)
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
