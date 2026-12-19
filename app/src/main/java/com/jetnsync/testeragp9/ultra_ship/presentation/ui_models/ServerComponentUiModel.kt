package com.jetnsync.testeragp9.ultra_ship.presentation.ui_models

import androidx.compose.ui.graphics.Color
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel

data class ServerUiModel(
    val type : String ,
    val id : Int ,
    val color : Color ,
    val padding : Int ,
    val scrollEnabled : Boolean = false,
    val children : List<RemoteComponentModel>
)