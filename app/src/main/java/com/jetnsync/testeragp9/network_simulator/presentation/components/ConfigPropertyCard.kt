package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.network_simulator.presentation.model.ConfigPropertyUiModel
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

private val CardShape = RoundedCornerShape(12.dp)

/**
 * Card showing one configuration value, with an optional icon before its label.
 *
 * @author zyzz
 */
@Composable
fun ConfigPropertyCard(
    modifier: Modifier = Modifier ,
    model: ConfigPropertyUiModel ,
) {
    Column(
        modifier = modifier
            .background(NetworkSimulatorColors.SurfaceSunken , CardShape)
            .border(1.dp , NetworkSimulatorColors.Border , CardShape)
            .padding(11.dp) ,
        verticalArrangement = Arrangement.spacedBy(4.dp) ,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically ,
            horizontalArrangement = Arrangement.spacedBy(6.dp) ,
        ) {
            model.iconRes?.let { iconRes ->
                Icon(
                    painter = painterResource(iconRes) ,
                    contentDescription = null ,
                    tint = Color.Unspecified ,
                    modifier = Modifier.size(10.dp) ,
                )
            }
            Text(
                text = stringResource(model.labelRes) ,
                color = NetworkSimulatorColors.TextSecondary ,
                fontSize = 11.sp ,
                lineHeight = 16.sp ,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = model.value ,
                color = if (model.isHighlighted) {
                    NetworkSimulatorColors.Value
                } else {
                    NetworkSimulatorColors.TextTitle
                } ,
                fontSize = 14.sp ,
                lineHeight = 20.sp ,
                fontFamily = FontFamily.Monospace ,
                fontWeight = FontWeight.Bold ,
                modifier = Modifier.alignByBaseline() ,
            )
            model.unitRes?.let { unitRes ->
                Text(
                    text = stringResource(unitRes) ,
                    color = NetworkSimulatorColors.TextSecondary ,
                    fontSize = 10.sp ,
                    fontWeight = FontWeight.Bold ,
                    modifier = Modifier.alignByBaseline() ,
                )
            }
        }
    }
}
