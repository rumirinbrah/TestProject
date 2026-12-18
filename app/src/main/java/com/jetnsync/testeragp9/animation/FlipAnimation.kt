package com.jetnsync.testeragp9.animation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex

enum class FlipSide {
    FRONT ,
    BACK
}

val duration = 400
val camDist = 18f

@Composable
fun FlipAnimation(
    modifier: Modifier = Modifier
) {
    var currentSide by remember { mutableStateOf(FlipSide.FRONT) }
    val transition = updateTransition(
        targetState = currentSide ,
        label = "hey"
    )

    val frontRotation = transition.animateFloat(
        transitionSpec = {
            when {
                FlipSide.FRONT isTransitioningTo FlipSide.BACK -> {
                    keyframes {
                        durationMillis = duration
                        0f at 0
                        90f at durationMillis / 2
                        90f at durationMillis
                    }
                }

                FlipSide.BACK isTransitioningTo FlipSide.FRONT -> {
                    keyframes {
                        durationMillis = duration
                        90f at 0
                        90f at durationMillis / 2
                        0f at durationMillis
                    }
                }

                else -> snap()
            }
        }
    ) { bich ->
        if (bich == FlipSide.FRONT) {
            0f
        } else {
            180f
        }
    }
    val backRotation = transition.animateFloat(
        transitionSpec = {
            when {
                FlipSide.FRONT isTransitioningTo FlipSide.BACK -> {
                    keyframes {
                        durationMillis = duration
                        (-90f) at 0
                        (-90f) at durationMillis / 2
                        0f at durationMillis
                    }
                }

                FlipSide.BACK isTransitioningTo FlipSide.FRONT -> {
                    keyframes {
                        durationMillis = duration
                        0f at 0
                        (-90f) at durationMillis / 2
                        (-90f) at durationMillis
                    }
                }

                else -> snap()
            }
        }
    ) { bich ->
        if (bich == FlipSide.BACK) {
            0f
        } else {
            180f
        }
    }

    val frontOpacity = transition.animateFloat(
        transitionSpec = {
            when {
                FlipSide.FRONT isTransitioningTo FlipSide.BACK -> {
                    keyframes {
                        durationMillis = duration
                        1f at 0
                        1f at durationMillis / 2 - 1
                        0f at durationMillis / 2
                        0f at durationMillis
                    }
                }

                FlipSide.BACK isTransitioningTo FlipSide.FRONT -> {
                    keyframes {
                        durationMillis = duration
                        0f at 0
                        0f at durationMillis/2 -1
                        1f at durationMillis / 2
                        1f at durationMillis
                    }
                }

                else -> snap()
            }
        }
    ) { bich ->
        if (bich == FlipSide.FRONT) {
            1f
        } else {
            0f
        }
    }

    val backOpacity = transition.animateFloat(
        transitionSpec = {
            when {
                FlipSide.BACK isTransitioningTo FlipSide.FRONT -> {
                    keyframes {
                        durationMillis = duration
                        1f at 0
                        1f at durationMillis / 2 -1
                        0f at durationMillis / 2
                        0f at durationMillis
                    }
                }

                FlipSide.FRONT isTransitioningTo FlipSide.BACK -> {
                    keyframes {
                        durationMillis = duration
                        0f at 0
                        0f at durationMillis / 2 -1
                        1f at durationMillis / 2
                        1f at durationMillis
                    }
                }

                else -> snap()
            }
        }
    ) { bich ->
        if (bich == FlipSide.BACK) {
            1f
        } else {
            0f
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .clickable(
                onClick = {
                    currentSide = if (currentSide == FlipSide.FRONT) {
                        FlipSide.BACK
                    } else {
                        FlipSide.FRONT
                    }
                }
            ) ,
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier
                .graphicsLayer {
                    cameraDistance = camDist
                    rotationY = backRotation.value
                }
                .fillMaxWidth(0.8f)
                .aspectRatio(0.65f)
                .background(Color.White)
                .alpha(backOpacity.value)
                .zIndex(1f - backRotation.value)
        ){
            Text(
                "DAMMM BACC REVEAL" ,
                modifier = Modifier.align(Alignment.Center),
                color = Color.Black
            )
        }
        Box(
            Modifier
                .graphicsLayer {
                    cameraDistance = camDist
                    rotationY = frontRotation.value
                }
                .fillMaxWidth(0.8f)
                .aspectRatio(0.65f)
                .background(Color.DarkGray)
                .alpha(frontOpacity.value)
                .zIndex(1f - frontRotation.value)
        )
    }


}


@Preview(showBackground = true)
@Composable
private fun FlipAnimationPrev() {
    FlipAnimation()
}