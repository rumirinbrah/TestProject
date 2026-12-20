package com.jetnsync.testeragp9.ultra_ship.domain

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.graphics.Color
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutAlignment
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutArrangement

interface LayoutModel : RemoteComponentModel{
    val config : LayoutConfig
}
data class LayoutConfig(
    val weight: Float ,
    val children: List<RemoteComponentModel> ,
    val padding: PaddingValues = PaddingValues(),
    val color : Color? = null
)