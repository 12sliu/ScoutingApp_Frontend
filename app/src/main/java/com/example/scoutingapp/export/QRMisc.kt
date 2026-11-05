package com.example.scoutingapp.export

import android.content.Context
import android.content.res.Resources
import com.example.scoutingapp.R
import com.example.scoutingapp.data.CollectionResult
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

// For if I need a fake compressor to test QR
interface IQRCompressor {
    fun compressQR(
        result: CollectionResult
    ): String
}

object QRConstraints {
    // else it might break the QR
    const val MAX_COMMENT_LENGTH : Int = 500
}

/**
 * Singleton object with no state that just gives you the schema
 */
object QrSchemaLoader {
    fun load() : QrSchema {
        val text = requireNotNull(
            // better than using android resources as hard to test
            QrSchemaLoader::class.java
                .getResourceAsStream("/scout_schema.json")
        ).bufferedReader().use { it.readText() }
        return Json.decodeFromString<QrSchema>(text)
    }
}