package com.aurascientific.twistermission.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aurascientific.twistermission.model.TwisterViewModel
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.theme.*

@Composable
fun LiveTelemetryScreen(navController: NavController, viewModel: TwisterViewModel) {
    val context = LocalContext.current
    val windVelocity by viewModel.windVelocity.collectAsState()
    val coordinates by viewModel.coordinates.collectAsState()
    val probe01 by viewModel.probe01Integrity.collectAsState()
    val probe04 by viewModel.probe04Integrity.collectAsState()
    val probe09Critical by viewModel.probe09Critical.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "LIVE TELEMETRY HUD",
                        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Real-time Amazon wildfire tracking",
                        style = MaterialTheme.typography.labelMedium,
                        color = Tertiary
                    )
                }
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Tertiary, RoundedCornerShape(5.dp))
                )
            }

            // Real-Time Grid Stats
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Wind Velocity Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x1EFFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x06FFFFFF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "WIND VELOCITY",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurfaceVariant.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "$windVelocity",
                                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 36.sp),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                               )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "MPH",
                                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp),
                                    color = Tertiary
                                )
                            }
                        }
                        // Circular indicator represents storm force
                        CircularProgressIndicator(
                            progress = (windVelocity - 150f) / 100f,
                            color = Primary,
                            trackColor = Color(0x1AFFFFFF),
                            modifier = Modifier.size(54.dp),
                            strokeWidth = 6.dp
                        )
                    }
                }

                // Probe Matrix
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x1EFFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x06FFFFFF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "PROBE INTEGRITY MATRIX",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant.copy(alpha = 0.6f)
                        )

                        // Probe 01
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "P-01 (Active Inflow)", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp), color = Color.White)
                            Text(
                                text = String.format("%.1f%%", probe01),
                                style = MaterialTheme.typography.labelMedium,
                                color = Tertiary
                            )
                        }

                        // Probe 04
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "P-04 (Internal Vortex)", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp), color = Color.White)
                            Text(
                                text = String.format("%.1f%%", probe04),
                                style = MaterialTheme.typography.labelMedium,
                                color = Primary
                            )
                        }

                        // Probe 09
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "P-09 (Debris Shield)", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp), color = Color.White)
                            Text(
                                text = "CRIT",
                                style = MaterialTheme.typography.labelMedium,
                                color = Error,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Coordinates panel
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x1EFFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x06FFFFFF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "CURRENT COORDINATES",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = coordinates,
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 16.sp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // CTAs
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        Toast.makeText(context, "Initiating Data Upload...", Toast.LENGTH_SHORT).show()
                        navController.navigate(Screen.DataUpload.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "UPLOAD TO NASA",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = {
                            Toast.makeText(context, "Deploying Aurelia probes...", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.weight(1f).padding(end = 6.dp),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Text(text = "DEPLOY PROBES", style = MaterialTheme.typography.labelMedium)
                    }

                    OutlinedButton(
                        onClick = { navController.navigate(Screen.StormIntercept.route) },
                        modifier = Modifier.weight(1f).padding(start = 6.dp),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Text(text = "INTERCEPT HUD", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
