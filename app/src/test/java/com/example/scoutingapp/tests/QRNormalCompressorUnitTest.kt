package com.example.scoutingapp.tests

import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.SubjectiveCollectionData
import com.example.scoutingapp.data.blankSubjectiveData
import com.example.scoutingapp.data.blankSubjectiveNormalResult
import com.example.scoutingapp.data.errorSubjectiveData
import com.example.scoutingapp.data.errorSubjectiveNormalResult
import com.example.scoutingapp.data.matchTestData
import com.example.scoutingapp.data.maxObjectiveData
import com.example.scoutingapp.data.maxObjectiveNormalResult
import com.example.scoutingapp.data.maxSubjectiveData
import com.example.scoutingapp.data.maxSubjectiveNormalResult
import com.example.scoutingapp.data.testObjectiveData
import com.example.scoutingapp.data.testObjectiveNormalResult
import com.example.scoutingapp.data.testSubjectiveData
import com.example.scoutingapp.data.testSubjectiveNormalResult
import com.example.scoutingapp.export.GenericQRCompressor
import com.example.scoutingapp.export.QrSchemaLoader
import junit.framework.TestCase.assertEquals
import org.junit.Test

/**
 * Local unit test to test the Compressor with a fake CollectionResult,
 * which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class QRNormalCompressorUnitTest {

    val schemaVersion = 4;

    private fun testSubjectiveQR(matchTestData : MatchContextData, subjectiveTestData : SubjectiveCollectionData) : String {
        val compressor = GenericQRCompressor(QrSchemaLoader.load(), "N")
        return compressor.compressQR(
                result = CollectionResult.Subjective(
                    matchTestData,
                    subjectiveTestData
                )
            )
    }

    private fun testObjectiveQR(matchTestData : MatchContextData, objectiveTestData : ObjectiveCollectionData) : String {
        val compressor = GenericQRCompressor(QrSchemaLoader.load(), "N")
        return compressor.compressQR(
                result = CollectionResult.Objective(
                    matchTestData,
                    objectiveTestData
                )
            )
    }

    @Test
    fun testSubjective(){
        assertEquals( testSubjectiveNormalResult, testSubjectiveQR(matchTestData, testSubjectiveData))
    }

    @Test
    fun errorSubjective(){
//        assert(testSubjectiveQR(matchTestData, errorSubjectiveData, errorSubjectiveNormalResult))
        assertEquals( errorSubjectiveNormalResult, testSubjectiveQR(matchTestData, errorSubjectiveData))
    }

    @Test
    fun blankSubjective(){
//        assert(testSubjectiveQR(matchTestData, blankSubjectiveData, blankSubjectiveNormalResult))
        assertEquals( blankSubjectiveNormalResult, testSubjectiveQR(matchTestData, blankSubjectiveData))
    }

    @Test
    fun testObjective(){
//        assert(testObjectiveQR(matchTestData, testObjectiveData, testObjectiveNormalResult))
        assertEquals( testObjectiveNormalResult, testObjectiveQR(matchTestData, testObjectiveData))
    }

    @Test
    fun maxObjective(){
//        assert(testObjectiveQR(matchTestData, maxObjectiveData, maxObjectiveNormalResult))
        assertEquals( maxObjectiveNormalResult, testObjectiveQR(matchTestData, maxObjectiveData))
    }

    @Test
    fun maxSubjective(){
//        assert(testSubjectiveQR(matchTestData, maxSubjectiveData, maxSubjectiveDatativeString))
        assertEquals( maxSubjectiveNormalResult, testSubjectiveQR(matchTestData, maxSubjectiveData))
    }
}