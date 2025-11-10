package com.cyclefy.cyclefy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cyclefy.cyclefy.ui.theme.CyclefyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyclefyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DashboardScreen()
                }
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome to Cyclefy ♻️",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { /* Navigate to Donation Screen */ }) {
            Text("Donation")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { /* Navigate to Barter Screen */ }) {
            Text("Barter")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { /* Navigate to Recycle Screen */ }) {
            Text("Recycling & Repair")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { /* Navigate to Borrow Screen */ }) {
            Text("Borrowing")
        }
    }
}
