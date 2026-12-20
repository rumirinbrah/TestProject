package com.jetnsync.testeragp9.ultra_ship.presentation.renderer

import androidx.compose.runtime.Composable
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.layout_models.ColumnLayoutModel

@Composable
internal fun SduiRenderer(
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

