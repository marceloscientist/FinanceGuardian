package io.mrsantana.financeguardian.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Text("Financial Health")

                Text(
                    text = "72",
                    style = MaterialTheme.typography.displayLarge,
                    color = Color(0xFF2E7D32)
                )

                Text("HEALTHY")

                Text(
                    text = "Building Stability",
                    color = Color.Gray
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Card(
                modifier = Modifier.weight(1f)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text("Risk")

                    Text(
                        text = "35",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.Red
                    )

                }

            }

            Card(
                modifier = Modifier.weight(1f)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text("Stage")

                    Text(
                        text = "BUILDING",
                        color = Color(0xFFF9A825)
                    )

                }

            }

        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Emergency Fund",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "$3,000 / $18,000"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                LinearProgressIndicator(
                    progress = { 0.16f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF2E7D32)
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text("16%")

            }

        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Budget Distribution",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("✅ Essential 65%")

                LinearProgressIndicator(
                    progress = { 0.65f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF2E7D32)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("⚠ Important 20%")

                LinearProgressIndicator(
                    progress = { 0.20f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFF9A825)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("❌ Optional 15%")

                LinearProgressIndicator(
                    progress = { 0.15f },
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.Red
                )

            }

        }

    }

}