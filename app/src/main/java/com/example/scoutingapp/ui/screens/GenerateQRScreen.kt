package com.example.scoutingapp.ui.screens//package com.example.scoutingapp.ui.screens
//
//import android.util.Base64
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.size
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.graphics.ImageBitmap
//import androidx.compose.ui.graphics.asImageBitmap
//import java.io.ByteArrayOutputStream
//import java.util.zip.GZIPOutputStream
//
//class GenerateQRScreen {
//
//    // Generate and display QR.
//    @Composable
//    fun DisplayQR(contents: String) {
//        val renderOption = RenderOption()
//        //Have a mutable state to remember the bitmap that is created with AwesomeQrRenderer
//        var mutableState: ImageBitmap? by remember { mutableStateOf(null) }
//        //Customizing the QR
//        renderOption.content = contents
//        renderOption.size = 800
//        renderOption.borderWidth = 20
//        renderOption.clearBorder = false
//        renderOption.patternScale = 1F
//        val color = com.github.sumimakito.awesomeqr.option.color.Color()
//        color.light = 0xFFFFFFFF.toInt() //For blank spaces
//        color.dark = 0xFF000000.toInt() //For non-blank spaces
//        color.background = 0xFFFFFFFF.toInt()
//        renderOption.color = color
//        // Render the QR
//        LaunchedEffect(true) {
//            AwesomeQrRenderer.renderAsync(renderOption, { result ->
//                if (result.bitmap != null) {
//                    mutableState = result.bitmap!!.asImageBitmap()
//                }
//            }, { exception ->
//                exception.printStackTrace()
//                //The callback function will print the error
//            })
//        }
//        //Create the image composable if the mutable state isn't null
//        mutableState?.let { Image(it, "") }
//
//    }
//
//    fun compress(text: String): String {
//        val byteStream = ByteArrayOutputStream()
//        // use guarantees that gzip closes and flushes last bits when done
//        GZIPOutputStream(byteStream).use { it.write(text.toByteArray()) }
//        // converts raw bytes into a printable string
//        return Base64.encodeToString(byteStream.toByteArray(), Base64.NO_WRAP)
//    }
//}