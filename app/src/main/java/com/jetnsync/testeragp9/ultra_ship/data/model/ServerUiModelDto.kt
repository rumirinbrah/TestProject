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
// https://chatgpt.com/share/6b21719f-5f7c-83ee-be50-c89d3fbcf171
/*
also, where am I supposed to add this?
val json = Json {
    classDiscriminator = "type"
    ignoreUnknownKeys = true
}
im not gonna make any api calls, just gonna simulate server response locally, so will build a string & try to parse it
 */
/**
 * @param type - the parent container, col supported for now
 * @author zyzz
*/
@Serializable
data class ServerUiModelDto(
    val type : String,
    val id : Int,
    val color : String,
    val scrollEnabled : Boolean = false,
    val padding : Int,
    val children : List<RemoteComponentDto>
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
    val p : Int,
    val text : String,
    val color : String,
    val fontWeight : String,
    val fontSize : Int
) : RemoteComponentDto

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
    val p : Int,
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
    val padding: Int,
    val children: List<RemoteComponentDto> = emptyList() ,
) : RemoteComponentDto
