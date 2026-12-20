package com.jetnsync.testeragp9.ultra_ship.presentation.layout_models

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import com.jetnsync.testeragp9.ultra_ship.domain.LayoutConfig
import com.jetnsync.testeragp9.ultra_ship.domain.LayoutModel

class ColumnLayoutModel(
    private val columnConfig: ColumnConfig ,
    private val itemId: Int ,
    private val itemAction: String? = null ,
) : LayoutModel {
    override val id: Int
        get() = itemId
    override val action: String?
        get() = itemAction
    override val config: LayoutConfig
        get() = columnConfig.layoutConfig

    fun alignment(): Alignment.Horizontal {
        return with(columnConfig) { mapToColumnAlignment() }
    }
    fun arrangement(): Arrangement.Vertical {
        return with(columnConfig) { mapToColumnArrangement() }
    }
}

/**
 * @param weight we need this one to determine if the component should fill the whole screen size
 * @author zyzz
 */
data class ColumnConfig(
    val layoutConfig: LayoutConfig,
    val alignment: ColumnLayoutAlignment ,
    val arrangement: ColumnLayoutArrangement ,
)

enum class ColumnLayoutAlignment(val id: Int) {
    Start(1) ,
    CenterHorizontally(2) ,
    End(3)
}

context(config: ColumnConfig)
private fun mapToColumnAlignment(): Alignment.Horizontal {
    return when (config.alignment) {
        ColumnLayoutAlignment.Start -> {
            Alignment.Start
        }

        ColumnLayoutAlignment.CenterHorizontally -> {
            Alignment.CenterHorizontally
        }

        ColumnLayoutAlignment.End -> {
            Alignment.End
        }
    }
}

enum class ColumnLayoutArrangement(val id: Int) {
    Top(1) ,
    CenterVertically(2) ,
    Bottom(3)
}
context(config: ColumnConfig)
private fun mapToColumnArrangement(): Arrangement.Vertical {
    return when (config.arrangement) {
        ColumnLayoutArrangement.Top -> {
            Arrangement.Top
        }

        ColumnLayoutArrangement.CenterVertically -> {
            Arrangement.Center
        }

        ColumnLayoutArrangement.Bottom -> {
            Arrangement.Bottom
        }
    }
}
