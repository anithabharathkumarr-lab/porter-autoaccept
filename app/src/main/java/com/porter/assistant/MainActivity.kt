
package com.porter.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var minFare by remember { mutableStateOf("50") }
                var maxDistance by remember { mutableStateOf("10") }
                var enabled by remember { mutableStateOf(false) }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Text(
                        "Porter AutoAccept",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Text("Booking Assistant v1.0")

                    Card {
                        Column(Modifier.padding(16.dp)) {
                            Text("Automation Status")
                            Row(
                                horizontalArrangement =
                                    Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    if (enabled) "Monitoring enabled"
                                    else "Monitoring disabled"
                                )
                                Switch(
                                    checked = enabled,
                                    onCheckedChange = { enabled = it }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = minFare,
                        onValueChange = { minFare = it },
                        label = { Text("Minimum fare (₹)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = maxDistance,
                        onValueChange = { maxDistance = it },
                        label = { Text("Maximum distance (km)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = { enabled = false },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Stop monitoring")
                    }

                    HorizontalDivider()

                    Text("Booking Filters")
                    Text("Minimum fare: ₹$minFare")
                    Text("Maximum distance: $maxDistance km")

                    Text(
                        "Version 1.0 - Dashboard prototype. " +
                        "No Porter bookings are accessed or accepted yet."
                    )
                }
            }
        }
    }
}
