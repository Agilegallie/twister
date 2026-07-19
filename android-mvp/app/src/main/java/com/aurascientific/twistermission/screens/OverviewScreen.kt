package com.aurascientific.twistermission.screens

import androidx.compose.ui.text.style.TextAlign
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.aurascientific.twistermission.model.TwisterViewModel
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.theme.*

@Composable
fun OverviewScreen(navController: NavController, viewModel: TwisterViewModel) {
    val scrollState = rememberScrollState()

    val launchProgress by viewModel.launchProgress.collectAsState()
    val launchStatus by viewModel.launchStatus.collectAsState()
    val isLaunching by viewModel.isLaunching.collectAsState()

    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // Subtle blue-orange background gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x11FF5C00), // top glow
                            Color(0x00101415),
                            Color(0x1100DBE9)  // bottom glow
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // Success Header / Active Indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    modifier = Modifier.border(1.dp, Color(0x33FF5C00), RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0x1AFF5C00)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(
                                    PrimaryContainer.copy(alpha = pulseAlpha),
                                    RoundedCornerShape(4.dp)
                                )
                        )
                        Text(
                            text = "MISSION STATUS: ACTIVE",
                            style = MaterialTheme.typography.labelMedium.copy(color = PrimaryContainer),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main H1 Title
            Text(
                text = "PROBING THE EYE OF THE PYRO-TORNADO.",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 32.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 38.sp
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Hypothesis Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        border = BorderStroke(1.dp, Color(0x1AFFFFFF)),
                        shape = RoundedCornerShape(8.dp)
                    ),
                colors = CardDefaults.cardColors(containerColor = Color(0x0AFFFFFF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "SCIENTIFIC HYPOTHESIS",
                        style = MaterialTheme.typography.labelMedium,
                        color = Tertiary,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Investigating the Wildfire-Tornado Coupling (WTC): Twister aims to prove that intense heat fluxes from mega-fires create localized low-pressure vortices, capable of sustaining F3+ tornadoes within the fire perimeter, facilitating rapid fuel transport and oxygenation.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = OnSurface, fontSize = 14.sp),
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Operational Roadmap Title
            Text(
                text = "Operational Roadmap",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Roadmap Phases (Scrollable Vertical List of Cards)
            val roadmapPhases = listOf(
                Triple("PHASE ONE", "SPLASH", "Rapid deployment of buoy-anchored sensors into the inflow layer of the approaching fire front."),
                Triple("PHASE TWO", "CONTROL", "Establishing encrypted satellite link with autonomous drones for 3D atmospheric mapping."),
                Triple("IN PROGRESS", "DRIFT", "Passive probe trajectory modeling. Real-time telemetry monitoring for vortex touchdown signals."),
                Triple("PHASE FOUR", "INTERCEPT", "Direct penetration of the tornado core using armored Ground-Intercept Units (GIU)."),
                Triple("PHASE FIVE", "EVIDENCE", "Retrieval of hardened data modules and synthesis of chemical ash samples for isotopic analysis.")
            )

            roadmapPhases.forEachIndexed { index, (phase, name, desc) ->
                val isActive = name == "DRIFT"
                val borderGlow = if (isActive) BorderStroke(1.dp, Tertiary.copy(alpha = 0.5f)) else BorderStroke(1.dp, Color(0x1AFFFFFF))
                val backgroundTint = if (isActive) Color(0x0F00DBE9) else Color(0x05FFFFFF)
                val textColor = if (isActive) Tertiary else Primary

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .border(borderGlow, RoundedCornerShape(8.dp)),
                    colors = CardDefaults.cardColors(containerColor = backgroundTint),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = phase,
                                style = MaterialTheme.typography.labelMedium,
                                color = textColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "0${index + 1}",
                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 18.sp),
                                color = Color.White.copy(alpha = 0.1f),
                                fontWeight = FontWeight.Black
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = name,
                            style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp),
                            color = if (isActive) Tertiary else Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = desc,
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                            color = OnSurface.copy(alpha = 0.8f),
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Interactive Live Telemetry Hub Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Tertiary.copy(alpha = 0.3f)), RoundedCornerShape(8.dp)),
                colors = CardDefaults.cardColors(containerColor = Color(0x08FFFFFF)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "LIVE TELEMETRY HUB",
                        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Access the real-time simulation prototype and mission control dashboard.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                        color = OnSurfaceVariant.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            viewModel.startLaunchSimulation {
                                navController.navigate(Screen.LiveTelemetry.route) {
                                    popUpTo(Screen.Overview.route)
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLaunching) Color(0x44FFb59A) else Primary
                        ),
                        shape = RoundedCornerShape(6.dp),
                        enabled = !isLaunching
                    ) {
                        Text(
                            text = if (isLaunching) "ESTABLISHING..." else "LAUNCH PROTOTYPE",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = OnPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        )
                    }

                    if (isLaunching || launchProgress > 0f) {
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = launchProgress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp),
                            color = Tertiary,
                            trackColor = Color(0x33FFFFFF)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = launchStatus,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isLaunching) Tertiary else OnSurfaceVariant.copy(alpha = 0.5f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Developer specs button
            Button(
                onClick = { navController.navigate(Screen.Briefing.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x22FFFFFF)), RoundedCornerShape(6.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0x11FFFFFF)),
                shape = RoundedCornerShape(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(
                            text = "HANDOFF DOCS",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                        Text(
                            text = "Aura v2.4 System Token",
                            style = MaterialTheme.typography.labelMedium,
                            color = OnSurfaceVariant.copy(alpha = 0.5f)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = "Specs",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
