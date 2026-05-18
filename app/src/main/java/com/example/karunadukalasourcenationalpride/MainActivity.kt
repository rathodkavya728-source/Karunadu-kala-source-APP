package com.example.karunadukalasourcenationalpride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.karunadukalasourcenationalpride.ui.theme.KarunaduKalaSourcenationalPrideTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KarunaduKalaSourcenationalPrideTheme {
                var currentScreen by remember { mutableStateOf("login") }

                if (currentScreen == "login") {
                    LoginScreen { currentScreen = "home" }
                } else {
                    HomeScreen { currentScreen = "login" }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    KarunaduKalaSourcenationalPrideTheme {
        HomeScreen(onLogout = {})
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    KarunaduKalaSourcenationalPrideTheme {
        // We can manually set the state if needed, but HomeScreen defaults to 0 (Home) now
        HomeScreen(onLogout = {})
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    KarunaduKalaSourcenationalPrideTheme {
        LoginScreen(onNavigateToHome = {})
    }
}
