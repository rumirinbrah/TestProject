package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.network_simulator.presentation.model.NetworkProfileUiModel
import com.jetnsync.testeragp9.network_simulator.presentation.theme.NetworkSimulatorColors

private val CardShape = RoundedCornerShape(16.dp)
private val IconShape = RoundedCornerShape(12.dp)

/**
 * Selectable card describing one network profile.
 *
 * @author zyzz
 */
@Composable
fun ProfileOptionCard(
    modifier: Modifier = Modifier ,
    model: NetworkProfileUiModel ,
    selected: Boolean ,
    onClick: () -> Unit ,
) {
    val glow = if (selected) {
        Modifier.dropShadow(
            shape = CardShape ,
            shadow = Shadow(
                radius = 20.dp ,
                color = NetworkSimulatorColors.SelectionGlow ,
            ) ,
        )
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .then(glow)
            .clip(CardShape)
            // Opaque base so the glow does not show through the translucent card color.
            .background(NetworkSimulatorColors.Surface)
            .background(
                if (selected) {
                    NetworkSimulatorColors.CardSelected
                } else {
                    NetworkSimulatorColors.Card
                }
            )
            .border(
                width = if (selected) 2.dp else 1.dp ,
                color = if (selected) {
                    NetworkSimulatorColors.Selection
                } else {
                    NetworkSimulatorColors.SurfaceElevated
                } ,
                shape = CardShape ,
            )
            .selectable(
                selected = selected ,
                role = Role.RadioButton ,
                onClick = onClick
            )
            .padding(16.dp) ,
        verticalAlignment = Alignment.CenterVertically ,
        horizontalArrangement = Arrangement.spacedBy(12.dp) ,
    ) {
        ProfileIcon(
            iconRes = model.iconRes ,
            selected = selected ,
        )
        Column(Modifier.weight(1f)) {
            Text(
                text = model.title ,
                color = if (selected) {
                    NetworkSimulatorColors.TextPrimary
                } else {
                    NetworkSimulatorColors.TextTitle
                } ,
                fontSize = 14.sp ,
                lineHeight = 20.sp ,
                fontWeight = FontWeight.Bold ,
            )
            Text(
                text = stringResource(model.descriptionRes) ,
                color = if (selected) {
                    NetworkSimulatorColors.TextSelected
                } else {
                    NetworkSimulatorColors.TextSecondary
                } ,
                fontSize = 11.sp ,
                lineHeight = 16.5.sp ,
            )
        }
        SelectionIndicator(selected = selected)
    }
}

@Composable
private fun ProfileIcon(
    iconRes: Int ,
    selected: Boolean ,
) {
    val container = if (selected) {
        Modifier.background(NetworkSimulatorColors.Selection , IconShape)
    } else {
        Modifier
            .background(NetworkSimulatorColors.SurfaceElevated , IconShape)
            .border(1.dp , NetworkSimulatorColors.BorderSubtle , IconShape)
    }
    Box(
        modifier = Modifier
            .size(32.dp)
            .then(container) ,
        contentAlignment = Alignment.Center ,
    ) {
        Icon(
            painter = painterResource(iconRes) ,
            contentDescription = null ,
            tint = if (selected) NetworkSimulatorColors.TextPrimary else Color.Unspecified ,
            modifier = Modifier.size(16.dp) ,
        )
    }
}
