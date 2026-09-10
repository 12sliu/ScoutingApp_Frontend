package com.example.scoutingapp.tests

import com.example.scoutingapp.data.objectiveTestData
import com.example.scoutingapp.data.objectiveTestString
import com.example.scoutingapp.ui.objective.ObjectiveViewModel
import junit.framework.TestCase.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ObjectiveQRUnitTest {

    @Test
    fun testQR(){
        objectiveTestData.passedBalls
        objectiveTestData.minorPens
        objectiveTestData.majorPens
        objectiveTestData.endHang
        objectiveTestData.incapacitatedTime
        objectiveTestData.shotBalls
        objectiveTestString
    }
}