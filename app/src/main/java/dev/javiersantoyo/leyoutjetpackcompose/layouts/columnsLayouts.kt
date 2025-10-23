package dev.javiersantoyo.leyoutjetpackcompose.layouts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SaludoColumn() {
//    Column (modifier = Modifier.padding(vertical = 24.dp, horizontal = 8.dp)){
    // use safeDrawingPadding when needs see notifications.
    // Column (modifier = Modifier.safeDrawingPadding()){
    Column(
        modifier = Modifier.padding(vertical = 36.dp, horizontal = 8.dp )
            .fillMaxWidth()
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Text(
            text = "Hola",
        )
        Text(
            text = "que onda",
        )
    }

}