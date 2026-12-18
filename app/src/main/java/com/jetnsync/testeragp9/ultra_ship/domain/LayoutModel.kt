package com.jetnsync.testeragp9.ultra_ship.domain

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

class ColumnLayoutModel(
    val config: ColumnConfig ,
    private val itemId: Int ,
    private val itemAction: String? = null ,
) : RemoteComponentModel {
    override val id: Int
        get() = itemId
    override val action: String?
        get() = itemAction

    fun alignment(): Alignment.Horizontal {
        return with(config) { mapToColumnAlignment() }
    }
    fun arrangement(): Arrangement.Vertical {
        return with(config) { mapToColumnArrangement() }
    }
}

/**
 * @param weight we need this one to determine if the component should fill the whole screen size
 * @author zyzz
 */
data class ColumnConfig(
    val weight: Float ,
    val alignment: ColumnLayoutAlignment ,
    val arrangement: ColumnLayoutArrangement ,
    val children: List<RemoteComponentModel> ,
    val padding: Int
)

enum class LayoutAlignment(val id: Int) {
    TopStart(1) ,
    TopCenter(2) ,
    TopEnd(3) ,

    CenterStart(4) ,
    Center(5) ,
    CenterEnd(6) ,

    BottomStart(7) ,
    BottomCenter(8) ,
    BottomEnd(9) ,
}

enum class ColumnLayoutAlignment(val id: Int) {
    Start(1) ,
    CenterHorizontally(2) ,
    End(3)
}

context(config: ColumnConfig)
fun mapToColumnAlignment(): Alignment.Horizontal {
//    val item = try {
//        ColumnLayoutAlignment.entries.first {
//            it.ordinal == config.alignment
//        }
//    } catch (e : NoSuchElementException) {
//        ColumnLayoutAlignment.CenterHorizontally
//    }
    return when (config.alignment) {
        ColumnLayoutAlignment.Start -> {
            Alignment.Start
        }

        ColumnLayoutAlignment.CenterHorizontally -> {
            Alignment.CenterHorizontally
        }

        ColumnLayoutAlignment.End -> {
            Alignment.End
        }
    }
}

enum class ColumnLayoutArrangement(val id: Int) {
    Top(1) ,
    CenterVertically(2) ,
    Bottom(3)
}
context(config: ColumnConfig)
fun mapToColumnArrangement(): Arrangement.Vertical {
    return when (config.arrangement) {
        ColumnLayoutArrangement.Top -> {
            Arrangement.Top
        }

        ColumnLayoutArrangement.CenterVertically -> {
            Arrangement.Center
        }

        ColumnLayoutArrangement.Bottom -> {
            Arrangement.Bottom
        }
    }
}
/*
val item = try {
        ColumnLayoutArrangement.entries.first {
            it.ordinal == this
        }
    } catch (e: NoSuchElementException) {
        ColumnLayoutArrangement.CenterVertically
    }
    return when (item) {
        ColumnLayoutArrangement.Top -> {
            Arrangement.Top
        }

        ColumnLayoutArrangement.CenterVertically -> {
            Arrangement.Center
        }

        ColumnLayoutArrangement.Bottom -> {
            Arrangement.Bottom
        }
    }
 */
@Composable
fun IDK(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally ,
        verticalArrangement = Arrangement.Center
    ) {

    }
}
