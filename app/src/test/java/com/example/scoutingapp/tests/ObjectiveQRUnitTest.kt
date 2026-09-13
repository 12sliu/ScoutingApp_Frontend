package com.example.scoutingapp.tests

import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.data.matchTestData
import com.example.scoutingapp.data.objectiveTestData
import com.example.scoutingapp.data.objectiveTestString
import com.example.scoutingapp.ui.objective.ObjectiveViewModel
import junit.framework.TestCase.assertEquals
import org.junit.Test
import kotlin.Int
import kotlin.String

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ObjectiveQRUnitTest {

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


    }
}