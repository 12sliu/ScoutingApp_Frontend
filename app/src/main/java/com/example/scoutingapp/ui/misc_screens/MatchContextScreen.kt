package com.example.scoutingapp.ui.misc_screens

import androidx.compose.runtime.Composable

@Composable
fun MatchContextScreen(){
    println(2)
}

// notes for the future
// so it should be choose collection mode -> matchcontext -> collection
// matchcontext should be in both nested graphs and share its respective viewmodel
// that means the viewmodel interface needs to have matchcontextdata
// otherwise everything is reusable