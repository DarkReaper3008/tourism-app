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
import androidx.compose.foundation.text.KeyboardType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tourism.app.ui.components.TSTopBar
import com.tourism.app.ui.components.TSInput
import com.tourism.app.ui.components.PrimaryButton
import com.tourism.app.ui.components.PillChip
import com.tourism.app.ui.components.TSCard
import com.tourism.app.ui.components.Gap
import com.tourism.app.ui.components.MenuRow
import com.tourism.app.ui.theme.ActionBlue
import com.tourism.app.ui.theme.Background
import com.tourism.app.ui.theme.BorderSoft
import com.tourism.app.ui.theme.TextPrimary
import com.tourism.app.ui.theme.TextSecondary
import com.tourism.app.ui.theme.ConfirmedBg
import com.tourism.app.ui.theme.ConfirmedText
import com.tourism.app.ui.theme.ActionBlueSoft

@Composable
fun SignUpScreen(
    onSignUp: (name: String, email: String, phone: String, password: String) -> Unit,
    onLogIn: () -> Unit,
    onBack: () -> Unit
) {
    val nameState = rememberSaveable { mutableStateOf("") }
    val name = nameState.value
    val emailState = rememberSaveable { mutableStateOf("") }
    val email = emailState.value
    val phoneState = rememberSaveable { mutableStateOf("+91 ") }
    val phone = phoneState.value
    val passwordState = rememberSaveable { mutableStateOf("") }
    val password = passwordState.value
    val passwordVisibleState = remember { mutableStateOf(false) }
    val passwordVisible = passwordVisibleState.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        TSTopBar(
            title = "Create Account",
            subtitle = "Join Travel Shield",
            onBack = onBack
        )

        Spacer(Modifier.height(16.dp))

        TSInput(
            label = "Full Name",
            value = name,
            placeholder = "Enter your full name",
            onValueChange = { nameState.value = it }
        )
        Spacer(Modifier.height(12.dp))

        TSInput(
            label = "Email Address",
            value = email,
            placeholder = "you@example.com",
            onValueChange = { emailState.value = it },
            keyboardType = KeyboardType.Email
        )
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            TSInput(
                label = "Phone Number",
                value = phone,
                placeholder = "+91 ",
                onValueChange = { phoneState.value = it },
                keyboardType = KeyboardType.Number
            )
        }
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = password,
                onValueChange = { passwordState.value = it },
                placeholder = { Text("Create password", fontSize = 13.sp, color = TextSecondary) },
                trailingIcon = {
                    IconButton(onClick = { passwordVisibleState.value = !passwordVisibleState.value }) {
                        Icon(
                            imageVector = if (passwordVisibleState.value)
                                Icons.Default.VisibilityOff
                            else
                                Icons.Default.Visibility,
                            contentDescription = "Toggle password visibility",
                            tint = TextSecondary
                        )
                    }
                },
                singleLine = true,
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
        Spacer(Modifier.height(20.dp))

        PrimaryButton(
            text = "Sign Up",
            onClick = { onSignUp(name, email, phone, password) }
        )
        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PillChip(label = "Email", selected = true, onClick = {})
            PillChip(label = "Phone Number", selected = false, onClick = {})
            PillChip(label = "Google", selected = false, onClick = {})
            PillChip(label = "Apple", selected = false, onClick = {})
        }
        Spacer(Modifier.height(16.dp))

        TSCard(
            corner = 14,
            content = {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("💡", fontSize = 16.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Helpful Tip",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Use a valid email and phone number (+91) so you receive booking confirmations and exclusive offers.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        )
        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Already have an account? ", fontSize = 13.sp, color = TextSecondary)
            Text(
                text = "Log In",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = ActionBlue,
                modifier = Modifier.clickable { onLogIn() }
            )
        }
    }
}

@Composable
private fun Spacer(modifier: Modifier = Modifier) {
    androidx.compose.foundation.layout.Spacer(modifier)
}
