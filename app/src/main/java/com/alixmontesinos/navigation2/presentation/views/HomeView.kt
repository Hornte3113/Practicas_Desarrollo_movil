package com.alixmontesinos.navigation2.presentation.views


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.alixmontesinos.navigation2.presentation.components.*
/***
 * Project: CuartoA2
 * Package: com.danielflores.cuartoa2.presentation.views
 * Created by Kevin Daniel Flores Nataren
 * File created at 10/October/2025 at 14:24
 * All rights reserved 2025.
 **/

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController){
    Scaffold(

        topBar = {
            TopAppBar(
                title = {Text("Actividad navigation compose")}
            )
        },
        floatingActionButton = {
            CustomFloatingActionButton()
        }
    ) {
        Content(it, navController)
    }
}

@Composable
fun Content(innerPaddingValues: PaddingValues, navController: NavController){
    Column(
        modifier = Modifier
            .padding(innerPaddingValues),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NormalButton("Haru", onClick = {
            navController.navigate("Details")
        })
        NormalButton("Alix", onClick =  {
            navController.navigate("Details2")
        })
        NormalButton("Nafita", onClick = {
            navController.navigate("Details3")
        })
        CustomOutlinedButton()
        CustomIconButton()
    }
}