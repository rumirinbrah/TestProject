package com.jetnsync.testeragp9.ultra_ship.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jetnsync.testeragp9.ultra_ship.api.UltraShipState
import com.jetnsync.testeragp9.ultra_ship.api.rememberUltraShipState
import com.jetnsync.testeragp9.ultra_ship.presentation.renderer.DrawParent
import com.jetnsync.testeragp9.ultra_ship.presentation.renderer.SduiRenderer
import com.jetnsync.testeragp9.ultra_ship.presentation.viewmodel.SduiViewModel

val LocalUltraShipState = staticCompositionLocalOf<UltraShipState> {
    error("UltraShipState not provided")
}

@Composable
fun SduiScreen(
    schema: String ,
    ultraShipState : UltraShipState,
    viewModel: SduiViewModel = viewModel() ,
    onAction: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.setSchema(schema)
    }
    CompositionLocalProvider(LocalUltraShipState provides ultraShipState) {
        Box(
            Modifier.fillMaxSize()
        ) {
            state?.DrawParent {
                state?.children?.forEach { c ->
                    key(c.id) {
                        SduiRenderer(
                            c ,
                            onAction = onAction
                        )
                    }
                }
            }
            Text(
                "SDUI screen" ,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}