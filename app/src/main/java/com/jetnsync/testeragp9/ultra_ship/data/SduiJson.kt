package com.jetnsync.testeragp9.ultra_ship.data

import kotlinx.serialization.json.Json

object SduiJson {
    fun createJson() : Json{
        return Json {
            classDiscriminator = "type"
            ignoreUnknownKeys = true
            isLenient = true
            encodeDefaults = true
        }
    }
}