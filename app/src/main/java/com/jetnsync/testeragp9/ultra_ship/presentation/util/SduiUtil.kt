package com.jetnsync.testeragp9.ultra_ship.presentation.util

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jetnsync.testeragp9.ultra_ship.data.model.TextFontWeightDto
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel
import com.jetnsync.testeragp9.ultra_ship.domain.WidgetConfig
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract
import androidx.core.graphics.toColorInt
import com.jetnsync.testeragp9.ultra_ship.domain.LayoutConfig

@OptIn(ExperimentalContracts::class)
fun Modifier.dynamicClickable(model : RemoteComponentModel , onAction :(String)->Unit) : Modifier{
    val action = model.action
    return if(actionExists(action)){
        this.clickable {
            println("action $action")
            onAction(action)
        }
    }else{
        println("Action dont exists $action")
        this
    }
}
@Stable
@Composable
fun Modifier.colDynamicScroll(enabled : Boolean) : Modifier{
    return if(enabled){
        this.verticalScroll(rememberScrollState())
    }else{
        this
    }
}

@Stable
internal fun Modifier.debugBorder(debug : Boolean) : Modifier{
    return if(debug){
        this.border(1.dp,Color.Black)
    }else{
        this
    }
}

@ExperimentalContracts
fun actionExists(action : String?): Boolean{
    contract {
        returns(true) implies (action!=null)
    }
    println("action is contract is $action")

    return action != null
}

fun Modifier.applyWidgetConfig(config: WidgetConfig): Modifier{
    return this
        .padding(config.p)
        .applyWidgetHeightIfExists(config.h)
        .applyWidgetWidthIfExists(config.w)
}
private fun Modifier.applyWidgetHeightIfExists(h : Int): Modifier{
    return if(h<=0){
        this
    }else{
        this.height(h.dp)
    }
}
private fun Modifier.applyWidgetWidthIfExists(w : Int): Modifier{
    return if(w<=0){
        this
    }else{
        this.width(w.dp)
    }
}

@Stable
fun Modifier.applyLayoutConfig(config: LayoutConfig , debug : Boolean = false) : Modifier{
    return this
        .backgroundIfExists(config.color)
        .debugBorder(debug)
        .padding(config.padding)
}
private fun Modifier.backgroundIfExists(color: Color?) : Modifier{
    return if(color!=null){
        this.background(color)
    }else{
        this
    }
}

fun String.toColor(default : Color = Color.Black) : Color{
    return try{
        val extractedColor = Color(this.toColorInt())
        extractedColor
    }catch (e: Exception){
        e.printStackTrace()
        Color.Black
    }
}

@Composable
fun String.toFontWeight(default : FontWeight = FontWeight.Normal): FontWeight{
    return when(this.lowercase()){
        TextFontWeightDto.NORMAL.name.lowercase()->{
            FontWeight.Normal
        }
        TextFontWeightDto.MEDIUM.name.lowercase()->{
            FontWeight.Medium
        }
        TextFontWeightDto.BOLD.name.lowercase()->{
            FontWeight.Bold
        }
        else ->{
            default
        }
    }
}

