package com.babymomo.voice.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiagnosticsScreen(
    onBack: () -> Unit
) {
    // TODO: Load real device info
    val deviceInfo = remember { listOf(
        "Device" to "Android Emulator",
        "Android Version" to "14",
        "RAM" to "2048 MB",
        "CPU" to "arm64-v8a",
        "Architecture" to "aarch64",
        "Whisper Model" to "Not installed",
        "LLM Model" to "Not installed",
        "Runtime" to "Whisper.cpp",
        "Microphone" to "Available",
        "Storage" to "Available",
        "Offline Status" to "Ready"
    ) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diagnostics") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            deviceInfo.forEach { (label, value) ->
                ListItem(
                    headlineContent = { Text(label) },
                    supportingContent = { Text(value) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* TODO: Run diagnostic tests */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Run Diagnostic")
            }
        }
    }
}