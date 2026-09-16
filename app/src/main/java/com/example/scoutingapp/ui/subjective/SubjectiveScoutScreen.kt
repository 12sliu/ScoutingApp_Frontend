package com.example.scoutingapp.ui.subjective

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scoutingapp.R
import com.example.scoutingapp.data.SubjectiveCollectionData
import com.example.scoutingapp.export.QRConstraints
import com.example.scoutingapp.ui.components.NextScreenButton
import com.example.scoutingapp.ui.theme.Grey
import com.example.scoutingapp.ui.theme.ScoutingAppTheme
import com.example.scoutingapp.ui.theme.StarYellow

/**
 *
 */
@Composable
fun SubjectiveScoutScreen(
    viewModel : SubjectiveViewModel = viewModel(),
    nextScreen: () -> Unit,
    modifier: Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val updateState: (SubjectiveCollectionData) -> Unit = {
        viewModel.updateState(it)
    }

    val starRatings: List<Triple<String, Int, (Int) -> SubjectiveCollectionData>> = listOf(
        Triple("Agility", state.agility)
        { rating -> state.copy(agility = rating) },
        Triple("Field Awareness", state.fieldAwareness)
        { rating -> state.copy(fieldAwareness = rating) },
        Triple("Defense", state.defense)
        { rating -> state.copy(defense = rating) },
        Triple("Reliability", state.reliability)
        { rating -> state.copy(reliability = rating) },
    )
    Column() {
        Column(
            modifier = modifier.weight(1f),
            verticalArrangement = Arrangement.Bottom
        ) {
            Row() {
                // Only allow text to be edited if new notes aren't longer than max_comment
                // Also bans field separator and section separator used in schema from being used
                // Otherwise QR would break
                Column() {
                    NotesTextbox(state.teamNotes, "Team Notes",
                        {notes ->
                            if (notes.length <= QRConstraints.MAX_COMMENT_LENGTH &&
                                !notes.contains("|") && !notes.contains("/")) {
                                updateState(state.copy(teamNotes = notes))
                            }},)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column() {
                    NotesTextbox(state.matchNotes, "Match Notes",
                        {notes ->
                            if (notes.length <= QRConstraints.MAX_COMMENT_LENGTH &&
                                !notes.contains("|") && !notes.contains("/")) {
                                updateState(state.copy(matchNotes = notes))
                            }},)
                }
            }
            Column() {
                starRatings.forEach { (label, rating, updateStateFunc) ->
                    Text(
                        text = label,
                        modifier = Modifier.padding(3.dp)
                    )
                    StarRatingBar(rating = rating, contentDesc = label) { rating -> updateState(updateStateFunc(rating)) }
                }
            }

            Row(modifier = Modifier.fillMaxWidth(),
            ){
                BooleanSwitch(state.deadRobot,
                    {value -> updateState(state.copy(deadRobot = value))}, modifier,
                    R.string.dead_robot
                )
                Spacer(Modifier.width(48.dp))
                BooleanSwitch(state.defendedOn,
                    {value -> updateState(state.copy(defendedOn = value))}, modifier,
                    R.string.defended_on
                )
            }
        }
        NextScreenButton (nextScreen = nextScreen)
    }
}

@Composable
fun NotesTextbox(
    userNotes : String,
    labelText : String,
    onUserNotesChanged : (String) -> Unit,
){
    OutlinedTextField(
        value = userNotes,
        singleLine = true,
        shape = shapes.large,
        modifier = Modifier
            .width(170.dp)
            .height(320.dp)
            .semantics {contentDescription = labelText},
        minLines = 5,
        maxLines = 5,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = colorScheme.surface,
            unfocusedContainerColor = colorScheme.surface,
            disabledContainerColor = colorScheme.surface,
        ),
        onValueChange = onUserNotesChanged,
        label = {Text(text = labelText)},
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Done
        ),
    )
}

@Composable
fun BooleanSwitch(
    roundUp: Boolean,
    onRoundUpChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    @StringRes labelText: Int
) {
    Column() {
        Text(
            text = stringResource(labelText),
            modifier = Modifier.padding(top = 3.dp)
        )
        Switch(
            modifier = Modifier
                .wrapContentWidth(Alignment.End),
            checked = roundUp,
            onCheckedChange = onRoundUpChanged
        )
    }
}

@Composable
fun StarRatingBar(
    maxStars: Int = 5,
    rating: Int,
    contentDesc: String,
    onRatingChanged: (Int) -> Unit
) {
    val density = LocalDensity.current.density // neat trick for adaptable screen sizes
    val starSize = (16f * density).dp
    val starSpacing = (0.5f * density).dp

    Row(
        modifier = Modifier.selectableGroup(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..maxStars) {
            val isSelected = i <= rating
            val icon = if (isSelected) Icons.Filled.Star else Icons.Default.Star
            val iconTintColor = if (isSelected) StarYellow
                else Grey
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTintColor,
                modifier = Modifier
                    .selectable(
                        selected = isSelected,
                        onClick = {
                            onRatingChanged(i)
                        }
                    )
                    .width(starSize)
                    .height(starSize)
                    .testTag("$contentDesc Star $i")
                    .semantics{contentDescription = if (isSelected) "filled" else "empty"}
            )

            if (i < maxStars) {
                Spacer(modifier = Modifier.width(starSpacing))
            }
        }
    }
}

@Preview
@Composable
fun SubjectiveScoutScreenPreview() {
    ScoutingAppTheme {
        SubjectiveScoutScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    dimensionResource(R.dimen.padding_medium)
                ),
            nextScreen = {}
        )
    }
}