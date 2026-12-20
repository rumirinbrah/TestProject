package com.jetnsync.testeragp9.ultra_ship.presentation.layout_models

import com.jetnsync.testeragp9.ultra_ship.domain.LayoutConfig
import com.jetnsync.testeragp9.ultra_ship.domain.LayoutModel
import com.jetnsync.testeragp9.ultra_ship.domain.RemoteComponentModel

class RowLayoutModel(
    val rowConfig: ColumnConfig ,
    private val itemId: Int ,
    private val itemAction: String? = null ,
) : LayoutModel{
    override val id: Int
        get() = TODO("Not yet implemented")
    override val action: String?
        get() = TODO("Not yet implemented")
    override val config: LayoutConfig
        get() = TODO("Not yet implemented")
}