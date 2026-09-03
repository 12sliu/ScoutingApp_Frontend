package com.example.scoutingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.scoutingapp.ui.misc_screens.GenerateQRScreen
import com.example.scoutingapp.ui.misc_screens.HomeScreen
import com.example.scoutingapp.ui.theme.ScoutingAppTheme
import com.example.scoutingapp.ui.objective.ObjectiveViewModel
import com.example.scoutingapp.ui.subjective.SubjectiveViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScoutingAppTheme {
                ScoutingApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoBar(){
    TopAppBar(
        title = { Text("Match 167, Scouting 81731") },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}

//@PreviewScreenSizes
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ScoutingApp(
    navController: NavHostController = rememberNavController(),
) {
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route

    Scaffold(
        topBar = {
            if (currentRoute != ScoutingScreen.HOME.name){
                InfoBar()
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ScoutingScreen.HOME.name,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            composable(route = ScoutingScreen.HOME.name) {
                HomeScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            dimensionResource(R.dimen.padding_medium)
                        ),
                    onGoToObjective = {
                        navController.navigate(ScoutingScreen.OBJECTIVE_COLLECT.name)
                    },
                    onGoToSubjective = {
                        navController.navigate(ScoutingScreen.SUBJECTIVE_COLLECT.name)
                   },
                )
            }
            navigation(
                startDestination = ScoutingScreen.OBJECTIVE_COLLECT.name,
                route = ScoutingScreen.OBJECTIVE_GRAPH.name
            ) {
                composable(route = ScoutingScreen.OBJECTIVE_COLLECT.name) {
                    val objectiveViewModel : ObjectiveViewModel = viewModel()
                    ObjectiveRoute(
                        viewModel = objectiveViewModel,
                        onNavigateToQr = {
                            navController.navigate(
                                ObjectiveQrRoute(objectiveViewModel.generateQrString())
                            )
                        }
                    )
                }
                composable<ObjectiveQrRoute> { backStackEntry ->
                    val route = backStackEntry.toRoute<ObjectiveQrRoute>()
                    GenerateQRScreen(
                        qrString = route.qr,
                        nextScreen = {
                            navController.popBackStack(
                                route = ScoutingScreen.HOME.name,
                                inclusive = true
                            )
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(dimensionResource(R.dimen.padding_medium)),
                    )
                }
            }
            navigation(
                startDestination = ScoutingScreen.SUBJECTIVE_COLLECT.name,
                route = ScoutingScreen.SUBJECTIVE_GRAPH.name
            ) {
                composable(route = ScoutingScreen.SUBJECTIVE_COLLECT.name) { entry ->
                    val subjectiveViewModel : SubjectiveViewModel = viewModel()
                    SubjectiveRoute(
                        viewModel = subjectiveViewModel,
                        onNavigateToQr = {
                            navController.navigate(
                                ObjectiveQrRoute(subjectiveViewModel.generateQrString())
                            )
                        }
                    )
                }
                composable<SubjectiveQrRoute> { backStackEntry ->
                    val route = backStackEntry.toRoute<SubjectiveQrRoute>()
                    GenerateQRScreen(
                        qrString = route.qr,
                        nextScreen = {
                            navController.popBackStack(
                                route = ScoutingScreen.HOME.name,
                                inclusive = true
                            )
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(dimensionResource(R.dimen.padding_medium)),
                    )
                }
            }
        }
    }
}

enum class ScoutingScreen(
    @StringRes val label: Int,
) {
    HOME(R.string.home),
    MATCH_SELECTION(R.string.match_selection),
    SUBJECTIVE_GRAPH(R.string.subjective_graph),
    OBJECTIVE_GRAPH(R.string.objective_graph),
    SUBJECTIVE_COLLECT(R.string.subjective_scouting),
    OBJECTIVE_COLLECT(R.string.objective_scouting),
    SUBJECTIVE_QR(R.string.subjective_qr),
    OBJECTIVE_QR(R.string.objective_scouting)
}

//                    modifier = modifier,
//                    navigationIcon = {
//                        if (!navController.currentDestination!!.equals(ScoutingScreen.HOME.name)) {
//                            IconButton(onClick = { navController.navigateUp() }) {
//                                Icon(
//                                    imageVector = Icons.Filled.ArrowBack,
//                                    contentDescription = stringResource(R.string.back_button)
//                                )
//                            }
//                        }
//                    }