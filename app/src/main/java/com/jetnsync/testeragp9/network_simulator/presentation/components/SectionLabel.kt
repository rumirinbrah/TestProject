package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

/**
 * Upper-cased heading of a dialog section.
 *
 * @author zyzz
 */
@Composable
fun SectionLabel(
    modifier: Modifier = Modifier ,
    text: String ,
) {
    Text(
        text = text.uppercase() ,
        color = NetworkSimulatorColors.TextSecondary ,
        fontSize = 12.sp ,
        lineHeight = 16.sp ,
        letterSpacing = 0.6.sp ,
        fontWeight = FontWeight.Bold ,
        modifier = modifier ,
    )
}
