//package com.example.scoutingapp
//
//import android.annotation.SuppressLint
//import androidx.activity.ComponentActivity
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.dimensionResource
//import androidx.compose.ui.test.junit4.createAndroidComposeRule
//import androidx.compose.ui.test.onNodeWithText
//import androidx.compose.ui.test.performClick
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.compose.ComposeNavigator
//import androidx.navigation.testing.TestNavHostController
//import com.example.scoutingapp.ui.screens.ObjectiveScoutScreen
//import com.example.scoutingapp.ui.viewModels.ObjectiveScoutViewModel
//import junit.framework.TestCase.assertTrue
//import org.junit.Before
//import org.junit.Rule
//import org.junit.Test
//
//class ObjectiveScreenTest {
//
//    @get:Rule
//    val composeTestRule = createAndroidComposeRule<ComponentActivity>()
//
//    private lateinit var navController: TestNavHostController
//
//    @Before
//    fun setupScoutNavHost() {
//        val objectiveScoutViewModel = ObjectiveScoutViewModel()
//
//        composeTestRule.setContent {
//            ObjectiveScoutScreen(
//                viewModel = objectiveScoutViewModel,
//                nextScreen = { navController.navigate(ScoutingScreen.HOME.name) },
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(dimensionResource(R.dimen.padding_medium)),
//            )
//        }
//    }
//
//    /**
//     * When shoot x1 button is clicked, the ballsShot counter increases.
//     */
//    @Test
//    fun shootButtonx1_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.shoot_x1).performClick()
//        composeTestRule.onNodeWithText("Shot Balls: 1").assertExists()
//    }
//
//    /**
//     * When shoot x3 button is clicked, the ballsShot counter increases.
//     */
//    @Test
//    fun shootButtonx3_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.shoot_x3).performClick()
//        composeTestRule.onNodeWithText("Shot Balls: 3").assertExists()
//    }
//
//    /**
//     * When shoot x9 button is clicked, the ballsShot counter increases.
//     */
//    @Test
//    fun shootButtonx9_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.shoot_x9).performClick()
//        composeTestRule.onNodeWithText("Shot Balls: 9").assertExists()
//    }
//
//    /**
//     * When pass x1 button is clicked, the ballsShot counter increases.
//     */
//    @Test
//    fun passButtonx1_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.pass_x1).performClick()
//        composeTestRule.onNodeWithText("Passed Balls: 1").assertExists()
//    }
//
//    /**
//     * When pass x3 button is clicked, the ballsPassed counter increases.
//     */
//    @Test
//    fun passButtonx3_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.pass_x3).performClick()
//        composeTestRule.onNodeWithText("Passed Balls: 3").assertExists()
//    }
//
//    /**
//     * When pass x9 button is clicked, the ballsPassed counter increases.
//     */
//    @Test
//    fun passButtonx9_verifyContent() {
//        composeTestRule.onNodeWithStringId(R.string.pass_x9).performClick()
//        composeTestRule.onNodeWithText("Passed Balls: 9").assertExists()
//    }
//}