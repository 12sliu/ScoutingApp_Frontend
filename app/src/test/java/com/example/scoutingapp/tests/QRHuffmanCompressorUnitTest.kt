package com.example.scoutingapp.tests

import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.SubjectiveCollectionData
import com.example.scoutingapp.data.blankSubjectiveData
import com.example.scoutingapp.data.blankSubjectiveHuffmanResult
import com.example.scoutingapp.data.blankSubjectiveNormalResult
import com.example.scoutingapp.data.errorSubjectiveData
import com.example.scoutingapp.data.errorSubjectiveHuffmanResult
import com.example.scoutingapp.data.errorSubjectiveNormalResult
import com.example.scoutingapp.data.matchTestData
import com.example.scoutingapp.data.maxObjectiveData
import com.example.scoutingapp.data.maxObjectiveHuffmanResult
import com.example.scoutingapp.data.maxObjectiveNormalResult
import com.example.scoutingapp.data.testObjectiveData
import com.example.scoutingapp.data.testObjectiveHuffmanResult
import com.example.scoutingapp.data.testObjectiveNormalResult
import com.example.scoutingapp.data.testSubjectiveData
import com.example.scoutingapp.data.testSubjectiveHuffmanResult
import com.example.scoutingapp.data.testSubjectiveNormalResult
import com.example.scoutingapp.export.GenericQRCompressor
import com.example.scoutingapp.export.HuffmanQRCompressor
import com.example.scoutingapp.export.QrSchemaLoader
import junit.framework.TestCase.assertEquals
import org.junit.Test

/**
 * Local unit test to test the Huffman Compressor with a fake CollectionResult,
 * which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class QRHuffmanCompressorUnitTest {

    val schemaVersion = 4;
    val n_compressor = GenericQRCompressor(QrSchemaLoader.load(), "H")
    val compressor : HuffmanQRCompressor = HuffmanQRCompressor(n_compressor, QrSchemaLoader.load())

    private fun testSubjectiveQR(
        matchTestData: MatchContextData,
        subjectiveTestData: SubjectiveCollectionData,
        expected: String
    ) {
        val actual = compressor.compressQR(
            result = CollectionResult.Subjective(
                matchTestData,
                subjectiveTestData
            )
        )
        assertEquals(expected, actual)
    }

    private fun testObjectiveQR(
        matchTestData: MatchContextData,
        objectiveTestData: ObjectiveCollectionData,
        expected: String
    ) {
        val actual = compressor.compressQR(
            result = CollectionResult.Objective(
                matchTestData,
                objectiveTestData
            )
        )
        assertEquals(expected, actual)
    }

    @Test
    fun testSubjective() {
        testSubjectiveQR(matchTestData, testSubjectiveData, testSubjectiveHuffmanResult)
    }

    @Test
    fun errorSubjective() {
        testSubjectiveQR(matchTestData, errorSubjectiveData, errorSubjectiveHuffmanResult)
    }

    @Test
    fun blankSubjective() {
        testSubjectiveQR(matchTestData, blankSubjectiveData, blankSubjectiveHuffmanResult)
    }

    @Test
    fun testObjective() {
        testObjectiveQR(matchTestData, testObjectiveData, testObjectiveHuffmanResult)
    }

    @Test
    fun maxObjective() {
        testObjectiveQR(matchTestData, maxObjectiveData, maxObjectiveHuffmanResult)
    }
}