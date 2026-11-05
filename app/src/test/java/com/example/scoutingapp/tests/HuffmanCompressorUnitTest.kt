package com.example.scoutingapp.tests

import com.example.scoutingapp.data.randomLetterHuffmanData
import com.example.scoutingapp.data.randomLetterHuffmanResult
import com.example.scoutingapp.data.veryBigHuffmanData
import com.example.scoutingapp.data.veryBigHuffmanResult
import com.example.scoutingapp.export.GenericQRCompressor
import com.example.scoutingapp.export.HuffmanQRCompressor
import com.example.scoutingapp.export.QrSchemaLoader
import junit.framework.TestCase.assertEquals
import org.junit.Assert
import org.junit.Test

class HuffmanCompressorUnitTest {
    /**
     * Manually converts using methods from HuffmanCompressor, as the default compressQR method is meant for QR strings only.
     *
     * @return The base 64 conversion of the string (but not the codebook)
     */
    fun compressHuffman(input : String) : String{
        val n_compressor = GenericQRCompressor(QrSchemaLoader.load(), "H")
        val compressor = HuffmanQRCompressor(n_compressor, QrSchemaLoader.load())
        val freqTable : MutableList<Pair<Char?, Int?>?> =
            compressor.convertToFrequency(input)
        val canonHC : MutableMap<Char, String> =
            compressor.generateCHCCodebook(freqTable)
        var ans = compressor.encodeStringHuffman(canonHC, input)
        ans = compressor.convertIntoBase64(ans)
        return ans
    }

    @Test
    fun randomLetterHuffman(){
        assertEquals(randomLetterHuffmanResult, compressHuffman(randomLetterHuffmanData), )
    }

    @Test
    fun veryBigHuffman(){
        assertEquals(veryBigHuffmanResult, compressHuffman(veryBigHuffmanData))
    }
}