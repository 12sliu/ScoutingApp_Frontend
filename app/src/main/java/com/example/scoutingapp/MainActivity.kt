package com.example.scoutingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.scoutingapp.data.SubjectiveScoutUIState
import com.example.scoutingapp.ui.screens.GenerateQRScreen
import com.example.scoutingapp.ui.screens.HomeScreen
import com.example.scoutingapp.ui.screens.ObjectiveScoutScreen
import com.example.scoutingapp.ui.screens.SubjectiveScoutScreen
import com.example.scoutingapp.ui.theme.ScoutingAppTheme
import com.example.scoutingapp.ui.viewModels.ObjectiveScoutViewModel
import com.example.scoutingapp.ui.viewModels.SubjectiveScoutViewModel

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
    ) {
            innerPadding ->
        val subjectiveScoutViewModel : SubjectiveScoutViewModel = viewModel()
        val subjectiveUiState by subjectiveScoutViewModel.uiState.collectAsState()

        val objectiveScoutViewModel : ObjectiveScoutViewModel = viewModel()
        val objectiveUiState by objectiveScoutViewModel.uiState.collectAsState()

        val lastCollectionMode by rememberSaveable {
            mutableStateOf<ScoutingScreen?>(null)
        }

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
                        navController.navigate(ScoutingScreen.OBJECTIVE.name)
                        lastCollectionMode = ScoutingScreen.OBJECTIVE
                    },
                    onGoToSubjective = {
                        navController.navigate(ScoutingScreen.SUBJECTIVE.name)
                        lastCollectionMode = ScoutingScreen.SUBJECTIVE
                   },
                )
            }
            composable(route = ScoutingScreen.SUBJECTIVE.name) {
                SubjectiveScoutScreen(
                    state = subjectiveUiState,
                    updateState = { subjectiveScoutViewModel.updateState(it) },
                    nextScreen = {navController.navigate(ScoutingScreen.HOME.name)},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium)),
                )
            }
            composable(route = ScoutingScreen.OBJECTIVE.name) {
                ObjectiveScoutScreen(
                    state = objectiveUiState,
                    viewModel = objectiveScoutViewModel,
                    nextScreen = {navController.navigate(ScoutingScreen.HOME.name)},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium)),
                )
            }
            composable(route = ScoutingScreen.QR_GENERATION.name) {
                GenerateQRScreen(
                    collectionmode = lastCollectionMode,
                    state = objectiveUiState,
                    viewModel = objectiveScoutViewModel,
                    nextScreen = {navController.navigate(ScoutingScreen.HOME.name)},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium)),
                )
            }
        }
    }
}

enum class ScoutingScreen(
    @StringRes val label: Int,
) {
    HOME(R.string.home),
    MATCH_SELECTION(R.string.match_selection),
    SUBJECTIVE(R.string.subjective_scouting),
    OBJECTIVE(R.string.objective_scouting),
    QR_GENERATION(R.string.qr_generation)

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