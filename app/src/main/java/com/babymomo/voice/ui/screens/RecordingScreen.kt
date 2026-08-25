package com.babymomo.voice.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.babymomo.voice.ui.theme.RecordingRed

@Composable
fun RecordingScreen(
    onTranscriptionComplete: () -> Unit,
    onCancel: () -> Unit
) {
    // TODO: Connect to actual audio capture and transcription state
    var isListening by remember { mutableStateOf(true) }
    var liveText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        // Listening indicator
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (isListening) {
                Text(
                    text = "Listening...",
                    style = MaterialTheme.typography.headlineMedium
                )
            } else {
                Text(
                    text = "Processing...",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(0.6f),
                color = RecordingRed
            )
        }

        // Live transcription
        HorizontalDivider()
        Text(
            text = liveText.ifEmpty { "Live transcription" },
            style = MaterialTheme.typography.bodyLarge,
            color = if (liveText.isNotEmpty()) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
        )
        HorizontalDivider()

        // Controls
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            // Stop button
            FilledTonalButton(
                onClick = onTranscriptionComplete,
                colors = ButtonDefaults.buttonColors(containerColor = RecordingRed)
            ) {
                Icon(Icons.Default.Stop, contentDescription = "Stop")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Stop")
            }

            // Cancel button
            OutlinedButton(onClick = onCancel) {
                Icon(Icons.Default.Close, contentDescription = "Cancel")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cancel")
            }
        }
    }
}
