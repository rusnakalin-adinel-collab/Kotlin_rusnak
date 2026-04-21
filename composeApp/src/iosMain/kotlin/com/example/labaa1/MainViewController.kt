package com.example.labaa1

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.window.ComposeUIViewController
import org.jetbrains.compose.resources.stringResource
import com.example.labaa1.ui.shared_mobile.main.MainScreen
import labaa1.composeapp.generated.resources.Res
import labaa1.composeapp.generated.resources.find_meeting
import labaa1.composeapp.generated.resources.world_clocks

@OptIn(ExperimentalMaterial3Api::class)
fun MainViewController() = ComposeUIViewController {
    MainScreen {
        TopAppBar(
            title = {
                when (it) {
                    0 -> Text(text = stringResource(Res.string.world_clocks))
                    else -> Text(text = stringResource(Res.string.find_meeting))
                }
            }
        )
    }

}