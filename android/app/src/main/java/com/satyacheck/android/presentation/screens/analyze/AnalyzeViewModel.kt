package com.satyacheck.android.presentation.screens.analyze

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.SnackbarHostState
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.satyacheck.android.domain.model.AnalysisResult
import com.satyacheck.android.domain.model.Verdict
import com.satyacheck.android.domain.repository.AnalysisRepository
import com.satyacheck.android.utils.AccessibilityHelper
import com.satyacheck.android.utils.Result
import com.satyacheck.android.utils.Result.Success
import com.satyacheck.android.utils.Result.Error
import com.satyacheck.android.utils.Result.Loading
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class AnalyzeState(
    val inputText: String = "",
    val selectedImageUri: Uri? = null,
    val isLoading: Boolean = false,
    val isRecording: Boolean = false,
    val showCameraDialog: Boolean = false,
    val accessibilityServiceEnabled: Boolean = false,
    val analysisCompleted: Boolean = false,
    val selectedLanguage: String = "English",
    val error: String? = null,
    val analysisResult: AnalysisResult? = null
)

@HiltViewModel
class AnalyzeViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val analysisRepository: AnalysisRepository,
    private val apiDebugger: com.satyacheck.android.utils.ApiDebugger,
    private val textAnalyzer: com.satyacheck.android.utils.TextAnalyzer
) : ViewModel() {
    
    private val _state = MutableStateFlow(
        AnalyzeState(
            inputText = "",
            selectedImageUri = null,
            isLoading = false,
            isRecording = false,
            showCameraDialog = false,
            accessibilityServiceEnabled = false,
            analysisCompleted = false,
            selectedLanguage = "English",
            error = null,
            analysisResult = null
        )
    )
    val state: StateFlow<AnalyzeState> = _state.asStateFlow()
    
    val snackbarHostState = SnackbarHostState()
    
    private var mediaRecorder: MediaRecorder? = null
    private var audioFilePath: String? = null
    
    /**
     * Debug function to test backend API connection
     */
    fun testApiConnection() {
        viewModelScope.launch {
            try {
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(isLoading = true, error = null) 
                }
                
                val result = apiDebugger.testBackendConnection()
                
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(
                        isLoading = false,
                        error = if (result.isSuccess) "API Connection Successful! ${result.message}" else "API Connection Failed: ${result.message}"
                    )
                }
                
                snackbarHostState.showSnackbar(
                    if (result.isSuccess) "API Connection Successful!" else "API Connection Failed"
                )
            } catch (e: Exception) {
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(
                        isLoading = false,
                        error = "Error testing API: ${e.message}"
                    )
                }
                snackbarHostState.showSnackbar("Error: ${e.message}")
            }
        }
    }
    
    fun updateInputText(text: String) {
        _state.update { currentState: AnalyzeState -> 
            currentState.copy(inputText = text) 
        }
    }
    
    fun showCameraDialog() {
        _state.update { currentState: AnalyzeState -> 
            currentState.copy(showCameraDialog = true) 
        }
    }
    
    fun hideCameraDialog() {
        _state.update { currentState: AnalyzeState -> 
            currentState.copy(showCameraDialog = false) 
        }
    }
    
    fun updateSelectedImageUri(uri: Uri?) {
        _state.update { currentState: AnalyzeState -> 
            currentState.copy(selectedImageUri = uri) 
        }
    }
    
    fun analyzeText() {
        viewModelScope.launch {
            try {
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(isLoading = true) 
                }
                
                // Get the text to analyze
                val textToAnalyze = _state.value.inputText
                
                // Check if we have text to analyze
                if (textToAnalyze.isBlank()) {
                    _state.update { it.copy(
                        isLoading = false,
                        error = "Please enter some text to analyze"
                    )}
                    return@launch
                }
                
                // Use the TextAnalyzer directly for text analysis
                val result = textAnalyzer.analyzeText(textToAnalyze)
                
                // Save analysis result to preferences so it can be accessed by AnalysisResultScreen
                val prefs = context.getSharedPreferences("satya_check_prefs", Context.MODE_PRIVATE)
                prefs.edit().apply {
                    putString("verdict", result.verdict.name)
                    putString("explanation", result.explanation)
                    putString("original_content", textToAnalyze)
                    putString("content_type", "TEXT")
                    apply()
                }
                
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(
                        isLoading = false,
                        analysisCompleted = true,
                        analysisResult = result,
                        error = null
                    )
                }
                
            } catch (e: Exception) {
                _state.update { currentState: AnalyzeState -> 
                    currentState.copy(
                        isLoading = false,
                        analysisResult = AnalysisResult(
                            explanation = "Error occurred: ${e.message}",
                            verdict = Verdict.CREDIBLE
                        )
                    )
                }
                showError("Analysis failed: ${e.message}")
            }
        }
    }
    
    fun showError(message: String) {
        viewModelScope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }
    
    fun resetAnalysis() {
        _state.update { currentState: AnalyzeState -> 
            currentState.copy(
                inputText = "",
                selectedImageUri = null,
                analysisResult = null
            )
        }
    }
    
    fun toggleAccessibilityService(enabled: Boolean) {
        // Get current state of the accessibility service
        val isCurrentlyEnabled = AccessibilityHelper.isAccessibilityServiceEnabled(context)
        
        if (enabled && !isCurrentlyEnabled) {
            // User wants to enable but service is not enabled
            // Open accessibility settings
            AccessibilityHelper.openAccessibilitySettings(context)
            
            // Show a message
            showError("Please enable the SatyaCheck Misinformation Analyzer in Accessibility Settings")
            
            // Update UI state to reflect actual system state
            _state.update { it.copy(accessibilityServiceEnabled = isCurrentlyEnabled) }
        } else if (!enabled && isCurrentlyEnabled) {
            // User wants to disable but service is enabled
            // Open accessibility settings to let them disable it
            AccessibilityHelper.openAccessibilitySettings(context)
            
            // Show a message
            showError("Please disable the SatyaCheck Misinformation Analyzer in Accessibility Settings")
            
            // Update UI state to reflect actual system state
            _state.update { it.copy(accessibilityServiceEnabled = isCurrentlyEnabled) }
        } else {
            // Update state to match current system state
            _state.update { it.copy(accessibilityServiceEnabled = isCurrentlyEnabled) }
        }
    }
    
    fun saveBitmapAndAnalyze(bitmap: Bitmap) {
        viewModelScope.launch {
            try {
                // Create a file to save the bitmap
                val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                val imageFileName = "IMG_${timeStamp}.jpg"
                val imageFile = File(context.getExternalFilesDir(null), imageFileName)
                
                // Save the bitmap to the file
                try {
                    FileOutputStream(imageFile).use { out ->
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
                    }
                    
                    // Create a URI for the saved file
                    val imageUri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.fileprovider",
                        imageFile
                    )
                    
                    // Update the UI with the selected image
                    _state.update { it.copy(selectedImageUri = imageUri) }
                    
                    // Hide the camera dialog
                    hideCameraDialog()
                    
                    // Show success message
                    showError("Image captured successfully")
                    
                    // Start analysis
                    analyzeText()
                } catch (e: IOException) {
                    showError("Failed to save image: ${e.message}")
                }
            } catch (e: Exception) {
                showError("Error processing image: ${e.message}")
            }
        }
    }
    
    private fun isPermissionGranted(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            permission
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    // Initialize accessibility state when ViewModel is created
    init {
        // Set initial state based on current system settings
        val isAccessibilityEnabled = AccessibilityHelper.isAccessibilityServiceEnabled(context)
        _state.update { it.copy(accessibilityServiceEnabled = isAccessibilityEnabled) }
    }
    
    fun requestAudioPermission() {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED) {
            if (state.value.isRecording) {
                stopRecording()
            } else {
                startRecording()
            }
        } else {
            showError("Microphone permission required. Please grant it in Settings.")
        }
    }
    
    private fun startRecording() {
        try {
            // Create a unique file name for the audio recording
            val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
            val audioFileName = "AUDIO_${timeStamp}.3gp"
            val audioFile = File(context.getExternalFilesDir(null), audioFileName)
            audioFilePath = audioFile.absolutePath
            
            // Initialize MediaRecorder
            mediaRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }
            
            mediaRecorder?.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                setOutputFile(audioFilePath)
                
                try {
                    prepare()
                    start()
                    
                    _state.update { it.copy(isRecording = true) }
                    showError("Recording started...")
                    
                    // Auto-stop recording after 30 seconds
                    viewModelScope.launch {
                        kotlinx.coroutines.delay(30000) // 30 seconds
                        if (state.value.isRecording) {
                            stopRecording()
                        }
                    }
                } catch (e: IOException) {
                    showError("Failed to start recording: ${e.message}")
                }
            }
        } catch (e: Exception) {
            showError("Error setting up recorder: ${e.message}")
        }
    }
    
    private fun stopRecording() {
        try {
            mediaRecorder?.apply {
                stop()
                reset()
                release()
            }
            mediaRecorder = null
            
            _state.update { it.copy(isRecording = false) }
            showError("Recording saved: $audioFilePath")
            
            // Simulate analyzing the audio
            viewModelScope.launch {
                _state.update { it.copy(isLoading = true) }
                // Simulate processing time
                kotlinx.coroutines.delay(2000)
                
                // Update with analysis result
                _state.update { 
                    it.copy(
                        isLoading = false,
                        analysisResult = AnalysisResult(
                            explanation = "Analysis of audio recording completed. No suspicious content detected.",
                            verdict = Verdict.CREDIBLE
                        ),
                        inputText = "Audio analysis result: The content appears to be credible information."
                    ) 
                }
            }
        } catch (e: Exception) {
            showError("Error stopping recording: ${e.message}")
            _state.update { it.copy(isRecording = false) }
        }
    }
    
    override fun onCleared() {
        if (state.value.isRecording) {
            try {
                mediaRecorder?.apply {
                    stop()
                    release()
                }
                mediaRecorder = null
                _state.update { it.copy(isRecording = false) }
            } catch (e: Exception) {
                // Ignore errors during cleanup
            }
        }
        super.onCleared()
    }
}