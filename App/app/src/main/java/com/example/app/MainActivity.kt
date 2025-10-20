package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.ui.theme.AppTheme
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                AppNavigation()

            }
        }
    }
}

object Screen {
    const val HOME = "home"
    const val DETAIL = "detail/{itemId}"// Route with a required argument
    const val CALC = "calculator"
    const val TEXT = "text_editor"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.HOME
    ) {
        // --- Home Screen Destination ---
        composable(Screen.HOME) {
            HomeScreen(navController = navController)
        }

        // --- Calculator screen destination
        composable(Screen.CALC) {
            Calculator(navController = navController)
        }
        // --- Text editor screen destination
        composable(Screen.TEXT) {
            TextEditor(navController = navController)
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome to the Super App 👋", modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp))
        Text("Choose one of this buttons to use it", modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp))
        Button(
            onClick = {
                // Navigate to the Detail screen, passing an argument (e.g., "product_123")
                val itemId = "product_123"
                navController.navigate("calculator")
            }
        ) {
            Text("Go to Calculator Screen")
        }
        Button(
            onClick = {
                // Navigate to the Detail screen, passing an argument (e.g., "product_123")
//                val itemId = "product_123"
                navController.navigate("text_editor")
            }
        ) {
            Text("Go to Text Editor")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview(){
    AppTheme {
//        TextEditor(Modifier.fillMaxSize())
        AppNavigation()
    }
}
