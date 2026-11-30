package com.example.scoutingapp.ui.objective

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Green
import androidx.compose.ui.graphics.Color.Companion.Magenta
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.Yellow
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scoutingapp.InfoBar
import com.example.scoutingapp.R
import com.example.scoutingapp.data.ObjectiveCollectionData
import com.example.scoutingapp.ui.components.NextScreenButton
import com.example.scoutingapp.ui.theme.DarkOrange
import com.example.scoutingapp.ui.theme.Grey
import com.example.scoutingapp.ui.theme.LightOrange
import com.example.scoutingapp.ui.theme.ScoutingAppTheme
import kotlinx.coroutines.delay
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scoutingapp.ui.objective.ObjectiveViewModel.*
import com.example.scoutingapp.ui.objective.ObjectiveViewModel.EditAction.*

/**
 *
 */
@Composable
fun ObjectiveScoutScreen(
    viewModel : ObjectiveViewModel = viewModel(),
    nextScreen: () -> Unit,
    modifier: Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val Shooting: List<Pair<String, () -> Unit>> = listOf(
        stringResource(R.string.shoot_x1) to { viewModel.run(onShoot(1)) },
        stringResource(R.string.shoot_x3) to { viewModel.run(onShoot(3)) },
        stringResource(R.string.shoot_x9) to { viewModel.run(onShoot(9)) }
    )

    val Passing: List<Pair<String, () -> Unit>> = listOf(
        stringResource(R.string.pass_x1) to { viewModel.run(onPass(1)) },
        stringResource(R.string.pass_x3) to { viewModel.run(onPass(3)) },
        stringResource(R.string.pass_x9) to { viewModel.run(onPass(9)) }
    )

    val Hanging: List<Pair<String, () -> Unit>> = listOf(
        stringResource(R.string.hang_l1) to { viewModel.run(onHang(1)) },
        stringResource(R.string.hang_l2) to { viewModel.run(onHang(2)) },
        stringResource(R.string.hang_l3) to { viewModel.run(onHang(3)) },
        stringResource(R.string.no_hang) to { viewModel.run(onHang(0)) }
    )

    Column (
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Row (
            modifier = Modifier.fillMaxWidth()
        ){
            Column(modifier = Modifier.weight(0.5f)){
                StatText ("Shot Balls: ${state.shotBalls}")
                StatText ("Passed Balls: ${state.passedBalls}")
                StatText ("Minor Pens: ${state.minorPens}")
            }
            Column(modifier = Modifier.weight(0.5f)){
                StatText ("Hang: L${state.endHang}")
                StatText ("Autohang: ${state.autoHang}")
                StatText ("Major Pens: ${state.majorPens}")
            }
        }
        Box(
            modifier = Modifier
                .background(Color.LightGray)
        ){
            Image(
                painter = painterResource(R.drawable.gamefield),
                contentDescription = stringResource(R.string.game_field),
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth()
    //                Modifier.fillMaxWidth().padding(top = 0.dp, bottom = 0.dp)
            )
            var loopOffset : Dp = 0.dp;
            Shooting.forEach { (labelText, onButtonPressed) ->
                ScoutButton(
                    width = 120.dp,
                    height = 130.dp,
                    color = Grey,
                    onClick = onButtonPressed,
                    labelText = labelText,
                    modifier = Modifier.absoluteOffset(60.dp, loopOffset)
                )
                loopOffset += 140.dp
            }

            loopOffset = 0.dp;
            Passing.forEach { (labelText, onButtonPressed) ->
                ScoutButton(
                    width = 105.dp,
                    height = 130.dp,
                    color = Grey,
                    onClick = onButtonPressed,
                    labelText = labelText,
                    modifier = Modifier.absoluteOffset(250.dp, loopOffset)
                )
                loopOffset += 140.dp
            }

            loopOffset = 0.dp;
            Hanging.forEach { (labelText, onButtonPressed) ->
                ScoutButton(
                    width = 50.dp,
                    height = 70.dp,
                    color = Grey,
                    onClick = onButtonPressed,
                    labelText = labelText,
                    modifier = Modifier.absoluteOffset(0.dp, loopOffset)
                )
                loopOffset += 85.dp
            }

            ScoutButton(
                width = 50.dp,
                height = 70.dp,
                color = if (state.autoHang) Green else Red,
                onClick = { viewModel.run(onAutohang) },
                labelText = stringResource(R.string.autohang),
                modifier = Modifier.absoluteOffset(0.dp, loopOffset)
            )
        }

        Spacer(Modifier.width(5.dp))

        Row(modifier = Modifier.fillMaxWidth()){
            ScoutButton(
                height = 70.dp,
                color = Magenta,
                onClick = { viewModel.undo() },
                labelText = stringResource(R.string.undo),
                modifier = Modifier.weight(0.5f)
            )
            Spacer(Modifier.width(5.dp))
            ScoutButton(
                height = 70.dp,
                color = Yellow,
                onClick = { viewModel.redo() },
                labelText = stringResource(R.string.redo),
                modifier = Modifier.weight(0.5f)
            )
        }

        Spacer(Modifier.width(5.dp))

        Row(modifier = Modifier.fillMaxWidth()){
            TimerWidget(
                isRunning = state.isIncapacitated,
//                onTick = {elapsed -> },
                content = {
                    formattedTime, elapsed ->
                    ScoutButton(
                        height = 70.dp,
                        color = if (state.isIncapacitated) Red else Black,
                        onClick = { viewModel.run(onIncapacitated(elapsed)) },
                        labelText = "Incapacitated \n $formattedTime",
                        modifier = Modifier.weight(0.3f)
                    )
                }
            )

            Spacer(Modifier.width(5.dp))
            ScoutButton(
                height = 70.dp,
                color = LightOrange,
                onClick = { viewModel.run(onPenalty(1, 0)) },
                labelText = stringResource(R.string.minor_pen),
                modifier = Modifier.weight(0.3f)
            )
            Spacer(Modifier.width(5.dp))
            ScoutButton(
                height = 70.dp,
                color = DarkOrange,
                onClick = { viewModel.run(onPenalty(0, 1)) },
                labelText = stringResource(R.string.major_pen),
                modifier = Modifier.weight(0.3f)
            )
        }
        NextScreenButton(nextScreen = nextScreen)
    }
}

@Composable
fun ScoutButton (
    width : Dp = 0.dp,
    height : Dp = 0.dp,
    color : Color,
    labelText : String,
    onClick : () -> Unit,
    modifier: Modifier = Modifier
){
    TextButton(
        onClick = onClick,
        modifier = modifier
            .width(width)
            .height(height),
        colors = buttonColors(containerColor = color.copy(alpha = 0.5f)),
        shape = RectangleShape,
        contentPadding = PaddingValues(all = 3.dp)
    ) {
        Text(labelText)
    }
}

@Composable
fun StatText(labelText : String){
    Text (
        text = labelText,
        fontSize = 24.sp
    )
}

fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val seconds = seconds % 60
    return String.format("%02d:%02d", minutes, seconds)
}

/**
 * Painful coroutine thingy that counts the time
 */
@Composable
fun TimerWidget(
    isRunning: Boolean = false,
    onTick: (Float) -> Unit = {},
    content: @Composable (String, Float) -> Unit
) {
    var elapsedTime by remember { mutableStateOf(0) }
    val isRunningState by rememberUpdatedState(isRunning)  // stays current inside coroutine
    var formattedTime by remember { mutableStateOf(formatTime(elapsedTime)) }

    LaunchedEffect(Unit) {
        val startTime = System.currentTimeMillis()
        var elapsed = 0f
        while (true) {
            if (isRunningState) {
                val elapsedTime = System.currentTimeMillis() - startTime - elapsed
                formattedTime = formatTime(elapsedTime.toInt() / 1000)
                onTick((elapsedTime / 1000))
            } else {
                elapsed += 1000
            }
            delay(1000)
        }
    }
    content(formattedTime, (elapsedTime / 1000).toFloat())
}

@Preview
@Composable
fun ObjectiveScoutScreenPreview() {
    ScoutingAppTheme {
        InfoBar()
        ObjectiveScoutScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    dimensionResource(R.dimen.padding_medium)
                ),
            nextScreen = {}
        )
    }
}