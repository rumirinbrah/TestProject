package com.jetnsync.testeragp9.network_simulator.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.jetnsync.testeragp9.network_simulator.NetworkProfile
import com.jetnsync.testeragp9.network_simulator.NetworkSimulationConfig

@Composable
fun NetworkSimulationSettingsDialog(
    modifier: Modifier = Modifier ,
    currentProfile: NetworkProfile = NetworkProfile.GOOD ,
    onDismiss: () -> Unit = {} ,
    onConfigChange: (config: NetworkSimulationConfig) -> Unit ,
) {
    var selectedProfile by remember { mutableStateOf(currentProfile) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .heightIn(max = 500.dp) ,
            shape = RoundedCornerShape(16.dp) ,
            tonalElevation = 6.dp ,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp) ,
                horizontalAlignment = Alignment.Start ,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Network Simulator Settings" ,
                    style = MaterialTheme.typography.titleLarge ,
                    fontWeight = FontWeight.Bold
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f , fill = false)
                ) {
                    items(NetworkProfile.entries) { profile ->
                        val isSelected = profile == selectedProfile

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { selectedProfile = profile }
                                .background(
                                    if (isSelected)
                                        MaterialTheme.colorScheme.primaryContainer
                                    else
                                        Color.Transparent
                                )
                                .padding(horizontal = 12.dp , vertical = 12.dp) ,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isSelected ,
                                onClick = { selectedProfile = profile }
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = profile.name ,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                Text("Selected config properties")
                Row(
                    Modifier.fillMaxWidth() ,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        "Latency : ${selectedProfile.config.latencyMs}ms" ,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "Jitter : ${selectedProfile.config.jitterMs}ms" ,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
                Row(
                    Modifier.fillMaxWidth() ,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(
                        "Failure rate : ${selectedProfile.config.failureRate}" ,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "Midway failure : ${selectedProfile.config.midwayFailureRate}" ,
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth() ,
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = {
                            selectedProfile?.let { onConfigChange(it.config) }
                            onDismiss()
                        } ,
                        enabled = selectedProfile != null
                    ) {
                        Text("Apply")
                    }
                }
            }
        }
    }
}