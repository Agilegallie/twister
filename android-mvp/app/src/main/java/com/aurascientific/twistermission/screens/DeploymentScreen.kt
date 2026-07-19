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
import androidx.compose.ui.geometry.Offset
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
fun DeploymentScreen(navController: NavController, viewModel: TwisterViewModel) {
    val context = LocalContext.current
    val coordinates by viewModel.coordinates.collectAsState()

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
            // Header Info
            Column {
                Text(
                    text = "AURELIA DEPLOYMENT MAP",
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "AMAZON CANOPY SATELLITE HUD",
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary
                )
            }

            // Simulated Satellite Map View
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp)
                    .border(BorderStroke(1.dp, Color(0x22FFFFFF)), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x05FFFFFF)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Custom Canvas drawing the Amazon River and hot spots
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        // Background shading for forest
                        drawRect(color = Color(0xFF0F1E20))

                        // Draw Simulated River (Blue wavy line)
                        val riverColor = Color(0xFF1E3A44)
                        val riverWidth = 12.dp.toPx()
                        var startX = 0f
                        var startY = size.height * 0.4f
                        val segments = 20
                        val step = size.width / segments
                        for (i in 0 until segments) {
                            val nextX = startX + step
                            val nextY = startY + if (i % 2 == 0) 30f else -30f
                            drawLine(
                                color = riverColor,
                                start = Offset(startX, startY),
                                end = Offset(nextX, nextY),
                                strokeWidth = riverWidth
                            )
                            startX = nextX
                            startY = nextY
                        }

                        // Hotspots (Orange dots represent fires)
                        val fires = listOf(
                            Offset(size.width * 0.2f, size.height * 0.3f),
                            Offset(size.width * 0.5f, size.height * 0.6f),
                            Offset(size.width * 0.8f, size.height * 0.25f),
                            Offset(size.width * 0.6f, size.height * 0.35f)
                        )
                        fires.forEach { offset ->
                            drawCircle(color = Color(0xFFFF5C00), radius = 18f, center = offset)
                            drawCircle(color = Color(0x55FF5C00), radius = 30f, center = offset)
                        }

                        // Active Probes (Cyan dots)
                        val probes = listOf(
                            Offset(size.width * 0.3f, size.height * 0.45f),
                            Offset(size.width * 0.45f, size.height * 0.55f),
                            Offset(size.width * 0.7f, size.height * 0.3f)
                        )
                        probes.forEach { offset ->
                            drawCircle(color = Color(0xFF00DBE9), radius = 10f, center = offset)
                        }
                    }

                    // Tactical HUD values overlays inside the map
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = coordinates,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                        Text(
                            text = "STATUS: CLUSTER DISPERSAL OK",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = Tertiary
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
                        Toast.makeText(context, "Deploying cluster Aurelia-V4...", Toast.LENGTH_SHORT).show()
                        navController.navigate(Screen.LiveTelemetry.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "DEPLOY CLUSTER PROBES",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    OutlinedButton(
                        onClick = { navController.navigate(Screen.StormIntercept.route) },
                        modifier = Modifier.weight(1f).padding(end = 6.dp),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Text(text = "CAMERA VIEW", style = MaterialTheme.typography.labelMedium)
                    }

                    OutlinedButton(
                        onClick = { navController.navigate(Screen.LiveTelemetry.route) },
                        modifier = Modifier.weight(1f).padding(start = 6.dp),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                    ) {
                        Text(text = "TELEMETRY", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }
}
