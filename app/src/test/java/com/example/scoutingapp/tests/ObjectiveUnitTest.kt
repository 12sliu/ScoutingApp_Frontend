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
class ObjectiveUnitTest {
    private val objectiveViewModel = ObjectiveViewModel()

    @Test
    fun testQR(){
        objectiveViewModel.onPass(objectiveTestData.passedBalls)
        objectiveViewModel.onPenalty(objectiveTestData.minorPens, objectiveTestData.majorPens)
        objectiveViewModel.onAutohang()
        objectiveViewModel.onHang(objectiveTestData.endHang)
        objectiveViewModel.onIncapacitated(objectiveTestData.incapacitatedTime)
        objectiveViewModel.onShoot(objectiveTestData.shotBalls)
        assertEquals(objectiveTestString, objectiveViewModel.generateQrString())
    }
}