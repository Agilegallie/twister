package com.aurascientific.twistermission.navigation

sealed class Screen(val route: String, val title: String) {
    object Splash : Screen("splash", "Splash Screen")
    object Overview : Screen("overview", "Overview")
    object Briefing : Screen("briefing", "Briefing")
    object MissionControl : Screen("control", "Operations")
    object Deployment : Screen("deployment", "Fleet")
    object LiveTelemetry : Screen("telemetry", "Telemetry")
    object StormIntercept : Screen("intercept", "Camera")
    object AtmosphericDrift : Screen("drift", "Drift Map")
    object DataUpload : Screen("upload", "Upload")
    object Evidence : Screen("evidence", "Evidence")
}
