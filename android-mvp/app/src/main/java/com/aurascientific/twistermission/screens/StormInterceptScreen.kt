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
fun StormInterceptScreen(navController: NavController, viewModel: TwisterViewModel) {
    val context = LocalContext.current
    val windVelocity by viewModel.windVelocity.collectAsState()
    val sessionDuration by viewModel.sessionDuration.collectAsState()
    val isRecording by viewModel.isRecording.collectAsState()
    val probe01 by viewModel.probe01Integrity.collectAsState()
    val probe04 by viewModel.probe04Integrity.collectAsState()

    // Format timer
    val hours = sessionDuration / 3600
    val minutes = (sessionDuration % 3600) / 60
    val seconds = sessionDuration % 60
    val timerString = String.format("%02d:%02d:%02d", hours, minutes, seconds)

    // Pulse animation for recording state
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val recAlpha by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "recAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0x18FF5C00), Color(0x00101415)),
                        radius = 800f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Title
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Storm Intercept HUD",
                    style = MaterialTheme.typography.headlineMedium.copy(color = Color.White),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "VORTEX ALPHA PHASE",
                    style = MaterialTheme.typography.labelMedium,
                    color = Primary
                )
            }

            // Stats Bento Box
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Velocity Box
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x15FFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "VORTEX WIND VELOCITY",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "$windVelocity",
                                style = MaterialTheme.typography.displayLarge.copy(fontSize = 54.sp),
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "MPH",
                                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                                color = Tertiary
                            )
                        }
                    }
                }

                // Probes List
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x15FFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "PROBE INTEGRITY STATUS",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant.copy(alpha = 0.6f)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "P-01 (Inflow Grid)", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp), color = Color.White)
                            Text(text = String.format("%.1f%%", probe01), style = MaterialTheme.typography.labelMedium, color = Tertiary)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "P-04 (Vortex Eye)", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp), color = Color.White)
                            Text(text = String.format("%.1f%%", probe04), style = MaterialTheme.typography.labelMedium, color = Primary)
                        }
                    }
                }

                // Recording Status Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x15FFFFFF)), RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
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
                                text = "SESSION RUNTIME",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurfaceVariant.copy(alpha = 0.6f)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = timerString,
                                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (isRecording) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(Color.Red.copy(alpha = recAlpha), RoundedCornerShape(5.dp))
                                )
                                Text(
                                    text = "REC",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.Red,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else {
                            Text(
                                text = "STANDBY",
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurfaceVariant.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            // Evidence Recording Button
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = {
                        viewModel.toggleRecording()
                        val msg = if (!isRecording) "Recording Evidence..." else "Evidence Recording Paused."
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRecording) Color.Red else Primary
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (isRecording) "🔴 STOP RECORDING" else "🎥 RECORD EVIDENCE",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = if (isRecording) Color.White else OnPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                OutlinedButton(
                    onClick = { navController.navigate(Screen.Evidence.route) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(text = "GENERATE MISSION REPORT", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
