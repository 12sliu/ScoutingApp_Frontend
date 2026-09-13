package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

class FakeQRCompressor : IQRCompressor{
    override fun compress(
        result: CollectionResult
    ): String {
        return "Testing String"
    }
}