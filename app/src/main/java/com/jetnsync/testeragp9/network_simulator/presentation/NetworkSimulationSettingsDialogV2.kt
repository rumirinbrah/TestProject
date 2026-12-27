package com.jetnsync.testeragp9.network_simulator.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.NetworkProfile
import com.jetnsync.testeragp9.network_simulator.presentation.components.ConfigPropertyGrid
import com.jetnsync.testeragp9.network_simulator.presentation.components.ProfileOptionCard
import com.jetnsync.testeragp9.network_simulator.presentation.components.SectionLabel
import com.jetnsync.testeragp9.network_simulator.presentation.components.SimulatorDialogFooter
import com.jetnsync.testeragp9.network_simulator.presentation.components.SimulatorDialogHeader
import com.jetnsync.testeragp9.network_simulator.presentation.model.toPropertyUiModels
import com.jetnsync.testeragp9.network_simulator.presentation.model.toUiModel
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors
import com.jetnsync.testeragp9.ui.theme.TesterAGP9Theme
import com.jetnsync.testeragp9.util.VerticalSpace

private val DialogShape = RoundedCornerShape(24.dp)
private val DialogMaxHeight = 600.dp

/**
 * Dialog for picking the simulated network profile.
 *
 * A selection is only reported when applied; closing or cancelling discards it.
 *
 * @param onProfileChange Called with the picked profile on apply, followed by [onDismiss].
 * @param currentProfile Profile in effect, preselected when the dialog opens.
 * @param isActive Whether simulation is running; shows the "ACTIVE" badge.
 *
 * @author zyzz
 */
@Composable
fun NetworkSimulationSettingsDialogV2(
    modifier: Modifier = Modifier ,
    onProfileChange: (NetworkProfile) -> Unit ,
    onDismiss: () -> Unit ,
    currentProfile: NetworkProfile = NetworkProfile.POOR ,
    isActive: Boolean = true ,
) {
    var selectedProfile by rememberSaveable(currentProfile) { mutableStateOf(currentProfile) }

    Dialog(
        onDismissRequest = onDismiss
    ) {
        NetworkSimulationSettingsContent(
            modifier = modifier ,
            selectedProfile = selectedProfile ,
            isActive = isActive ,
            onSelect = {
                selectedProfile = it
            } ,
            onCancel = onDismiss ,
            onApply = {
                onProfileChange(selectedProfile)
                onDismiss()
            } ,
        )
    }
}

/** Stateless body of the dialog: fixed header and footer around a scrolling list. */
@Composable
private fun NetworkSimulationSettingsContent(
    modifier: Modifier = Modifier ,
    selectedProfile: NetworkProfile ,
    isActive: Boolean ,
    onSelect: (NetworkProfile) -> Unit ,
    onCancel: () -> Unit ,
    onApply: () -> Unit ,
) {
    val profiles = remember {
        NetworkProfile.entries.map { it.toUiModel() }
    }
    val properties = remember(selectedProfile) {
        selectedProfile.config.toPropertyUiModels()
    }

    // TODO move the shape later to a props object
    Box(
        modifier = modifier.clip(DialogShape)
            .fillMaxWidth()
            .heightIn(max = DialogMaxHeight)
            .background(NetworkSimulatorColors.Surface)
            .border(1.dp , NetworkSimulatorColors.Border , DialogShape) ,
    ) {
        Column(
            Modifier.padding(16.dp) ,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SimulatorDialogHeader(isActive = isActive , onClose = onCancel)
            HorizontalDivider(color = NetworkSimulatorColors.Border)

            LazyColumn(
                modifier = Modifier
//                    .heightIn(max = DialogMaxHeight)
                    .weight(
                        1f ,
                        fill = false
                    )
                    .selectableGroup() ,
                verticalArrangement = Arrangement.spacedBy(8.dp) ,
            ) {
                item {
                    SectionLabel(
                        text = stringResource(R.string.network_simulator_presets)
                    )
                }
                items(profiles , key = { it.profile }) { model ->
                    ProfileOptionCard(
                        model = model ,
                        selected = model.profile == selectedProfile ,
                        onClick = {
                            onSelect(model.profile)
                        } ,
                    )
                }
                item {
                    VerticalSpace(8.dp)
                    SectionLabel(
                        text = stringResource(R.string.network_simulator_properties)
                    )
                }
                item {
                    AnimatedContent(
                        targetState = properties
                    ) {
                        ConfigPropertyGrid(
                            properties = it
                        )
                    }
                }
            }
            HorizontalDivider(color = NetworkSimulatorColors.Border)

            SimulatorDialogFooter(onCancel = onCancel , onApply = onApply)
        }
    }
}

@Preview(heightDp = 860 , widthDp = 410)
@Composable
private fun NetworkSimulationSettingsDialogV2Preview() {
    TesterAGP9Theme {
        NetworkSimulationSettingsContent(
            selectedProfile = NetworkProfile.VERY_POOR ,
            isActive = true ,
            onSelect = {} ,
            onCancel = {} ,
            onApply = {} ,
        )
    }
}
