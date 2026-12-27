package com.jetnsync.testeragp9.network_simulator.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.network_simulator.presentation.model.ConfigPropertyUiModel

private const val COLUMNS = 2

/**
 * Two column grid of [ConfigPropertyCard]s.
 *
 * Built from rows instead of a lazy grid so it can sit inside the dialog's scrolling list.
 *
 * @author zyzz
 */
@Composable
fun ConfigPropertyGrid(
    modifier: Modifier = Modifier ,
    properties: List<ConfigPropertyUiModel> ,
) {
    Column(
        modifier = modifier.fillMaxWidth() ,
        verticalArrangement = Arrangement.spacedBy(8.dp) ,
    ) {
        properties.chunked(COLUMNS).forEach { rowItems ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowItems.forEach { property ->
                    ConfigPropertyCard(
                        model = property ,
                        modifier = Modifier.weight(1f)
                    )
                }
                // TODO is this to handle the un-even size of a list since cols are 2 here?
                repeat(COLUMNS - rowItems.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}
