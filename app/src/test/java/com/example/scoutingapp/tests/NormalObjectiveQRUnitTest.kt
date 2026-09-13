package com.example.scoutingapp.tests

import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.matchTestData
import com.example.scoutingapp.data.objectiveTestData
import com.example.scoutingapp.export.NormalQRCompressor
import com.example.scoutingapp.export.QrSchema
import com.example.scoutingapp.export.QrSchemaLoader
import junit.framework.TestCase.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class NormalObjectiveQRUnitTest {

    @Test
    fun testQR(){
        val result : CollectionResult = CollectionResult.Objective(
            MatchContextData(
                 matchNumber = matchTestData.matchNumber,
                 scoutName = matchTestData.scoutName,
                 teamNumber = matchTestData.teamNumber
            ),
            ObjectiveCollectionData(
                objectiveTestData.shotBalls,
                objectiveTestData.passedBalls,
                objectiveTestData.minorPens,
                objectiveTestData.majorPens,
                objectiveTestData.endHang,
                objectiveTestData.autoHang,
                objectiveTestData.incapacitatedTime,
                objectiveTestData.isIncapacitated
            )
        )
        val compressor = NormalQRCompressor(QrSchemaLoader.load())
        assertEquals(
            "test",
            compressor.compress(
                result = result
            )
        )
    }
}