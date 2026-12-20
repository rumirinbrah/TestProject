package com.jetnsync.testeragp9.ultra_ship.presentation.util

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.ultra_ship.data.model.ButtonWidgetDto
import com.jetnsync.testeragp9.ultra_ship.data.model.ColumnLayoutDto
import com.jetnsync.testeragp9.ultra_ship.data.model.PaddingValuesDto
import com.jetnsync.testeragp9.ultra_ship.data.model.RemoteComponentDto
import com.jetnsync.testeragp9.ultra_ship.data.model.ServerUiModelDto
import com.jetnsync.testeragp9.ultra_ship.data.model.TextWidgetDto
import com.jetnsync.testeragp9.ultra_ship.domain.LayoutConfig
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.domain.WidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutAlignment
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutArrangement
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel

fun ServerUiModelDto.toUiModel() : ServerUiModel{
    return ServerUiModel(
        type = this.type,
        id = this.id,
        color = color.toColor(),
        padding = padding.toPaddingValues(),
        children = children.map {
            it.toRemoteComponent()
        }
    )
}
fun RemoteComponentDto.toRemoteComponent() : RemoteComponentModel{
    return when(this){
        is ColumnLayoutDto -> {
            ColumnLayoutModel(
                columnConfig = ColumnConfig(
                    layoutConfig = LayoutConfig(
                        weight = weight ,
                        padding = padding.toPaddingValues() ,
                        color = color?.toColor() ,
                        children = children.map { it.toRemoteComponent() },
                    ),
                    alignment = alignment.toColumnAlignment() ,
                    arrangement = arrangement.toColumnArrangement() ,
                ) ,
                itemId = id ,
                itemAction = action
            )
        }

        is TextWidgetDto -> {
            TextWidgetModel(
                itemId = id ,
                itemAction = action ,
                textWidgetModel = TextWidgetConfig(
                    widgetConfig = WidgetConfig(
                        h = h ,
                        w = w ,
                        p = p.toPaddingValues() ,
                    ) ,
                    text = text ,
                    color = color.toColor() ,
                    fontWeight = fontWeight ,
                    fontSize = fontSize
                )
            )
        }

        is ButtonWidgetDto -> {
            ButtonWidgetModel(
                buttonWidgetConfig = ButtonWidgetConfig(
                    widgetConfig = WidgetConfig(
                        h = h ,
                        w = w ,
                        p = p.toPaddingValues() ,
                    ) ,
                    text = text ,
                    contentColor = contentColor.toColor() ,
                    fontWeight = fontWeight ,
                    fontSize = fontSize ,
                    containerColor = containerColor.toColor()
                ) ,
                itemId = id ,
                itemAction = action
            )
        }
    }
}

private fun Int.toColumnArrangement() : ColumnLayoutArrangement {
    return try {
        ColumnLayoutArrangement.entries.first {
            it.id == this
        }
    } catch (e: NoSuchElementException) {
        ColumnLayoutArrangement.CenterVertically
    }
}
private fun Int.toColumnAlignment() : ColumnLayoutAlignment {
    return try {
        ColumnLayoutAlignment.entries.first {
            it.id == this
        }
    } catch (e: NoSuchElementException) {
        ColumnLayoutAlignment.CenterHorizontally
    }
}
private fun PaddingValuesDto.toPaddingValues() : PaddingValues{
    return PaddingValues(
        start = start.dp,
        end = end.dp,
        top = top.dp,
        bottom = bottom.dp
    )
}