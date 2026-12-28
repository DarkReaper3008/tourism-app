package com.tourism.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary

data class BottomTab(
    val route: String,
    val icon: String,
    val label: String
)

val BottomTabs = listOf(
    BottomTab("explore", "🔍", "Explore"),
    BottomTab("itinerary", "📅", "Itinerary"),
    BottomTab("bookings", "✈️", "Bookings"),
    BottomTab("deals", "🏷️", "Deals"),
    BottomTab("safety", "🛡️", "Safety")
)

@Composable
fun TravelBottomNav(
    currentRoute: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedTabState = remember { mutableStateOf(currentRoute) }
    val selectedTab = selectedTabState.value

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .background(Color.White)
            .border(1.dp, BorderSoft, RoundedCornerShape(20.dp)),
        color = Color.White,
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            BottomTabs.forEach { tab ->
                val isSelected = selectedTab == tab.route
                IconButton(
                    onClick = {
                        selectedTabState.value = tab.route
                        onTabSelected(tab.route)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = tab.icon,
                            fontSize = 22.sp,
                            modifier = Modifier.alpha(if (isSelected) 1f else 0.7f)
                        )
                        Text(
                            text = tab.label,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isSelected) ActionBlue else TextSecondary,
                            modifier = Modifier.alpha(if (isSelected) 1f else 0.7f)
                        )
                    }
                }
            }
        }
    }
}

/** Simple gradient icon box for hero / logo placeholders. */
@Composable
fun IconBox(
    emoji: String,
    modifier: Modifier = Modifier,
    size: Int = 64,
    gradient: List<Color> = listOf(Color(0xFF0B2545), Color(0xFF1A6FE8))
) {
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(gradient)),
        contentAlignment = Alignment.Center
    ) {
        Text(emoji, fontSize = (size * 0.6f).sp)
    }
}
