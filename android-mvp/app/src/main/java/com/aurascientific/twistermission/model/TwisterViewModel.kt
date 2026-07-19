package com.aurascientific.twistermission.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class TwisterViewModel : ViewModel() {

    // Timer Duration State: initial 42m 18s = 2538s
    private val _sessionDuration = MutableStateFlow(2538L)
    val sessionDuration: StateFlow<Long> = _sessionDuration.asStateFlow()

    // Wind Velocity: starts around 214 MPH
    private val _windVelocity = MutableStateFlow(214)
    val windVelocity: StateFlow<Int> = _windVelocity.asStateFlow()

    // Probes integrity states
    private val _probe01Integrity = MutableStateFlow(98.2f)
    val probe01Integrity: StateFlow<Float> = _probe01Integrity.asStateFlow()

    private val _probe04Integrity = MutableStateFlow(64.5f)
    val probe04Integrity: StateFlow<Float> = _probe04Integrity.asStateFlow()

    private val _probe09Critical = MutableStateFlow(true)
    val probe09Critical: StateFlow<Boolean> = _probe09Critical.asStateFlow()

    // Recording State
    private val _isRecording = MutableStateFlow(false)
    val isRecording: StateFlow<Boolean> = _isRecording.asStateFlow()

    // Prototype Launch progress (Overview Screen)
    private val _launchProgress = MutableStateFlow(0f)
    val launchProgress: StateFlow<Float> = _launchProgress.asStateFlow()

    private val _launchStatus = MutableStateFlow("SYSTEMS IDLE")
    val launchStatus: StateFlow<String> = _launchStatus.asStateFlow()

    private val _isLaunching = MutableStateFlow(false)
    val isLaunching: StateFlow<Boolean> = _isLaunching.asStateFlow()

    // NASA Upload progress (Upload Screen)
    private val _uploadProgress = MutableStateFlow(0f)
    val uploadProgress: StateFlow<Float> = _uploadProgress.asStateFlow()

    private val _uploadStatus = MutableStateFlow("READY TO UPLOAD")
    val uploadStatus: StateFlow<String> = _uploadStatus.asStateFlow()

    private val _isUploading = MutableStateFlow(false)
    val isUploading: StateFlow<Boolean> = _isUploading.asStateFlow()

    // Coordinates simulated updates
    private val _coordinates = MutableStateFlow("LAT: 03.46 S | LON: 62.21 W")
    val coordinates: StateFlow<String> = _coordinates.asStateFlow()

    init {
        // Core session timer
        viewModelScope.launch {
            while (true) {
                delay(1000)
                _sessionDuration.value += 1
            }
        }

        // Wind velocity and coordinates fluctuations
        viewModelScope.launch {
            while (true) {
                delay(2000)
                // Wind fluctuates around 210-220
                val delta = Random.nextInt(-3, 4)
                val newSpeed = (_windVelocity.value + delta).coerceIn(195, 235)
                _windVelocity.value = newSpeed

                // Probe integrity fluctuations
                _probe01Integrity.value = (_probe01Integrity.value + Random.nextFloat() * 0.4f - 0.2f).coerceIn(95f, 100f)
                _probe04Integrity.value = (_probe04Integrity.value + Random.nextFloat() * 0.8f - 0.4f).coerceIn(58f, 72f)

                // Occasional drift coordinates changes
                val lat = 3.46 + Random.nextDouble(-0.01, 0.01)
                val lon = 62.21 + Random.nextDouble(-0.01, 0.01)
                _coordinates.value = String.format("LAT: %.4f S | LON: %.4f W", lat, lon)
            }
        }
    }

    fun toggleRecording() {
        _isRecording.value = !_isRecording.value
    }

    fun startLaunchSimulation(onComplete: () -> Unit) {
        if (_isLaunching.value) return
        _isLaunching.value = true
        _launchStatus.value = "LINKING TO PROBE CLUSTER..."
        
        viewModelScope.launch {
            var progress = 0f
            while (progress < 1f) {
                delay(200)
                progress += Random.nextFloat() * 0.15f
                if (progress > 1f) progress = 1f
                _launchProgress.value = progress
            }
            _launchStatus.value = "MISSION CONNECTED. REDIRECTING..."
            delay(1000)
            onComplete()
            // Reset for next launch
            _isLaunching.value = false
            _launchProgress.value = 0f
            _launchStatus.value = "SYSTEMS IDLE"
        }
    }

    fun startUploadSimulation() {
        if (_isUploading.value) return
        _isUploading.value = true
        _uploadStatus.value = "INITIALIZING SECURE LINK..."
        
        viewModelScope.launch {
            var progress = 0f
            while (progress < 1f) {
                delay(300)
                progress += Random.nextFloat() * 0.12f
                if (progress > 1f) progress = 1f
                _uploadProgress.value = progress
                
                _uploadStatus.value = when {
                    progress < 0.2f -> "AUTHENTICATING WITH NASA GATEWAY..."
                    progress < 0.5f -> "COMPRESSING ATMOSPHERIC LOGS..."
                    progress < 0.8f -> "UPLOADING SPECTRAL IMAGE SCHEMAS..."
                    else -> "FINALIZING CHECKSUM VERIFICATION..."
                }
            }
            _uploadStatus.value = "UPLOAD COMPLETE (166.9 GB SENT)"
            delay(1500)
            _isUploading.value = false
            _uploadProgress.value = 0f
            _uploadStatus.value = "READY TO UPLOAD"
        }
    }
}
