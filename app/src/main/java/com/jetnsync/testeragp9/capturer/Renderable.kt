package com.jetnsync.testeragp9.capturer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.platform.InspectorInfo
import kotlinx.coroutines.CompletableDeferred

/**
 * To share the current UI
 * @author zyzz
*/
interface PageSharer{

    suspend fun sharePage() : ImageBitmap

}

/**
 * To intercept the UI
 *
 * @author zyzz
*/
@Composable
fun Modifier.renderable(
    renderer: ScreenRenderer
) : Modifier {
//    return this then CapturableModifierNode(renderer)
    return this.then(
        CapturableModifierNode(
            renderer
        )
    )
}

/**
 * Our actual capturer
 *
 * @author zyzz
*/
@Composable
fun rememberScreenRenderer() : ScreenRenderer{
    val graphicsLayer = rememberGraphicsLayer()

    return remember(
        graphicsLayer
    ) {
        ScreenRenderer(graphicsLayer)
    }

}



