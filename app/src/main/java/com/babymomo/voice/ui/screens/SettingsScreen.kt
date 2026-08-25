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
fun SettingsScreen(
    onBack: () -> Unit,
    onNavigateToDictionary: () -> Unit,
    onNavigateToShortcuts: () -> Unit,
    onNavigateToModelManager: () -> Unit,
    onNavigateToDiagnostics: () -> Unit,
    onNavigateToPrivacy: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Voice & Transcription
            Text(
                text = "Voice & Transcription",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SettingsItem("Language", "Auto-detect") { /* TODO */ }
            SettingsItem("Whisper Model", "Not installed") { onNavigateToModelManager() }
            SettingsItem("Output", "Momo Text Area") { /* TODO */ }

HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // AI
            Text(
                text = "AI",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SettingsItem("Smart Mode Model", "Not installed") { onNavigateToModelManager() }
            SettingsItem("Advanced Mode", "Not installed") { onNavigateToModelManager() }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Tools
            Text(
                text = "Tools",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SettingsItem("Personal Dictionary", "0 terms") { onNavigateToDictionary() }
            SettingsItem("Shortcuts", "0 shortcuts") { onNavigateToShortcuts() }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // System
            Text(
                text = "System",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            SettingsItem("Model Manager", "") { onNavigateToModelManager() }
            SettingsItem("Diagnostics", "") { onNavigateToDiagnostics() }
            SettingsItem("Send Feedback", "") { /* TODO */ }
            SettingsItem("Privacy", "") { onNavigateToPrivacy() }
            SettingsItem("About", "v0.1.0") { /* TODO */ }
            SettingsItem("AI & Open Source Licenses", "") { /* TODO */ }
        }
    }
}

@Composable
private fun SettingsItem(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = if (subtitle.isNotEmpty()) {{ Text(subtitle) }} else null,
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    )
}