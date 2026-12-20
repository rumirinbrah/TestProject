package com.jetnsync.testeragp9.ultra_ship.domain

import androidx.compose.foundation.layout.PaddingValues

/**
 * common to be used by any UI related components
 * @author zyzz
*/
interface RemoteComponentModel{
    val id : Int
    val action : String?
}
interface WidgetModel : RemoteComponentModel {
    val config : WidgetConfig
}
/**
 * @param h height
 * @author zyzz
*/
data class WidgetConfig(
    val h : Int = 0,
    val w : Int = 0,
    val p : PaddingValues = PaddingValues()
)

