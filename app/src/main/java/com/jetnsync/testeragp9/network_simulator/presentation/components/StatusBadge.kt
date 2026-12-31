package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

/**
 * Pill shaped status label.
 * Active/inactive
 *
 * @author zyzz
 */
@Composable
fun StatusBadge(
    modifier: Modifier = Modifier ,
    text: String ,
) {
    Text(
        text = text ,
        color = NetworkSimulatorColors.Badge ,
        fontSize = 10.sp ,
        lineHeight = 15.sp ,
        fontWeight = FontWeight.Bold ,
        modifier = modifier
            .background(NetworkSimulatorColors.BadgeContainer , CircleShape)
            .border(1.dp , NetworkSimulatorColors.BadgeBorder , CircleShape)
            .padding(horizontal = 9.dp , vertical = 3.dp) ,
    )
}
