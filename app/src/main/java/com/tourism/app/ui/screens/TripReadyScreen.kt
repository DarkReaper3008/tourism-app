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
import androidx.compose.foundation.layout.size
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.InfoPill
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.Navy
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.NavyDark
import com.tourism.app.ui.theme.ActionBlueDark
import com.tourism.app.ui.theme.ActionBlueSoft

@Composable
fun TripReadyScreen(
    onExplore: () -> Unit,
    onBookings: () -> Unit,
    onSafety: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Closing hero banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(Navy, NavyDark, ActionBlueDark),
                        start = Alignment.TopCenter,
                        end = Alignment.BottomCenter
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🛡️✈️", fontSize = 40.sp)
                Spacer(Modifier.height(14.dp))
                Text(
                    text = "Enjoy Your Trip!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "You're all set! Sit back, relax and explore.",
                    fontSize = 14.sp,
                    color = Color(0xFFBFD8EE)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Same app. More moments.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9FC3E0)
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // Full category icon strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf(
                Pair("Stay", "🏨"),
                Pair("Travel", "✈️"),
                Pair("Rent", "🚗"),
                Pair("Explore", "📍"),
                Pair("Activities", "🎯"),
                Pair("Food", "🍽️"),
                Pair("Plan", "🗺️")
            ).forEach { (label, emoji) ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(ActionBlueSoft)
                        .size(56.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = CenterHorizontally,
                        verticalAlignment = CenterVertically
                    ) {
                        Text(emoji, fontSize = 20.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = TextPrimary)
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PrimaryButton(
                text = "Back to Explore",
                onClick = onExplore
            )
            Spacer(Modifier.height(12.dp))
            PrimaryButton(
                text = "My Bookings",
                onClick = onBookings
            )
            Spacer(Modifier.height(12.dp))
            PrimaryButton(
                text = "Safety Hub",
                modifier = Modifier.fillMaxWidth(),
                onClick = onSafety
            )
        }
    }
}

/** Inline spacer helper. */
@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
