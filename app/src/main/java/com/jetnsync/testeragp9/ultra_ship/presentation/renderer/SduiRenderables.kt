package com.jetnsync.testeragp9.ultra_ship.presentation.renderer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.LocalUltraShipState
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel
import com.jetnsync.testeragp9.ultra_ship.presentation.util.applyLayoutConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.util.applyWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.util.colDynamicScroll
import com.jetnsync.testeragp9.ultra_ship.presentation.util.debugBorder
import com.jetnsync.testeragp9.ultra_ship.presentation.util.dynamicClickable
import com.jetnsync.testeragp9.ultra_ship.presentation.util.toFontWeight
import com.jetnsync.testeragp9.ultra_ship.util.UltraShipLogger


@Composable
internal fun RenderColumn(
    model: ColumnLayoutModel ,
    onAction: (action: String) -> Unit
) {
    LaunchedEffect(Unit) {
        UltraShipLogger.logColumn{
            "ColumnL ${model.id} : ${model.action}"
        }
    }
    val config = model.config
    Column(
        Modifier
            .fillMaxWidth()
            .applyLayoutConfig(config, LocalUltraShipState.current.debugMode)
            .dynamicClickable(
                model ,
                onAction = onAction
            ),
        horizontalAlignment = model.alignment(),
        verticalArrangement = model.arrangement()
    ) {
        config.children.onEach {c->
            SduiRenderer(c) {
                onAction(it)
            }
        }
    }
}

@Composable
internal fun RenderText(
    model : TextWidgetModel ,
    onAction: (action: String) -> Unit
) {
    val textConfig = model.textWidgetModel
    LaunchedEffect(Unit) {
        UltraShipLogger.logText{
            "TextW ${model.id} : ${model.action}"
        }
    }
    Text(
        modifier = Modifier
            .applyWidgetConfig(model.config)
            .dynamicClickable(
                model ,
                onAction = onAction
            ),
        text = textConfig.text,
        color = textConfig.color,
        fontWeight = textConfig.fontWeight?.toFontWeight(),
        fontSize = textConfig.fontSize.sp
    )
}
@Composable
internal fun RenderButton(
    model : ButtonWidgetModel ,
    onAction: (action: String) -> Unit
) {
    val buttonConfig = model.buttonWidgetConfig
    LaunchedEffect(Unit) {
        UltraShipLogger.logButton{
            "ButtonW ${model.id} : ${model.action}"
        }
    }
    Button(
        modifier = Modifier
            .applyWidgetConfig(model.config)
            .dynamicClickable(
                model ,
                onAction = onAction
            ),
        onClick = {},
        colors = ButtonDefaults.buttonColors(
            contentColor = buttonConfig.contentColor,
            containerColor = buttonConfig.containerColor
        )
    ){
        Text(
            text = buttonConfig.text,
            fontSize = buttonConfig.fontSize.sp,
            fontWeight = buttonConfig.fontWeight?.toFontWeight()
        )
    }
}

@Composable
internal fun ServerUiModel.DrawParent(
    content : @Composable ()->Unit
) {
    Box(
        Modifier
    ){
        when(type.lowercase()){
            "col"->{
                Column(
                    Modifier
                        .fillMaxSize()
                        .colDynamicScroll(scrollEnabled)
                        .background(color)
                        .debugBorder(LocalUltraShipState.current.debugMode)
                        .padding(padding)
                ) {
                    content()
                }
            }
            else ->{
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){
                    Text("Could not render parent")
                }
            }
        }
    }
}