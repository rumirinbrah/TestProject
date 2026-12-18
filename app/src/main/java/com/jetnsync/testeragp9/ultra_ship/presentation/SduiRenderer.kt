package com.jetnsync.testeragp9.ultra_ship.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnLayoutModel
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel
import com.jetnsync.testeragp9.ultra_ship.presentation.util.applyWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.util.dynamicClickable
import com.jetnsync.testeragp9.ultra_ship.presentation.util.toFontWeight

@Composable
fun SduiRenderer(
    component: RemoteComponentModel ,
    onAction: (action: String) -> Unit
) {
    when (component) {
        is ColumnLayoutModel -> {
            RenderColumn(
                model = component ,
                onAction = onAction
            )
        }

        is TextWidgetModel -> {
            RenderText(
                component,
                onAction = onAction
            )
        }

        is ButtonWidgetModel -> {
            RenderButton(
                component,
                onAction = onAction
            )
        }
    }
}

@Composable
private fun RenderColumn(
    model: ColumnLayoutModel ,
    onAction: (action: String) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(model.config.padding.dp)
            .dynamicClickable(
                model ,
                onAction = onAction
            ),
        horizontalAlignment = model.alignment(),
        verticalArrangement = model.arrangement()
    ) {
        model.config.children.onEach {c->
            SduiRenderer(c) {
                onAction(it)
            }
        }
    }
}

@Composable
private fun RenderText(
    model : TextWidgetModel,
    onAction: (action: String) -> Unit
) {
//    val textConfig = remember() {
//        model.textWidgetModel
//    }
    val textConfig = model.textWidgetModel
    LaunchedEffect(Unit) {
        println("text component ${model.textWidgetModel}")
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
private fun RenderButton(
    model : ButtonWidgetModel,
    onAction: (action: String) -> Unit
) {
    val buttonConfig = model.buttonWidgetConfig
//    LaunchedEffect(Unit) {
//        println("button component ${model.buttonWidgetConfig}")
//    }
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
fun ServerUiModel.DrawParent(
    content : @Composable ()->Unit
) {
    Box(
        Modifier
    ){
        when(type.lowercase()){
            "col"->{
                Column(
                    Modifier.fillMaxSize()
                        .background(Color.White)
                        .padding(padding.dp)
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
