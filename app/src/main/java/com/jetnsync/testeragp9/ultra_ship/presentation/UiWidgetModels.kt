package com.jetnsync.testeragp9.ultra_ship.presentation

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.jetnsync.testeragp9.ultra_ship.domain.WidgetConfig
import com.jetnsync.testeragp9.ultra_ship.domain.WidgetModel

data class TextWidgetConfig(
    val widgetConfig : WidgetConfig,
    val text : String,
    val color : Color,
    val fontWeight : String? = null,
    val fontSize : Int
)
class TextWidgetModel(
    val textWidgetModel: TextWidgetConfig,
    private val itemId : Int,
    private val itemAction : String? = null,
) : WidgetModel{
    override val config: WidgetConfig
        get() = textWidgetModel.widgetConfig
    override val id: Int
        get() = itemId
    override val action: String?
        get() = itemAction
}


data class ButtonWidgetConfig(
    val widgetConfig : WidgetConfig,
    val text : String,
    val contentColor : Color,
    val fontWeight : String? = null,
    val fontSize : Int,
    val containerColor : Color,
)
class ButtonWidgetModel(
    val buttonWidgetConfig: ButtonWidgetConfig ,
    private val itemId : Int ,
    private val itemAction : String? = null ,
) : WidgetModel{
    override val config: WidgetConfig
        get() = buttonWidgetConfig.widgetConfig
    override val id: Int
        get() = itemId
    override val action: String?
        get() = itemAction
}