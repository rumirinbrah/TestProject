package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

/**
 * Title area of the simulator dialog with a close action.
 *
 * @param isActive Shows the "ACTIVE" badge next to the title.
 *
 * @author zyzz
 */
@Composable
fun SimulatorDialogHeader(
    modifier: Modifier = Modifier ,
    isActive: Boolean ,
    onClose: () -> Unit ,
) {
    Row(
        modifier = modifier
            .fillMaxWidth() ,
        horizontalArrangement = Arrangement.spacedBy(8.dp) ,
    ) {
        Column(
            modifier = Modifier.weight(1f) ,
            verticalArrangement = Arrangement.spacedBy(2.dp) ,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically ,
                horizontalArrangement = Arrangement.spacedBy(8.dp) ,
            ) {
                Text(
                    text = stringResource(R.string.network_simulator_title) ,
                    color = NetworkSimulatorColors.TextPrimary ,
                    fontSize = 18.sp ,
                    lineHeight = 28.sp ,
                    fontWeight = FontWeight.Bold ,
                    modifier = Modifier.weight(1f , fill = false) ,
                )
                if (isActive) {
                    StatusBadge(text = stringResource(R.string.network_simulator_active))
                }
            }
            Text(
                text = stringResource(R.string.network_simulator_subtitle) ,
                color = NetworkSimulatorColors.TextSecondary ,
                fontSize = 12.sp ,
                lineHeight = 16.sp ,
            )
        }
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(NetworkSimulatorColors.SurfaceElevated)
                .clickable(role = Role.Button , onClick = onClose) ,
            contentAlignment = Alignment.Center ,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_close) ,
                contentDescription = stringResource(R.string.network_simulator_close) ,
                tint = Color.Unspecified ,
            )
        }
    }
}
