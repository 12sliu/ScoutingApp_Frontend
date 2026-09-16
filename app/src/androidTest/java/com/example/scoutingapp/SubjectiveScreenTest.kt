//package com.example.scoutingapp
//
//import android.annotation.SuppressLint
//import androidx.activity.ComponentActivity
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Star
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.dimensionResource
//import androidx.compose.ui.test.assert
//import androidx.compose.ui.test.assertContentDescriptionEquals
//import androidx.compose.ui.test.hasText
//import androidx.compose.ui.test.junit4.createAndroidComposeRule
//import androidx.compose.ui.test.onAllNodesWithContentDescription
//import androidx.compose.ui.test.onNodeWithContentDescription
//import androidx.compose.ui.test.onNodeWithTag
//import androidx.compose.ui.test.onNodeWithText
//import androidx.compose.ui.test.performClick
//import androidx.compose.ui.test.performTextInput
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.compose.ComposeNavigator
//import androidx.navigation.testing.TestNavHostController
//import com.example.scoutingapp.ui.screens.SubjectiveScoutScreen
//import com.example.scoutingapp.ui.viewModels.SubjectiveScoutViewModel
//import junit.framework.TestCase.assertTrue
//import org.junit.Before
//import org.junit.Rule
//import org.junit.Test
//
//class SubjectiveScreenTest {
//
//    @get:Rule
//    val composeTestRule = createAndroidComposeRule<ComponentActivity>()
//
//    private lateinit var navController: TestNavHostController
//    private lateinit var subjectiveScoutViewModel : SubjectiveScoutViewModel;
//
//    @Before
//    fun setupScoutNavHost() {
//        subjectiveScoutViewModel = SubjectiveScoutViewModel()
//
//        composeTestRule.setContent {
//            SubjectiveScoutScreen(
//                viewModel = subjectiveScoutViewModel,
//                nextScreen = { navController.navigate(ScoutingScreen.HOME.name) },
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(dimensionResource(R.dimen.padding_medium)),
//            )
//        }
//    }
//
//    /**
//     * When input is entered into team notes, the input is saved correctly
//     */
//    @Test
//    fun teamNotes_verifyContent() {
//        val testInput ="AMOGUS"
//
//        composeTestRule.onNodeWithContentDescription("Team Notes")
//            .performTextInput(testInput)
//        composeTestRule.onNodeWithContentDescription("Team Notes").assert(hasText(testInput, ignoreCase = true))
//    }
//
//    /**
//     * When input is entered into match notes, the input is saved correctly
//     */
//    @Test
//    fun matchNotes_verifyContent() {
//        val testInput ="AMOGUS"
//
//        composeTestRule.onNodeWithContentDescription("Match Notes")
//            .performTextInput(testInput)
//        composeTestRule.onNodeWithContentDescription("Match Notes").assert(hasText(testInput, ignoreCase = true))
//    }
//
//    /**
//     * Tests if the star input is correct for agility
//     */
//    @Test
//    fun starRating_whenClicked_correctRating() {
//        val testField = "Agility"
//        val testRating = 3
//
//        composeTestRule.onNodeWithTag("$testField Star $testRating")
//            .performClick()
//        for (i in 1..testRating){
//            composeTestRule.onNodeWithTag("$testField Star $testRating").assertContentDescriptionEquals("filled")
////            Icons.Filled.Star
//        }
//    }
//
//}