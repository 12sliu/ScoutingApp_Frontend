package com.example.scoutingapp.ui.screens//package com.example.scoutingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.scoutingapp.R
import com.example.scoutingapp.data.CollectionResult
import com.example.scoutingapp.ui.components.NextScreenButton

@Composable
fun GenerateQRScreen(
    collectionResult : CollectionResult,
    nextScreen : () -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(id = R.dimen.padding_medium)
        )
    ) {
        NextScreenButton(nextScreen = nextScreen)
    }
}
