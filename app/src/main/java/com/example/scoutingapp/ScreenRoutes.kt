package com.example.scoutingapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.scoutingapp.ui.misc_screens.MatchContextScreen
import com.example.scoutingapp.ui.objective.ObjectiveScoutScreen
import com.example.scoutingapp.ui.subjective.SubjectiveScoutScreen
import com.example.scoutingapp.ui.objective.ObjectiveViewModel
import com.example.scoutingapp.ui.subjective.SubjectiveViewModel

@Composable
fun ObjectiveRoute(
    viewModel: ObjectiveViewModel,
    onNavigateToQr: () -> Unit
){
    ObjectiveScoutScreen(
        viewModel = viewModel,
        nextScreen = {
            onNavigateToQr()
        },
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium)),
    )
}

@Composable
fun MatchContextRoute() {
    throw NotImplementedError()
}

@Composable
fun SubjectiveRoute(
    viewModel: SubjectiveViewModel,
    onNavigateToQr: () -> Unit
){
    SubjectiveScoutScreen(
        viewModel = viewModel,
        nextScreen = {
            onNavigateToQr()
         },
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium))
    )
}