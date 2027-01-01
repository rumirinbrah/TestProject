package com.jetnsync.testeragp9.network_simulator.presentation

import androidx.compose.animation.Animatable
import androidx.compose.animation.core.VectorConverter
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round
import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.presentation.components.drag.FabPosition
import kotlinx.coroutines.launch

@Composable
fun NetworkSimulatorFab(
    modifier: Modifier = Modifier ,
    onClick: () -> Unit
) {
    Box(
        modifier
            .clip(CircleShape)
            .background(Color(0xFFBDFFF8))
            .clickable(
                onClick = {
                    onClick()
                }
            )
            .padding(8.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.outline_planet_24) ,
            contentDescription = "" ,
            tint = Color(0xFF085B54)
        )
    }
}

@Composable
fun DraggableNetworkSimulatorFab(
    modifier: Modifier = Modifier ,
    parentSize: IntSize ,
    margin: Dp = 8.dp ,
    onClick: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val position = remember {
        androidx.compose.animation.core.Animatable(
            initialValue = Offset.Zero ,
            typeConverter = Offset.VectorConverter
        )
    }
    var fabSize by remember {
        mutableStateOf(IntSize.Zero)
    }

    Box(
        modifier
            .padding(margin)
            .offset {
                position.value.round()
            }
            .clip(CircleShape)
            .onGloballyPositioned{
                fabSize = it.size
            }
            .background(Color(0xFFBDFFF8))
            .clickable(
                onClick = {
                    onClick()
                }
            )
            .pointerInput(parentSize) {
                detectDragGestures(
                    onDrag = { change , dragAmount ->
                        change.consume()
                        scope.launch {
                            position.snapTo(
                                position.value + dragAmount
                            )
                        }
                    } ,
                    onDragEnd = {
                        val corner = nearestCorner(
                            fabOffset = position.value,
                            fabSize = fabSize,
                            parentSize = parentSize ,
                            marginPx = margin.toPx()
                        )
                        scope.launch {
                            position.animateTo(
                                offsetOf(corner , fabSize , parentSize , margin.toPx())
                            )
                        }
                    }
                )
            }
            .padding(8.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.outline_planet_24) ,
            contentDescription = "" ,
            tint = Color(0xFF085B54)
        )
    }
}

private fun nearestCorner(
    fabOffset: Offset ,
    fabSize: IntSize ,
    parentSize: IntSize ,
    marginPx: Float
) : FabPosition {
    // Center of the fab, measured from the parent's top left.
    val centerX = marginPx + fabOffset.x + fabSize.width / 2f
    val centerY = marginPx + fabOffset.y + fabSize.height / 2f
    val isStart = centerX < parentSize.width / 2f
    val isTop = centerY < parentSize.height / 2f

    return when {
        isTop && isStart -> FabPosition.TopStart
        isTop -> FabPosition.TopEnd
        isStart -> FabPosition.BottomStart
        else -> FabPosition.BottomEnd
    }
}

private fun offsetOf(
    position: FabPosition ,
    fabSize: IntSize ,
    parentSize: IntSize ,
    marginPx: Float
) : Offset {
    // Farthest the fab can move while staying inside the parent.
    val maxX = parentSize.width - fabSize.width - 2 * marginPx
    val maxY = parentSize.height - fabSize.height - 2 * marginPx

    return when (position) {
        FabPosition.TopStart -> Offset(0f , 0f)
        FabPosition.TopEnd -> Offset(maxX , 0f)
        FabPosition.BottomStart -> Offset(0f , maxY)
        FabPosition.BottomEnd -> Offset(maxX , maxY)
    }
}

@Preview(
    showBackground = true
)
@Composable
private fun FabPrev() {
    NetworkSimulatorFab(
        onClick = {}
    )
}