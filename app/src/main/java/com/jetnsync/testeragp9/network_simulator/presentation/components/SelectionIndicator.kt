package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

/**
 * Radio style dot. Display only: the parent row owns the click and the semantics.
 *
 * @author zyzz
 */
@Composable
fun SelectionIndicator(
    modifier: Modifier = Modifier ,
    selected: Boolean ,
) {
    if (selected) {
        Box(
            modifier = modifier
                .size(18.dp)
                .background(NetworkSimulatorColors.Selection , CircleShape) ,
            contentAlignment = Alignment.Center ,
        ) {
            Box(
                Modifier
                    .size(6.dp)
                    .background(NetworkSimulatorColors.TextPrimary , CircleShape)
            )
        }
    } else {
        Box(
            modifier
                .size(16.dp)
                .background(NetworkSimulatorColors.Surface , CircleShape)
                .border(1.dp , NetworkSimulatorColors.BorderStrong , CircleShape)
        )
    }
}
