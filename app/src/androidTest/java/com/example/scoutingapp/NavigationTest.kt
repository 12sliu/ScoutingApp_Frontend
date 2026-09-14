//package com.example.scoutingapp
//
//import androidx.activity.ComponentActivity
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.test.junit4.createAndroidComposeRule
//import androidx.compose.ui.test.onNodeWithText
//import androidx.compose.ui.test.performClick
//import androidx.navigation.compose.ComposeNavigator
//import androidx.navigation.testing.TestNavHostController
//import androidx.test.platform.app.InstrumentationRegistry
//import androidx.test.ext.junit.runners.AndroidJUnit4
//
//import org.junit.Test
//import org.junit.runner.RunWith
//
//import org.junit.Assert.*
//import org.junit.Before
//import org.junit.Rule
//
///**
// * Instrumented test, which will execute on an Android device.
// *
// * See [testing documentation](http://d.android.com/tools/testing).
// */
//@RunWith(AndroidJUnit4::class)
//class NavigationTest {
//    @get:Rule
//    val composeTestRule = createAndroidComposeRule<ComponentActivity>()
//
//    private lateinit var navController: TestNavHostController
//
//    @Before
//    fun setupScoutNavHost() {
//        composeTestRule.setContent {
//            navController = TestNavHostController(LocalContext.current).apply {
//                navigatorProvider.addNavigator(ComposeNavigator())
//            }
//            ScoutingApp(navController = navController)
//        }
//    }
//
//    @Test
//    fun scoutNavHost_verifyStartDestination() {
//        navController.assertCurrentRouteName(ScoutingScreen.HOME.name)
//    }
//
//    @Test
//    fun scoutNavHost_clickObjective_navigatesToHomeScreen() {
//        composeTestRule.onNodeWithText("Objective Scouting")
//            .performClick()
//        composeTestRule.onNodeWithText("Next Screen")
//            .performClick()
//        navController.assertCurrentRouteName(ScoutingScreen.HOME.name)
//    }
//
//    @Test
//    fun cupcakeNavHost_clickSubjective_navigatesToHomeScreen() {
//        composeTestRule.onNodeWithText("Subjective Scouting")
//            .performClick()
//        composeTestRule.onNodeWithText("Next Screen")
//            .performClick()
//        navController.assertCurrentRouteName(ScoutingScreen.HOME.name)
//    }
//
//    @Test
//    fun cupcakeNavHost_clickHome_navigatesToSubjectiveScreen() {
//        composeTestRule.onNodeWithText("Subjective Scouting")
//            .performClick()
//        navController.assertCurrentRouteName(ScoutingScreen.SUBJECTIVE.name)
//    }
//
//    @Test
//    fun cupcakeNavHost_clickHome_navigatesToObjectiveScreen() {
//        composeTestRule.onNodeWithText("Objective Scouting")
//            .performClick()
//        navController.assertCurrentRouteName(ScoutingScreen.OBJECTIVE.name)
//    }
//}