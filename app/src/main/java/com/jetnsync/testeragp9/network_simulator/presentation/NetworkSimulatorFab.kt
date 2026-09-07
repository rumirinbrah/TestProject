package com.jetnsync.testeragp9.network_simulator.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.R

@Composable
fun NetworkSimulatorFab(
    modifier: Modifier = Modifier,
    onClick : ()->Unit
) {
    Box(
        modifier
            .clip(CircleShape)
            .background(Color(0xFFBDFFF8))
            .clickable(
                onClick = {
                    onClick()
                }
            )
            .padding(8.dp)
    ){
        Icon(
            painter = painterResource(R.drawable.outline_planet_24),
            contentDescription = "",
            tint = Color(0xFF085B54)
        )
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun FabPrev() {
    NetworkSimulatorFab(
        onClick = {}
    )
}