package com.jetnsync.testeragp9.ultra_ship.data

import com.jetnsync.testeragp9.ultra_ship.data.model.ServerUiModelDto

fun decodeSdui(schema : String) : ServerUiModelDto?{
    return try {
        SduiJson.createJson().decodeFromString<ServerUiModelDto>(schema)
    } catch (exception : Exception) {
        exception.printStackTrace()
        null
    }
}