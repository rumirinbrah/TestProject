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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jetnsync.testeragp9.ultra_ship.domain.ColumnLayoutModel
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ButtonWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.TextWidgetModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel
import com.jetnsync.testeragp9.ultra_ship.presentation.util.applyWidgetConfig
import com.jetnsync.testeragp9.ultra_ship.presentation.util.colDynamicScroll
import com.jetnsync.testeragp9.ultra_ship.presentation.util.dynamicClickable
import com.jetnsync.testeragp9.ultra_ship.presentation.util.toFontWeight
import com.jetnsync.testeragp9.ultra_ship.util.UltraShipLogger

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

