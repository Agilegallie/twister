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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aurascientific.twistermission.model.TwisterViewModel
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.theme.*

@Composable
fun MissionControlScreen(navController: NavController, viewModel: TwisterViewModel) {
    val context = LocalContext.current
    val coordinates by viewModel.coordinates.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // Draw Tactical Camera view HUD overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gridSpacing = 80.dp.toPx()
            val gridWidth = size.width
            val gridHeight = size.height
            
            // Draw fine grid lines (HUD look)
            var x = 0f
            while (x < gridWidth) {
                drawLine(
                    color = Color(0x0A00DBE9),
                    start = Offset(x, 0f),
                    end = Offset(x, gridHeight),
                    strokeWidth = 1f
                )
                x += gridSpacing
            }

            var y = 0f
            while (y < gridHeight) {
                drawLine(
                    color = Color(0x0A00DBE9),
                    start = Offset(0f, y),
                    end = Offset(gridWidth, y),
                    strokeWidth = 1f
                )
                y += gridSpacing
            }
        }

        // Background atmosphere glowing
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0x1800DBE9), Color(0x00101415)),
                        radius = 900f
                    )
                )
        )

        // Contents layout
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "STABLE UPLINK",
                        style = MaterialTheme.typography.labelMedium,
                        color = Tertiary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = coordinates,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                        color = OnSurface.copy(alpha = 0.5f)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Tertiary, RoundedCornerShape(5.dp))
                )
            }

            // Video Feed box representing Drone perspective
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 24.dp)
                    .border(BorderStroke(1.dp, Color(0x1EFFFFFF)), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    // Simple animated/simulated HUD scanner lines
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "📷 TACTICAL DRONE CAMERA FEED",
                            style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
                            color = OnSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "AMAZON BASIN INFERNO",
                            style = MaterialTheme.typography.headlineMedium.copy(color = Color.White),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Aerosol Plume Layer: Active\nCoordinates: Tracking Target Alpha",
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                            color = OnSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Deployment Controls
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        Toast.makeText(context, "Deploying Probes...", Toast.LENGTH_SHORT).show()
                        navController.navigate(Screen.Deployment.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "🚀 DEPLOY AURELIA PROBES",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                }

                TextButton(
                    onClick = { navController.navigate(Screen.LiveTelemetry.route) }
                ) {
                    Text(
                        text = "VIEW LIVE TELEMETRY",
                        style = MaterialTheme.typography.labelMedium,
                        color = Tertiary
                    )
                }
            }
        }
    }
}
