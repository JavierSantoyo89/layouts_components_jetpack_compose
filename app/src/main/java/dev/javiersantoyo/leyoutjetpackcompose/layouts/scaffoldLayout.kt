package dev.javiersantoyo.leyoutjetpackcompose.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldLayout() {

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Gray
                ),
                title = {
                    Text(text = "Scaffold Layout")
                })
        },
        floatingActionButton = {


            FloatingActionButton(
                containerColor = Color.Black, onClick = { /*TODO*/ }) {
                Text(
                    text = "X",
                    fontSize = 24.sp,
                    color = Color.White
                )
            }
        }
    ) { paddingValues ->
        Box(
            //contentAlignment = Alignment.BottomEnd,
            modifier = Modifier
                .padding(paddingValues)
                .background(color = Color.Gray)
                .fillMaxSize()
        ) {
            Column() {
                ItemRow(name = "Javier Santoyo", phoneNumer = "12365479")
                ItemRow(name = "Tabatha Moreno", phoneNumer = "12365479")
                ItemRow(name = "Alma Alba", phoneNumer = "12365479")
                ItemRow(name = "Andrea Abrego", phoneNumer = "12365479")
            }
        }

    }
}