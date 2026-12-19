package com.jetnsync.testeragp9.ultra_ship.presentation.util

import com.jetnsync.testeragp9.ultra_ship.data.model.ButtonWidgetDto
import com.jetnsync.testeragp9.ultra_ship.data.model.ColumnLayoutDto
import com.jetnsync.testeragp9.ultra_ship.data.model.RemoteComponentDto
import com.jetnsync.testeragp9.ultra_ship.data.model.ServerUiModelDto
import com.jetnsync.testeragp9.ultra_ship.data.model.TextWidgetDto
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnConfig
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnLayoutAlignment
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnLayoutArrangement
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnLayoutModel
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.domain.WidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel

fun ServerUiModelDto.toUiModel() : ServerUiModel{
    return ServerUiModel(
        type = this.type,
        id = this.id,
        color = color.toColor(),
        padding = padding,
        children = children.map {
            it.toRemoteComponent()
        }
    )
}
fun RemoteComponentDto.toRemoteComponent() : RemoteComponentModel{
    return when(this){
        is ColumnLayoutDto -> {
            ColumnLayoutModel(
                config = ColumnConfig(
                    weight = weight ,
                    alignment = alignment.toColumnAlignment() ,
                    arrangement = arrangement.toColumnArrangement() ,
                    padding = padding ,
                    children = children.map { it.toRemoteComponent() }
                ) ,
                itemId = id ,
                itemAction = action
            )
        }

        is TextWidgetDto -> {
            println("in mapping layer, action is $action")
            TextWidgetModel(
                itemId = id ,
                itemAction = action ,
                textWidgetModel = TextWidgetConfig(
                    widgetConfig = WidgetConfig(
                        h = h ,
                        w = w ,
                        p = p ,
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
                        p = p ,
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

private fun Int.toColumnArrangement() : ColumnLayoutArrangement{
    return try {
        ColumnLayoutArrangement.entries.first {
            it.id == this
        }
    } catch (e: NoSuchElementException) {
        ColumnLayoutArrangement.CenterVertically
    }
}
private fun Int.toColumnAlignment() : ColumnLayoutAlignment{
    return try {
        ColumnLayoutAlignment.entries.first {
            it.id == this
        }
    } catch (e: NoSuchElementException) {
        ColumnLayoutAlignment.CenterHorizontally
    }
}