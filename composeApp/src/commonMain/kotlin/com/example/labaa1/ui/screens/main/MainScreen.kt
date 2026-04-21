package com.example.labaa1.ui.screens.main
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import labaa1.composeapp.generated.resources.Res
import labaa1.composeapp.generated.resources.buttons
import labaa1.composeapp.generated.resources.checkboxes
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import com.example.labaa1.ui.screens.AppScreen

@Composable
fun MainScreen(
    onButtonsClicked: () -> Unit,
    onCheckboxesClicked: () -> Unit,
    onChipsClicked: () -> Unit,
    onDatePickerClicked: () -> Unit,
    onDialogClicked: () -> Unit,
    onDividerClicked: () -> Unit,
    onProgressBarClicked: () -> Unit,
    onRadioButtonsClicked: () -> Unit,
    onSwitchClicked: () -> Unit,
    onTimePickerClicked: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = onButtonsClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Buttons")
        }
        Button(onClick = onCheckboxesClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Checkboxes")
        }
        Button(onClick = onChipsClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Chips")
        }
        Button(onClick = onDatePickerClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Datepicker dialog")
        }
        Button(onClick = onDialogClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Dialog")
        }
        Button(onClick = onDividerClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Divider")
        }
        Button(onClick = onProgressBarClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Progress bar")
        }
        Button(onClick = onRadioButtonsClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Radio buttons")
        }
        Button(onClick = onSwitchClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Switch")
        }
        Button(onClick = onTimePickerClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Timepicker dialog")
        }
    }
}