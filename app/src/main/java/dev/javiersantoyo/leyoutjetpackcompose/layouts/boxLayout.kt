package dev.javiersantoyo.leyoutjetpackcompose.layouts

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp

@Composable
fun boxLayout() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
    ) {
        Box(
            contentAlignment = Alignment.TopEnd,
            modifier = Modifier
                .padding(vertical = 36.dp, horizontal = 24.dp)
                //.background(color = Color.Red)
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = Color.Gray)
            ) {}
        }

        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .padding(vertical = 36.dp, horizontal = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = Color.Cyan)
            ) {}
        }

        Box(

            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(vertical = 36.dp, horizontal = 24.dp),
            contentAlignment = Alignment.Center

        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = Color.Red)
            ) {}
        }

        Box(

            modifier = Modifier
                .align(Alignment.Center)
                .padding(vertical = 36.dp, horizontal = 24.dp),
            contentAlignment = Alignment.Center

        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = Color.Black)
            ) {}
        }

        Box(

            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(vertical = 36.dp, horizontal = 24.dp),
            contentAlignment = Alignment.Center

        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(color = Color.Yellow)
            ) {}
        }
    }
}

/*
        Box(
            contentAlignment = Alignment.BottomEnd,
            modifier = Modifier.padding(vertical = 36.dp, horizontal = 24.dp)
                .background(color = Color.Red)

                .fillMaxSize()
        ) {

            Text(
                text = "Hola",
            )
            Text(
                text = "que onda",
            )
            Box(
                modifier = Modifier.size(100.dp)
                    .background(color = Color.Gray)
            ) {
                Text(
                    text = "Hola",
                )
                Text(
                    text = "que pedo?",
                )


            }
        }
    }
}*/