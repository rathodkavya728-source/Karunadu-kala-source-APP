package com.example.karunadukalasourcenationalpride

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun LoginScreen(onNavigateToHome: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val backgroundColor = Color(0xFFFFF9EE)
    val pinkColor = Color(0xFFD81B60)
    val yellowColor = Color(0xFFFFC107)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            // Logo
            Logo(yellowColor, pinkColor)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Login",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D2926)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Email Field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Email", color = Color.Gray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.LightGray,
                    unfocusedBorderColor = Color.LightGray,
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Password", color = Color.Gray) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.LightGray,
                    unfocusedBorderColor = Color.LightGray,
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Login Button
            Button(
                onClick = onNavigateToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = pinkColor),
                elevation = ButtonDefaults.elevatedButtonElevation(defaultElevation = 2.dp)
            ) {
                Text("LOGIN", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Continue as Guest Button
            Button(
                onClick = onNavigateToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = yellowColor),
                elevation = ButtonDefaults.elevatedButtonElevation(defaultElevation = 2.dp)
            ) {
                Text("CONTINUE AS GUEST", color = Color(0xFF2D2926), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(32.dp))

            TextButton(onClick = { /* Handle Create Account */ }) {
                Text(
                    text = "Create Account",
                    color = pinkColor,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun Logo(hexagonColor: Color, dropColor: Color) {
    Canvas(modifier = Modifier.size(120.dp)) {
        val radius = size.minDimension / 2
        val centerX = size.width / 2
        val centerY = size.height / 2

        // 1. Draw Hexagon (Yellow)
        val hexagonPath = Path().apply {
            for (i in 0..5) {
                val angle = Math.toRadians(60.0 * i - 90.0)
                val x = centerX + radius * cos(angle).toFloat()
                val y = centerY + radius * sin(angle).toFloat()
                if (i == 0) moveTo(x, y) else lineTo(x, y)
            }
            close()
        }
        drawPath(hexagonPath, color = hexagonColor)

        // 2. Draw Large Pink Pin Shape
        val pinPath = Path().apply {
            val pinRadius = radius * 0.75f
            
            // Start at the bottom tip
            moveTo(centerX, centerY + radius * 0.85f)
            
            // Right curve to top
            cubicTo(
                centerX + pinRadius * 1.3f, centerY + radius * 0.3f,
                centerX + pinRadius * 1.3f, centerY - radius * 0.8f,
                centerX, centerY - radius * 0.8f
            )
            
            // Left curve back to tip
            cubicTo(
                centerX - pinRadius * 1.3f, centerY - radius * 0.8f,
                centerX - pinRadius * 1.3f, centerY + radius * 0.3f,
                centerX, centerY + radius * 0.85f
            )
            close()
        }
        drawPath(pinPath, color = dropColor)

        // 3. Draw White Drop Shape inside
        val whiteDropPath = Path().apply {
            val dropWidth = radius * 0.32f
            val dropHeight = radius * 0.5f
            val dropTopY = centerY - radius * 0.35f
            val dropBottomY = centerY + radius * 0.15f
            
            moveTo(centerX, dropTopY)
            cubicTo(
                centerX + dropWidth, dropTopY + dropHeight * 0.3f,
                centerX + dropWidth, dropBottomY,
                centerX, dropBottomY
            )
            cubicTo(
                centerX - dropWidth, dropBottomY,
                centerX - dropWidth, dropTopY + dropHeight * 0.3f,
                centerX, dropTopY
            )
            close()
        }
        drawPath(whiteDropPath, color = Color.White)
    }
}
