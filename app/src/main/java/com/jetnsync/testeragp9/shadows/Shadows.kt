package com.jetnsync.testeragp9.shadows

import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CompletableDeferred

@Composable
fun InnerShadow(
    modifier: Modifier = Modifier
) {


    Box(
        Modifier.fillMaxSize()
    ){
        Box(
            Modifier
                .size(300.dp)
                .background(Color.White)
                .innerShadow(
                    shape = RectangleShape ,
                    shadow = Shadow(
                        radius = 6.dp ,
                        color = Color(0xFF2BC486) ,
                        spread = 1.dp ,
                        offset = DpOffset(x = 5.dp , y = 5.dp)
                    )
                )
                .align(Alignment.Center)
        )
    }
}


@Composable
fun AnimatedShadow(
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed = interactionSource.collectIsPressedAsState()

    val transitionState = remember { MutableTransitionState(false) }

    val transition = rememberTransition(
        transitionState = transitionState
    )
    val outerShadowColorTemp = transition.animateColor()
        {pressed->
            if(pressed){
                Color.Transparent
            }else{
                Color(0xFF2BC486)
            }

        }
    val innerShadowColorTemp = transition.animateColor()
    {pressed->
        if(!pressed){
            Color.Transparent
        }else{
            Color(0xFFAEFDDD)
        }

    }
    val outerShadowColor = animateColorAsState(
        targetValue = if(isPressed.value){
            Color.Transparent
        }else{
            Color(0xFF2BC486)
        }
    )
    val innerShadowColor = animateColorAsState(
        targetValue = if(!isPressed.value){
            Color.Transparent
        }else{
            Color(0xFFAEFDDD)
        }
    )

    LaunchedEffect(isPressed) {
        transitionState.targetState = isPressed.value
    }

    Box(
        Modifier.fillMaxSize()
    ){
        Box(
            Modifier
                .size(300.dp)
                .clickable(
                    interactionSource = interactionSource ,
                    indication = null ,
                    onClick = {

                    }
                )
                .animatedShadow(
                    innerShadowColorTemp.value ,
                    outerShadowColorTemp.value ,
                    Color.White
                )
                .align(Alignment.Center)
        )
    }
}
@Stable
private inline fun Modifier.animatedShadow(
    innerShadowColor : Color,
    outerShadowColor : Color,
    background : Color,
): Modifier{
     return this
         .dropShadow(
             shape = RectangleShape ,
             shadow = Shadow(
                 radius = 6.dp ,
                 color = outerShadowColor ,
                 spread = 5.dp ,
                 offset = DpOffset(x = 5.dp , y = 5.dp)
             )
         )
         .background(background)
         .innerShadow(
             shape = RectangleShape ,
             shadow = Shadow(
                 radius = 6.dp ,
                 color = innerShadowColor ,
                 spread = 3.dp ,
//                 offset = DpOffset(x = 1.dp, y =1.dp)
             )
         )
}

@Preview(showBackground = true)
@Composable
private fun ShadowPrev() {
    MaterialTheme {
        AnimatedShadow()
    }
}
