package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

private val ButtonShape = RoundedCornerShape(12.dp)

/**
 * Cancel and apply actions of the simulator dialog.
 *
 * @author zyzz
 */
@Composable
fun SimulatorDialogFooter(
    modifier: Modifier = Modifier ,
    onCancel: () -> Unit ,
    onApply: () -> Unit ,
) {
    Row(
        modifier = modifier
            .fillMaxWidth() ,
        horizontalArrangement = Arrangement.spacedBy(12.dp) ,
    ) {
        Button(
            onClick = onCancel ,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 46.dp) ,
            shape = ButtonShape ,
            colors = ButtonDefaults.buttonColors(
                containerColor = NetworkSimulatorColors.SurfaceElevated ,
                contentColor = NetworkSimulatorColors.TextAction ,
            ) ,
            border = BorderStroke(1.dp , NetworkSimulatorColors.BorderSubtle) ,
        ) {
            Text(
                text = stringResource(R.string.network_simulator_cancel) ,
                fontSize = 14.sp ,
            )
        }
        Button(
            onClick = onApply ,
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 46.dp)
                .dropShadow(
                    shape = ButtonShape ,
                    shadow = Shadow(
                        radius = 15.dp ,
                        color = NetworkSimulatorColors.PrimaryGlow ,
                        offset = DpOffset(x = 0.dp , y = 8.dp) ,
                    ) ,
                ) ,
            shape = ButtonShape ,
            colors = ButtonDefaults.buttonColors(
                containerColor = NetworkSimulatorColors.Primary ,
                contentColor = NetworkSimulatorColors.TextPrimary ,
            )
        ) {
            Text(
                text = stringResource(R.string.network_simulator_apply) ,
                fontSize = 14.sp ,
                fontWeight = FontWeight.Bold ,
            )
        }
    }
}
