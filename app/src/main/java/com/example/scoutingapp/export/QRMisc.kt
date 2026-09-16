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
    fun compress(
        result: CollectionResult,
        compressionType: String = "N"
    ): String
}

object QRConstraints {
    // else it might break the QR
    const val MAX_COMMENT_LENGTH : Int = 500
}

object QrSchemaLoader {
    fun load() : QrSchema {
        val text = requireNotNull(
            // awful - this is a Java method so you need to get the java class
            // better than using android resources as hard to test
            QrSchemaLoader::class.java
                .getResourceAsStream("/scout_schema.json")
        ).bufferedReader().use { it.readText() }
        return Json.decodeFromString<QrSchema>(text)
    }
}