package com.jetnsync.testeragp9.ultra_ship.presentation.ui_models

import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel

data class ServerUiModel(
    val type : String,
    val id : Int,
    val padding : Int,
    val children : List<RemoteComponentModel>
)