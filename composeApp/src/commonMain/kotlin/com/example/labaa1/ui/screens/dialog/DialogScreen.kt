package com.example.labaa1.ui.screens.dialog

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun DialogScreen() {
    var openAlertDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Button(onClick = { openAlertDialog = true }) { Text("Показати Dialog") }

        if (openAlertDialog) {
            AlertDialog(
                icon = { Icon(Icons.Filled.Info, contentDescription = "Example Icon") },
                title = { Text(text = "Увага") },
                text = { Text(text = "Завнтажити вам вірус на компютер?") },
                onDismissRequest = { openAlertDialog = false },
                confirmButton = {
                    TextButton(onClick = { openAlertDialog = false }) { Text("Confirm") }
                },
                dismissButton = {
                    TextButton(onClick = { openAlertDialog = false }) { Text("Dismiss") }
                }
            )
        }
    }
}