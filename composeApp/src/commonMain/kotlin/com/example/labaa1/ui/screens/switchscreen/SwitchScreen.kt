package com.example.labaa1.ui.screens.switchscreen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SwitchScreen() {
    var checked1 by remember { mutableStateOf(true) }
    var checked2 by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // Звичайний Switch
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = checked1,
                onCheckedChange = { checked1 = it }
            )
            Text(text = "Minimal switch", modifier = Modifier.padding(start = 16.dp))
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = checked2,
                onCheckedChange = { checked2 = it },
                thumbContent = if (checked2) {
                    {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    }
                } else null
            )
            Text(text = "Switch with icon", modifier = Modifier.padding(start = 16.dp))
        }
    }
}