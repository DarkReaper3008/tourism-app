package com.tourism.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.ActionBlueSoft
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.ConfirmedText
import com.tourism.app.ui.theme.DealRed
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary

/** Full-width rounded primary button used across the flow. */
@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = ActionBlue,
            contentColor = Color.White
        )
    ) {
        Text(text, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
    }
}

/** White rounded container used for all cards in the mockups. */
@Composable
fun TSCard(
    modifier: Modifier = Modifier,
    corner: Int = 20,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val base = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(corner.dp))
    Surface(
        modifier = if (onClick != null) base.clickable { onClick() } else base,
        color = Color.White,
        shape = RoundedCornerShape(corner.dp),
        shadowElevation = 2.dp
    ) {
        Column(Modifier.padding(14.dp), content = content)
    }
}

/** Standard screen header with optional back arrow. */
@Composable
fun TSTopBar(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    action: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
        } else {
            Spacer(Modifier.width(8.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
            if (subtitle != null) {
                Text(subtitle, fontSize = 12.sp, color = TextSecondary)
            }
        }
        if (action != null) action()
    }
}

/** Section header with an optional "View all" action. */
@Composable
fun SectionHeader(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        if (action != null) {
            Text(
                action,
                fontSize = 12.sp,
                color = ActionBlue,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { onAction?.invoke() }
            )
        }
    }
}

/** Rounded filter chip. */
@Composable
fun PillChip(
    label: String,
    selected: Boolean = false,
    onClick: () -> Unit = {}
) {
    val bg = if (selected) ActionBlue else ActionBlueSoft
    val fg = if (selected) Color.White else TextPrimary
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = fg)
    }
}

/** Horizontally scrolling row of chips. */
@Composable
fun ChipRow(chips: List<String>, selected: String? = null, onSelect: (String) -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        chips.forEach { chip ->
            PillChip(chip, selected = chip == selected) { onSelect(chip) }
        }
    }
}

/** Read-only search field matching the mockup look. */
@Composable
fun TSSearchBar(
    value: String,
    placeholder: String,
    onClick: (() -> Unit)? = null,
    onValueChange: ((String) -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(14.dp)
    if (onClick != null) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(shape)
                .background(ActionBlueSoft)
                .clickable { onClick() }
                .padding(horizontal = 14.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Search, null, tint = TextSecondary, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text(value.ifEmpty { placeholder }, fontSize = 13.sp, color = TextSecondary)
            }
            if (trailingIcon != null) {
                Box(Modifier.align(Alignment.CenterEnd)) { trailingIcon() }
            }
        }
    } else {
        OutlinedTextField(
            value = value,
            onValueChange = { onValueChange?.invoke(it) },
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextSecondary) },
            leadingIcon = {
                Icon(Icons.Default.Search, null, tint = TextSecondary, modifier = Modifier.size(20.dp))
            },
            trailingIcon = trailingIcon,
            singleLine = true,
            shape = shape,
            modifier = modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = ActionBlueSoft,
                focusedContainerColor = Color.White,
                unfocusedBorderColor = BorderSoft,
                focusedBorderColor = ActionBlue
            )
        )
    }
}

/** Form input with a labeled field used on the Create Account screen. */
@Composable
fun TSInput(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    Column(Modifier.fillMaxWidth()) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TextSecondary)
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 13.sp, color = TextSecondary) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White,
                unfocusedBorderColor = BorderSoft,
                focusedBorderColor = ActionBlue
            )
        )
    }
}

/** Placeholder photo block — used until real imagery is added. */
@Composable
fun PhotoBlock(
    emoji: String,
    modifier: Modifier = Modifier,
    corner: Int = 14,
    gradient: List<Color> = listOf(Color(0xFF7CC0E8), Color(0xFF2F6F8F))
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(corner.dp))
            .background(Brush.linearGradient(gradient)),
        contentAlignment = Alignment.Center
    ) {
        Text(emoji, fontSize = 28.sp)
    }
}

/** Rating row: ⭐ 4.6 · (1,204 reviews). */
@Composable
fun RatingRow(rating: Double, reviews: Int? = null, compact: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("⭐", fontSize = if (compact) 10.sp else 12.sp)
        Spacer(Modifier.width(3.dp))
        Text(
            text = if (reviews != null) "$rating ($reviews reviews)" else "$rating",
            fontSize = if (compact) 11.sp else 12.sp,
            color = TextPrimary,
            fontWeight = FontWeight.Medium
        )
    }
}

/** Small status pill (e.g. "Confirmed"). */
@Composable
fun StatusBadge(text: String, color: Color = ConfirmedText) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text, fontSize = 10.sp, color = color, fontWeight = FontWeight.SemiBold)
    }
}

/** Discount / highlight badge. */
@Composable
fun DiscountBadge(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(DealRed)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text, fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

/** Row with icon + label + chevron, used in lists like "From your profile you can". */
@Composable
fun MenuRow(text: String, icon: String? = null, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(ActionBlueSoft),
                contentAlignment = Alignment.Center
            ) { Text(icon, fontSize = 14.sp) }
            Spacer(Modifier.width(10.dp))
        }
        Text(text, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = TextPrimary, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = TextSecondary, modifier = Modifier.size(18.dp))
    }
}

/** Root scaffold for every screen: light background + vertical scroll. */
@Composable
fun ScreenColumn(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(com.tourism.app.ui.theme.Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        content()
    }
}

/** Thin summary chip used in booking cards and bars. */
@Composable
fun InfoPill(text: String, icon: String? = null) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(ActionBlueSoft)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) { Text(icon, fontSize = 12.sp); Spacer(Modifier.width(4.dp)) }
        Text(text, fontSize = 11.sp, color = ActionBlue, fontWeight = FontWeight.Medium)
    }
}

/** Centered empty/helper text with an emoji, used for placeholder states. */
@Composable
fun PlaceholderNote(emoji: String, title: String, body: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(emoji, fontSize = 34.sp)
        Spacer(Modifier.height(8.dp))
        Text(title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
        Spacer(Modifier.height(4.dp))
        Text(body, fontSize = 12.sp, color = TextSecondary, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

/** Spacer helper. */
@Composable
fun Gap(height: Int) = Spacer(Modifier.height(height.dp))
