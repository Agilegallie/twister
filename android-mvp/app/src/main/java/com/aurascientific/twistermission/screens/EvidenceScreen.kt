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
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.theme.*

@Composable
fun EvidenceScreen(navController: NavController) {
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
                        colors = listOf(Color(0x1800DBE9), Color(0x00101415)),
                        radius = 800f
                    )
                )
        )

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
                    text = "MISSION EVIDENCE",
                    style = MaterialTheme.typography.headlineMedium.copy(color = Color.White),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "AURA SCIENTIFIC DATA SYNTHESIS",
                    style = MaterialTheme.typography.labelMedium,
                    color = Tertiary
                )
            }

            // Success Summary Box
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .border(BorderStroke(1.dp, Tertiary.copy(alpha = 0.4f)), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x0E00DBE9)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "DATA INTEGRITY: 100% VERIFIED",
                        style = MaterialTheme.typography.labelMedium,
                        color = Tertiary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "MISSION SUCCESS:\nCOUPLING PROVEN",
                        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 26.sp, lineHeight = 32.sp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Atmospheric drift patterns confirm high-altitude aerosol transport between the Amazon basin and mid-latitude convective systems.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                        color = OnSurface.copy(alpha = 0.8f)
                    )
                }
            }

            // Summary Stats Cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val stats = listOf(
                    "ORIGIN" to "Amazon Wildfire",
                    "DRIFT DISTANCE" to "1,200 Miles",
                    "TARGET SYSTEM" to "African Aerosol Plume"
                )
                stats.forEach { (label, value) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(BorderStroke(1.dp, Color(0x10FFFFFF)), RoundedCornerShape(8.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color(0x04FFFFFF)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = OnSurfaceVariant.copy(alpha = 0.5f)
                            )
                            Text(
                                text = value,
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Action Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        Toast.makeText(context, "Generating PDF Report...", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryContainer),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "GENERATE MISSION REPORT",
                        style = MaterialTheme.typography.labelLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                    )
                }

                OutlinedButton(
                    onClick = { navController.navigate(Screen.Splash.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }},
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(1.dp, Color(0x33FFFFFF)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(text = "BACK TO OPERATIONS ROOM", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
