package com.aurascientific.twistermission.screens

import android.widget.Toast
import androidx.compose.animation.core.*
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
import androidx.compose.ui.graphics.drawscope.Stroke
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
fun DataUploadScreen(navController: NavController, viewModel: TwisterViewModel) {
    val context = LocalContext.current
    val uploadProgress by viewModel.uploadProgress.collectAsState()
    val uploadStatus by viewModel.uploadStatus.collectAsState()
    val isUploading by viewModel.isUploading.collectAsState()
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Title
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "DATA UPLOAD PORTAL",
                    style = MaterialTheme.typography.headlineMedium.copy(color = Color.White),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "NASA GROUND GATEWAY UPLINK",
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary
                )
            }

            // High-Tech Scientific Hurricane Thermal visualization box (Custom Compose Canvas)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(vertical = 12.dp)
                    .border(BorderStroke(1.dp, Color(0x22FFFFFF)), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0B0F10)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        // Drawing a swirling hurricane eye thermal map representation
                        val center = Offset(size.width / 2, size.height / 2)
                        
                        // Background radar rings
                        for (r in listOf(60.dp, 100.dp, 140.dp)) {
                            drawCircle(
                                color = Color(0x1100DBE9),
                                radius = r.toPx(),
                                center = center,
                                style = Stroke(width = 2f)
                            )
                        }

                        // Drawing Heat map swirl
                        drawCircle(
                            brush = Brush.sweepGradient(
                                colors = listOf(
                                    Color(0xFF003135), // Dark cyan
                                    Color(0xFF00DBE9), // Cyan
                                    Color(0xFFFF5C00), // Orange
                                    Color(0xFFFFB59A), // Light Orange
                                    Color(0xFF93000A), // Red
                                    Color(0xFF003135)
                                ),
                                center = center
                            ),
                            radius = size.height * 0.45f,
                            center = center
                        )

                        // Eye of the storm (black center)
                        drawCircle(
                            color = Color(0xFF0B0F10),
                            radius = 20.dp.toPx(),
                            center = center
                        )

                        // Isometric Grid overlays
                        val gridSpace = 40f
                        var x = 0f
                        while (x < size.width) {
                            drawLine(
                                color = Color(0x11FFFFFF),
                                start = Offset(x, 0f),
                                end = Offset(x + 100f, size.height),
                                strokeWidth = 1f
                            )
                            x += gridSpace
                        }
                    }

                    // Overlay HUD readings
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "LIVE THERMAL SCAN",
                            style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
                            color = Primary,
                            modifier = Modifier.align(Alignment.TopStart)
                        )
                        Text(
                            text = "CORE: 912 MBAR",
                            style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
                            color = Tertiary,
                            modifier = Modifier.align(Alignment.BottomEnd)
                        )
                    }
                }
            }

            // Gathered Packets
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x15FFFFFF)), RoundedCornerShape(8.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "GATHERED PACKETS",
                        style = MaterialTheme.typography.labelMedium,
                        color = OnSurfaceVariant.copy(alpha = 0.6f)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Atmospheric Probes", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                            Text(text = "Aurelia-04 Series", style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp), color = OnSurfaceVariant.copy(alpha = 0.5f))
                        }
                        Text(text = "42.8 GB", style = MaterialTheme.typography.labelLarge, color = Primary)
                    }

                    Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color(0x12FFFFFF)))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Thermal Imaging", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                            Text(text = "8K RAW Spectral", style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp), color = OnSurfaceVariant.copy(alpha = 0.5f))
                        }
                        Text(text = "124.1 GB", style = MaterialTheme.typography.labelLarge, color = Primary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Upload Progress & Action
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {
                        viewModel.startUploadSimulation()
                        Toast.makeText(context, "Initiating NASA Uplink...", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    shape = RoundedCornerShape(6.dp),
                    enabled = !isUploading
                ) {
                    Text(
                        text = if (isUploading) "UPLOADING DATA..." else "UPLOAD DATA TO NASA",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                }

                if (isUploading || uploadProgress > 0f) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        LinearProgressIndicator(
                            progress = uploadProgress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp),
                            color = Tertiary,
                            trackColor = Color(0x33FFFFFF)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = uploadStatus,
                            style = MaterialTheme.typography.labelMedium,
                            color = Tertiary,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                OutlinedButton(
                    onClick = {
                        navController.navigate(Screen.Splash.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(text = "RETURN TO MAIN MENU", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
