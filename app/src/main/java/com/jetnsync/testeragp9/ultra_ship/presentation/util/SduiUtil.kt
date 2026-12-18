package com.jetnsync.testeragp9.ultra_ship.presentation.util

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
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
        .padding(config.p.dp)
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

