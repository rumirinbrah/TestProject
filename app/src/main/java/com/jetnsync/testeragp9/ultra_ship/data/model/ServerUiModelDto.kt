package com.jetnsync.testeragp9.ultra_ship.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// dev note - you need discriminator to distinguish between nested children here cause they share a common parent
/*
val json = Json {
    classDiscriminator = "type"
    ignoreUnknownKeys = true
}
 */
/**
 * @param type - the parent container, col supported for now
 * @author zyzz
*/
@Serializable
data class ServerUiModelDto(
    val type : String ,
    val id : Int ,
    val color : String ,
    val scrollEnabled : Boolean = false ,
    val padding : PaddingValuesDto = PaddingValuesDto() ,
    val children : List<RemoteComponentDto>
)
@Serializable
data class PaddingValuesDto(
    val top : Int = 0,
    val bottom : Int = 0,
    val start: Int = 0,
    val end : Int = 0,
)

@Serializable
sealed interface RemoteComponentDto {
    val id: Int
    val action: String?
    val type: String
}
@Serializable
@SerialName("text")
data class TextWidgetDto(
    override val type: String,
    override val action: String?,
    override val id: Int,
    val h : Int,
    val w : Int,
    val p : PaddingValuesDto = PaddingValuesDto() ,
    val text : String,
    val color : String,
    val fontWeight : String,
    val fontSize : Int
) : RemoteComponentDto
// button -> weight 1f ; button -> wt 1f (fill = false)

enum class TextFontWeightDto{
    BOLD,
    MEDIUM,
    NORMAL
}

@Serializable
@SerialName("button")
data class ButtonWidgetDto(
    override val type: String,
    override val action: String?,
    override val id: Int,
    val h : Int,
    val w : Int,
    val p : PaddingValuesDto = PaddingValuesDto() ,
    val text : String,
    val contentColor : String,
    val fontWeight : String? = null,
    val fontSize : Int,
    val containerColor : String,
) : RemoteComponentDto

@Serializable
@SerialName("col")
data class ColumnLayoutDto(
    override val type: String ,
    override val action: String? =null ,
    override val id: Int ,
    val weight: Float ,
    val alignment: Int ,
    val arrangement: Int ,
    val padding: PaddingValuesDto = PaddingValuesDto() ,
    val color : String? = null,
    val children: List<RemoteComponentDto> = emptyList() ,
) : RemoteComponentDto
