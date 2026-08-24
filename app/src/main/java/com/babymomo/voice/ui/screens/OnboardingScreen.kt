package com.babymomo.voice.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.babymomo.voice.ui.theme.MomoPurple

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit
) {
    // TODO: Multi-page onboarding
    var currentPage by remember { mutableIntStateOf(0) }
    val pages = listOf(
        Triple("Momo Voice", "Speak naturally. Momo writes it.", Icons.Default.Mic),
        Triple("Private by Design", "All processing happens on your device. No voice data leaves your phone.", Icons.Default.Security),
        Triple("Download Models", "Download the speech model to get started. You can add AI models later.", Icons.Default.CloudDownload)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = pages[currentPage].third,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MomoPurple
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = pages[currentPage].first,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = pages[currentPage].second,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Page indicator
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pages.indices.forEach { index ->
                Surface(
                    modifier = Modifier.size(8.dp),
                    shape = MaterialTheme.shapes.extraSmall,
                    color = if (index == currentPage) MomoPurple else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f)
                ) {}
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (currentPage < pages.lastIndex) {
            Button(
                onClick = { currentPage++ },
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text("Next")
            }
        } else {
            Button(
                onClick = onComplete,
                modifier = Modifier.fillMaxWidth(0.7f)
            ) {
                Text("Get Started")
            }
        }
    }
}