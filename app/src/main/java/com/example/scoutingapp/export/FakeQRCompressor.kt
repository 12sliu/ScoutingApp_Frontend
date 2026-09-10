package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

class FakeQRCompressor : IQRCompressor{
    override fun compress(
        result: CollectionResult,
        schema: QrSchema
    ): String {
        return "Testing String"
    }
}