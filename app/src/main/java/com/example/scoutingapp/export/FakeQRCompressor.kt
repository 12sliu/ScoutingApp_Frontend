package com.example.scoutingapp.export

import com.example.scoutingapp.data.CollectionResult

class FakeQRCompressor : IQRCompressor{

    override fun compressQR(
        result: CollectionResult
    ): String {
        return "Testing String"
    }
}