package com.mnp.skyskanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mnp.skyskanner.ui.theme.SkySkannerTheme

class MainActivity : ComponentActivity() {

    // function called when app starts / activity is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enabling edge-to-edge display
        enableEdgeToEdge()

        setContent {
            SkySkannerTheme {

                // Main screen container
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    FlightscryScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun FlightscryScreen(modifier: Modifier = Modifier) {

    // Full Screen Layout
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5FFF5))
            .padding(24.dp)
    ) {

        // Header Title
        Text(
            text = "Flightscry",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 40.dp),
            style = MaterialTheme.typography.headlineLarge,
            color = Color(0xFF2D6A4F)
        )

        // Flight Information Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),

            // Light green card color
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFD8F3DC)
            )
        ) {

            // Content inside the Card
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // App Title
                Text(
                    text = "Flight Card 0047",
                    style = MaterialTheme.typography.headlineMedium
                )

                // Flight No.
                Text(
                    text = "Flight Number: SK123",
                    style = MaterialTheme.typography.titleMedium
                )

                // Departure
                Text(
                    text = "Departure",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "MAN - 10:30",
                    style = MaterialTheme.typography.bodyLarge
                )

                // Arrival
                Text(
                    text = "Arrival",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "AMS - 13:45",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Footer - add-on
        Text(
            text = "@mohid",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FlightscryPreview() {
    SkySkannerTheme {
        FlightscryScreen()
    }
}