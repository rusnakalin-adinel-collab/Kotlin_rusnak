package com.example.labaa1.ui.screens.progressbar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProgressBarScreen() {

    val currentProgress = 0.7f

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Indeterminate Linear", modifier = Modifier.padding(bottom = 8.dp))
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Determinate Linear", modifier = Modifier.padding(bottom = 8.dp))
            LinearProgressIndicator(progress = { currentProgress }, modifier = Modifier.fillMaxWidth())
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Indeterminate Circular", modifier = Modifier.padding(bottom = 8.dp))
            CircularProgressIndicator()
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Determinate Circular", modifier = Modifier.padding(bottom = 8.dp))
            CircularProgressIndicator(progress = { currentProgress })
        }
    }
}