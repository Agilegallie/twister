package com.aurascientific.twistermission.screens

import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aurascientific.twistermission.theme.*

@Composable
fun BriefingScreen(navController: NavController) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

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
                        colors = listOf(Color(0x1100DBE9), Color(0x00101415)),
                        radius = 800f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(20.dp)
        ) {
            Text(
                text = "Twister Mission Briefing",
                style = MaterialTheme.typography.headlineLarge.copy(color = Color.White),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "AURA SCIENTIFIC PRE-FLIGHT SPECS",
                style = MaterialTheme.typography.labelMedium.copy(color = Tertiary)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x1AFFFFFF)), RoundedCornerShape(8.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x0AFFFFFF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "1. OBJECTIVE & TARGETS",
                        style = MaterialTheme.typography.labelLarge.copy(color = Primary, fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "The primary objective is the direct entry of F3+ pyrocumulus tornadoes spawned from active mega-fires in the Amazon basin. Telemetry units will track the wind pressure changes, particulate ash sizes, and thermodynamic changes inside the core.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = OnSurface)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x1AFFFFFF)), RoundedCornerShape(8.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x0AFFFFFF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "2. HARDWARE & FLIGHT SPECIFICATIONS",
                        style = MaterialTheme.typography.labelLarge.copy(color = Primary, fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "- Drone Frame: Armored carbon titanium shield.\n" +
                                "- Sensor Probes: Aurelia-04 digital dandelion design.\n" +
                                "- Communications: Encrypted military-grade satellite L5 uplink.\n" +
                                "- Thermal Camera: 8K RAW multispectral camera array.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = OnSurface)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "Downloading Telemetry Logs...", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "DOWNLOAD TELEMETRY LOGS",
                    style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(6.dp),
                border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text(text = "BACK TO OPERATIONS", style = MaterialTheme.typography.labelMedium)
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
