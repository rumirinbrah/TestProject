package com.jetnsync.testeragp9.network_simulator.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.jetnsync.testeragp9.network_simulator.NetworkProfile
import com.jetnsync.testeragp9.network_simulator.NetworkSimulationConfig
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme

val creamColor = Color(0xFFA67E00)
val coolBlue = Color(0xFF2196F3)

@Composable
fun NetworkSimulationSettingsDialog(
    modifier: Modifier = Modifier ,
    currentProfile: NetworkProfile = NetworkProfile.POOR ,
    onDismiss: () -> Unit = {} ,
    onProfileChange: (profile: NetworkProfile) -> Unit ,
) {
    var selectedProfile by remember { mutableStateOf(currentProfile) }

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = modifier
                .clip(MaterialTheme.shapes.large)
                .fillMaxWidth()
                .heightIn(max = 600.dp)
                .background(Color.White) ,
//            shape = RoundedCornerShape(16.dp) ,
//            tonalElevation = 6.dp ,
//            color = MaterialTheme.colorScheme.surface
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
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                LazyColumn(
                    modifier = Modifier
                        .weight(1f , fill = false)
                ) {
                    items(NetworkProfile.entries) { profile ->

                        ProfileConfigItem(
                            profile = profile,
                            onSelect = {
                                selectedProfile = it
                            },
                            selected = profile == selectedProfile
                        )
                    }
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                Text(
                    "Selected config properties-" ,
                    color = Color.Black
                )
                AnimatedContent(
                    targetState = selectedProfile.config
                ) {config->
                    FlowRow(
                        Modifier.fillMaxWidth() ,
                        verticalArrangement = Arrangement.spacedBy(4.dp) ,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ConfigPropertyChip(
                            title = "Latency : " ,
                            subTitle = "${config.latencyMs}ms"
                        )
                        ConfigPropertyChip(
                            title = "Jitter : " ,
                            subTitle = "${config.jitterMs}ms"
                        )
                        ConfigPropertyChip(
                            title = "Failure Rate : " ,
                            subTitle = "${config.failureRate * 100}%"
                        )

                        ConfigPropertyChip(
                            title = "Midway Failure Rate : " ,
                            subTitle = "${config.midwayFailureRate * 100}%"
                        )
                        config.onlineTimeMs?.let {
                            ConfigPropertyChip(
                                title = "Online Time: " ,
                                subTitle = config.onlineTimeMs!!.toFormattedRange()
                            )
                        }
                        config.offlineTimeMs?.let {
                            ConfigPropertyChip(
                                title = "Offline Time: " ,
                                subTitle = config.offlineTimeMs!!.toFormattedRange()
                            )
                        }
                    }
                }


                Spacer(Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth() ,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Button(
                        onClick = {
                            onDismiss()
                        } ,
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color.Black
                        ),
                        border = BorderStroke(1.dp,Color.Black)
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            onProfileChange(selectedProfile)
                            onDismiss()
                        } ,
                        enabled = selectedProfile != null,
                        modifier = Modifier.weight(1f),
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = coolBlue,
                            contentColor = Color.White
                        ),
                    ) {
                        Text("Apply")
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileConfigItem(
    modifier: Modifier = Modifier,
    profile: NetworkProfile,
    onSelect : (NetworkProfile)->Unit,
    selected : Boolean = false
) {
    val contentColor = remember (selected){
        derivedStateOf {
            if(selected){
                Color.White
            }else{
                Color.Black
            }
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable { onSelect(profile) }
            .background(
                if (selected)
                    coolBlue
                else
                    Color.Transparent
            )
            .padding(4.dp) ,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected ,
            onClick = {onSelect(profile)},
            colors = RadioButtonDefaults.colors(
                selectedColor = contentColor.value
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = profile.name ,
            style = MaterialTheme.typography.bodyLarge,
            color = contentColor.value,
            fontWeight = FontWeight.Medium
        )
    }
}
fun LongRange.toFormattedRange() :String{
    val start = first/1000L
    val end = last/1000L
    return "$start-${end}sec"
}

@Composable
private fun ConfigPropertyChip(
    modifier: Modifier = Modifier ,
    title: String ,
    subTitle: String
) {
    Box(
        modifier
            .clip(MaterialTheme.shapes.extraLarge)
            .background(creamColor.copy(0.1f))
            .padding(vertical = 4.dp , horizontal = 8.dp)
    ) {
        Text(
            text = buildAnnotatedString {
                pushStyle(
                    SpanStyle(
                        fontSize = MaterialTheme.typography.labelMedium.fontSize ,
                        color = creamColor ,
                        fontWeight = FontWeight.Bold
                    )
                )
                append(title)
                append(subTitle)
            }
        )
    }
}

@Preview
@Composable
private fun NetworkSimulationDialogPrev() {
    TesterAGP9Theme() {
        Box(
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            NetworkSimulationSettingsDialog(
                onDismiss = {

                } ,
                onProfileChange = {

                } ,
                currentProfile = NetworkProfile.POOR
            )
        }
    }
}


