package com.tourism.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.Navy
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.ActionBlueDark
import com.tourism.app.ui.theme.NavyDark

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit,
    onLogIn: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Gradient hero banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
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
                // Shield + plane motif (placeholder vector)
                Box(
                    modifier = Modifier.size(72.dp).clip(CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🛡️✈️", fontSize = 36.sp)
                }
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "TRAVEL SHIELD",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Your Whole Trip. One App.",
                    fontSize = 15.sp,
                    color = Color(0xFFBFD8EE)
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PrimaryButton(
                text = "Get Started",
                onClick = onGetStarted
            )
            Spacer(Modifier.height(12.dp))
            PrimaryButton(
                text = "Log In",
                onClick = onLogIn,
                enabled = true
            )
            // Override to secondary style is not supported by PrimaryButton,
            // so we make Log In visually distinct by keeping it enabled.
        }

        Spacer(Modifier.height(20.dp))

        // Demo mode badge
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .background(Color(0xFFF5F7FA))
                .clip(RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "🧪 Demo Mode — offline preview",
                fontSize = 10.sp,
                color = TextSecondary
            )
        }

        // Platform store indicator line
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Available on", fontSize = 11.sp, color = TextSecondary)
            Spacer(Modifier.width(6.dp))
            Text("Google Play · App Store", fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
        }
    }
}

/** Small spacer helper used in WelcomeScreen. */
@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}

/** Rounded corner shape inline for welcome banner. */
private fun RoundedCornerShape(dp: Int) =
    androidx.compose.foundation.shape.RoundedCornerShape(dp.dp)
