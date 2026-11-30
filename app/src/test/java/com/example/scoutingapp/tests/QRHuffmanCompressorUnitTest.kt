package com.example.scoutingapp.tests

import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.SubjectiveCollectionData
import com.example.scoutingapp.data.blankSubjectiveData
import com.example.scoutingapp.data.blankSubjectiveHuffmanResult
import com.example.scoutingapp.data.errorSubjectiveData
import com.example.scoutingapp.data.matchTestData
import com.example.scoutingapp.data.maxObjectiveData
import com.example.scoutingapp.data.maxObjectiveHuffmanResult
import com.example.scoutingapp.data.testObjectiveData
import com.example.scoutingapp.data.testObjectiveHuffmanResult
import com.example.scoutingapp.data.testSubjectiveData
import com.example.scoutingapp.data.testSubjectiveHuffmanResult
import com.example.scoutingapp.export.GenericQRCompressor
import com.example.scoutingapp.export.HuffmanQRCompressor
import com.example.scoutingapp.export.QrSchemaLoader
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

/**
 * Local unit tests for the Huffman compressor using fake CollectionResults.
 */
class QRHuffmanCompressorUnitTest {

    private fun testSubjectiveQR(
        matchTestData: MatchContextData,
        subjectiveTestData: SubjectiveCollectionData
    ): String {
        val schema = QrSchemaLoader.load()
        val normalCompressor = GenericQRCompressor(schema, "H")
        val compressor = HuffmanQRCompressor(normalCompressor, schema)

        return compressor.compressQR(
            result = CollectionResult.Subjective(
                matchTestData,
                subjectiveTestData
            )
        )
    }

    private fun testObjectiveQR(
        matchTestData: MatchContextData,
        objectiveTestData: ObjectiveCollectionData
    ): String {
        val schema = QrSchemaLoader.load()
        val normalCompressor = GenericQRCompressor(schema, "H")
        val compressor = HuffmanQRCompressor(normalCompressor, schema)

        return compressor.compressQR(
            result = CollectionResult.Objective(
                matchTestData,
                objectiveTestData
            )
        )
    }

    @Test
    fun testSubjective() {
        assertEquals(
            testSubjectiveHuffmanResult,
            testSubjectiveQR(matchTestData, testSubjectiveData)
        )
    }

    @Test
    fun errorSubjective() {
        assertThrows(IllegalArgumentException::class.java) {
            testSubjectiveQR(matchTestData, errorSubjectiveData)
        }
    }

    @Test
    fun blankSubjective() {
        assertEquals(
            blankSubjectiveHuffmanResult,
            testSubjectiveQR(matchTestData, blankSubjectiveData)
        )
    }

    @Test
    fun testObjective() {
        assertEquals(
            testObjectiveHuffmanResult,
            testObjectiveQR(matchTestData, testObjectiveData)
        )
    }

    @Test
    fun maxObjective() {
        assertEquals(
            maxObjectiveHuffmanResult,
            testObjectiveQR(matchTestData, maxObjectiveData)
        )
    }
}