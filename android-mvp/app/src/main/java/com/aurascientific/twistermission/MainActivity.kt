package com.aurascientific.twistermission

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aurascientific.twistermission.model.TwisterViewModel
import com.aurascientific.twistermission.navigation.Screen
import com.aurascientific.twistermission.screens.*
import com.aurascientific.twistermission.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TwisterTheme {
                val navController = rememberNavController()
                val viewModel: TwisterViewModel = viewModel()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // Hide bottom navigation on Splash and Briefing
                val showBottomBar = currentRoute != null && 
                                   currentRoute != Screen.Splash.route && 
                                   currentRoute != Screen.Briefing.route

                Scaffold(
                    bottomBar = {
                        if (showBottomBar) {
                            CustomBottomNavigation(
                                currentRoute = currentRoute,
                                onNavigate = { route ->
                                    navController.navigate(route) {
                                        // Pop up to the start destination of the graph to
                                        // avoid building up a large stack of destinations
                                        popUpTo(Screen.Overview.route) {
                                            saveState = true
                                        }
                                        // Avoid multiple copies of the same destination when
                                        // reselecting the same item
                                        launchSingleTop = true
                                        // Restore state when reselecting a previously selected item
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Splash.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Splash.route) {
                            SplashScreen(navController)
                        }
                        composable(Screen.Overview.route) {
                            OverviewScreen(navController, viewModel)
                        }
                        composable(Screen.Briefing.route) {
                            BriefingScreen(navController)
                        }
                        composable(Screen.MissionControl.route) {
                            MissionControlScreen(navController, viewModel)
                        }
                        composable(Screen.Deployment.route) {
                            DeploymentScreen(navController, viewModel)
                        }
                        composable(Screen.LiveTelemetry.route) {
                            LiveTelemetryScreen(navController, viewModel)
                        }
                        composable(Screen.StormIntercept.route) {
                            StormInterceptScreen(navController, viewModel)
                        }
                        composable(Screen.AtmosphericDrift.route) {
                            AtmosphericDriftScreen(navController)
                        }
                        composable(Screen.DataUpload.route) {
                            DataUploadScreen(navController, viewModel)
                        }
                        composable(Screen.Evidence.route) {
                            EvidenceScreen(navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CustomBottomNavigation(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    // Glassmorphic translucent bottom bar
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(Color(0xE6101415)) // 90% opacity midnight background
            .border(1.dp, Color(0x12FFFFFF), RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Navigation Item: Map
            BottomNavItem(
                label = "Map",
                icon = "🗺️",
                isSelected = currentRoute == Screen.AtmosphericDrift.route,
                onClick = { onNavigate(Screen.AtmosphericDrift.route) }
            )

            // Navigation Item: Camera
            BottomNavItem(
                label = "Camera",
                icon = "📹",
                isSelected = currentRoute == Screen.StormIntercept.route,
                onClick = { onNavigate(Screen.StormIntercept.route) }
            )

            // Navigation Item: Telemetry (Centered, highlights with colored background block)
            Box(
                modifier = Modifier
                    .background(
                        if (currentRoute == Screen.LiveTelemetry.route) Color(0x1AFF5C00) else Color.Transparent,
                        RoundedCornerShape(20.dp)
                    )
                    .clickable { onNavigate(Screen.LiveTelemetry.route) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = "📊", fontSize = 16.sp)
                    Text(
                        text = "Telemetry",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (currentRoute == Screen.LiveTelemetry.route) Primary else OnSurfaceVariant,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavItem(
    label: String,
    icon: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Text(text = icon, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(fontSize = 11.sp),
            color = if (isSelected) Primary else OnSurfaceVariant.copy(alpha = 0.6f),
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}
