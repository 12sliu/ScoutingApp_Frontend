package com.example.scoutingapp.ui.misc_screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.scoutingapp.R
import com.example.scoutingapp.ui.theme.ScoutingAppTheme

/**
 * Composable for home screen that allows user to select either Objective or Subjective scoutin
 */
@Composable
fun HomeScreen(
    onGoToObjective : () -> Unit,
    onGoToSubjective : () -> Unit,
    modifier: Modifier
) {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.Center
        ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(id = R.dimen.padding_medium)
            )
        ) {
            Text(
                text = "Scouting App",
                style = MaterialTheme.typography.headlineSmall
            )

            NavigateScreenButton(
                labelText = "Subjective Scouting",
                onClick = onGoToSubjective,
                modifier = Modifier.fillMaxWidth(),
            )
            NavigateScreenButton(
                labelText = "Objective Scouting",
                onClick = onGoToObjective,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

/**
 * Customizable button composable that displays the [labelResourceId]
 * and triggers [onClick] lambda when this composable is clicked
 */
@Composable
fun NavigateScreenButton(
    labelText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.widthIn(min = 250.dp)
    ) {
        Text(labelText)
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    ScoutingAppTheme {
        HomeScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    dimensionResource(R.dimen.padding_medium)
                ),
            onGoToObjective = {},
            onGoToSubjective = {}
        )
    }
}