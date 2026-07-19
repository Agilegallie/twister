package com.aurascientific.twistermission.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.theme.*

@Composable
fun AtmosphericDriftScreen(navController: NavController) {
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
                    text = "ATMOSPHERIC DRIFT PLUME",
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Aerosol Plume Layer: Active\nCurvature representation: LEO Orbit Mode",
                    style = MaterialTheme.typography.labelMedium,
                    color = Tertiary
                )
            }

            // Orbital Drift Canvas representation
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
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawRect(color = Color(0xFF0C0F10))

                        // Draw Earth curvature (Arc at the bottom)
                        val earthCenter = Offset(size.width / 2, size.height * 1.6f)
                        val earthRadius = size.height * 0.9f
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(Color(0xFF13222B), Color(0xFF0A0F10)),
                                center = Offset(size.width / 2, size.height * 1.1f),
                                radius = earthRadius
                            ),
                            radius = earthRadius,
                            center = earthCenter
                        )
                        // Atmosphere Glow Line (Blue arc)
                        drawCircle(
                            color = Color(0x6600DBE9),
                            radius = earthRadius + 6f,
                            center = earthCenter,
                            style = Stroke(width = 4f)
                        )

                        // Draw aerosol plume trails (Westward drift from Africa to America)
                        val path = Path().apply {
                            moveTo(size.width * 0.9f, size.height * 0.3f)
                            cubicTo(
                                size.width * 0.7f, size.height * 0.2f,
                                size.width * 0.4f, size.height * 0.5f,
                                size.width * 0.1f, size.height * 0.4f
                            )
                        }
                        drawPath(
                            path = path,
                            color = Color(0x9900DBE9),
                            style = Stroke(width = 16f)
                        )
                        drawPath(
                            path = path,
                            color = Color(0x33FF5C00),
                            style = Stroke(width = 30f)
                        )

                        // Probe Cluster coordinates dots
                        val dots = listOf(
                            Offset(size.width * 0.75f, size.height * 0.28f),
                            Offset(size.width * 0.55f, size.height * 0.35f),
                            Offset(size.width * 0.35f, size.height * 0.42f)
                        )
                        dots.forEach { center ->
                            drawCircle(color = Color(0xFFFFFFFF), radius = 6f, center = center)
                            drawCircle(color = Color(0x6600DBE9), radius = 16f, center = center)
                        }
                    }

                    // Floating telemetry overlays
                    Card(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0x770B0F10))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = "Aerosol Plume Velocity",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurfaceVariant
                            )
                            Text(
                                text = "78 KNOTS",
                                style = MaterialTheme.typography.labelLarge.copy(color = Color.White),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // CTAs
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { navController.navigate(Screen.LiveTelemetry.route) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(text = "BACK TO LIVE TELEMETRY", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
