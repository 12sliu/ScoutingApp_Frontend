package com.example.scoutingapp.ui.misc_screens//package com.example.scoutingapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.scoutingapp.R
import com.example.scoutingapp.data.MatchContextData
import com.example.scoutingapp.ui.components.NextScreenButton
import com.example.scoutingapp.ui.theme.ScoutingAppTheme
import com.github.sumimakito.awesomeqr.AwesomeQrRenderer
import com.github.sumimakito.awesomeqr.option.RenderOption

@Composable
fun GenerateQRScreen(
    qrString : String,
    matchContext : MatchContextData,
    nextScreen : () -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(id = R.dimen.padding_medium)
        )
    ) {
//        Text(
//            text = "Match: ${matchContext.matchNumber}"
//        )
//        Text(
//            text = "Scout: ${matchContext.scoutName}"
//        )
        DisplayQR(qrString)
        NextScreenButton(
            nextScreen = nextScreen,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun DisplayQR(qrString : String){
    val renderOption = RenderOption()
    //Have a mutable state to remember the bitmap that is created with AwesomeQrRenderer
    var mutableState: ImageBitmap? by remember { mutableStateOf(null) }
    //Customizing the QR
    renderOption.content = qrString
    renderOption.size = 1060 // fills the width of screen
    renderOption.borderWidth = 20
    renderOption.clearBorder = false
    renderOption.patternScale = 1F
    val color = com.github.sumimakito.awesomeqr.option.color.Color()
    color.light = 0xFFFFFFFF.toInt() //For blank spaces
    color.dark = 0xFF000000.toInt() //For non-blank spaces
    color.background = 0xFFFFFFFF.toInt()
    renderOption.color = color
    // Render the QR as a side effect of composable
    LaunchedEffect(true) {
        AwesomeQrRenderer.renderAsync(renderOption, { result ->
            if (result.bitmap != null) {
                mutableState = result.bitmap!!.asImageBitmap()
            }
        }, { exception ->
            exception.printStackTrace()
            //The callback function will print the error
        })
    }
    //Create the image composable if the mutable state isn't null
    mutableState?.let { Image(it, "") }
}

@Preview
@Composable
fun QRScreenPreview() {
    ScoutingAppTheme {
        GenerateQRScreen(
            qrString = "",
            matchContext = MatchContextData(
                0,
                ""
            ),
            nextScreen = {},
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    dimensionResource(R.dimen.padding_medium)
                )
        )
    }
}