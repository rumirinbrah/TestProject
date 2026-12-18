package com.jetnsync.testeragp9.ultra_ship.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel
import com.jetnsync.testeragp9.ultra_ship.presentation.viewmodel.SduiViewModel

@Composable
fun SduiScreen(
    schema : String,
    viewModel: SduiViewModel = viewModel(),
    onAction : (String)->Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.setSchema(schema)
    }
    Box(
        Modifier.fillMaxSize()
    ) {
        state?.DrawParent {
            Column {
                state?.children?.forEach { c->
                    key(c.id) {
//                        println("child is $c")
                        SduiRenderer(
                            c,
                            onAction = onAction
                        )
                    }
                }
            }
        }
        Text(
            "SDUI screen",
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}