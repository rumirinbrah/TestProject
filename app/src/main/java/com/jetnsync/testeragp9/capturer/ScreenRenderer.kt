package com.jetnsync.testeragp9.capturer

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

// we need -> graphics layer -> somethign to intercept the compose draw process -> tell it to let us know about it -> render

/**
 * Responsible for converting UI to bitmap n shit
 *
 * Coupled tightly with the UI
 *
 * @author zyzz
*/
class ScreenRenderer(
    internal val graphicsLayer : GraphicsLayer
) {


    /**
     * We will use this
     *
     * @throws RuntimeException if the bitmap conversion fails!
     * @author zyzz
    */
    suspend fun justDoIt() : ImageBitmap{
        return try {
            val image = graphicsLayer.toImageBitmap()
            image
        } catch (e: Exception) {
            e.printStackTrace()
            throw RuntimeException("Couldn't share the image")
        }
    }



}

/**
 * Participates in the drawing
 *
 * @author zyzz
*/
internal class CapturableNode(
//    private val graphicsLayer : GraphicsLayer
    renderer: ScreenRenderer
) : Modifier.Node() , DrawModifierNode  {


    private var renderer : ScreenRenderer = renderer

    override fun ContentDrawScope.draw() {
        //record to our graphics layer
        //without record, we wont be able to capture any UI!!
        renderer.graphicsLayer.record{
            this@draw.drawContent()
        }

        drawLayer(renderer.graphicsLayer)
    }

    fun updateRenderer(newRenderer : ScreenRenderer){
        renderer = newRenderer
    }

}

/**
 * For tying our modifier interceptor to the UI, we need this mf
 *
 * @author zyzz
*/
internal class CapturableModifierNode(
    private val screenRenderer: ScreenRenderer
) : ModifierNodeElement<CapturableNode>() {
    override fun create(): CapturableNode {
        return CapturableNode(screenRenderer)
    }

    override fun update(node: CapturableNode) {
        node.updateRenderer(screenRenderer)
    }

    override fun equals(other: Any?): Boolean {
        return other is CapturableModifierNode && other.screenRenderer == screenRenderer
    }

    override fun hashCode(): Int {
        return screenRenderer.hashCode()
    }
}





