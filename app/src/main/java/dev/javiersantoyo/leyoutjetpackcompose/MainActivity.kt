package dev.javiersantoyo.leyoutjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.javiersantoyo.leyoutjetpackcompose.layouts.SaludoColumn
import dev.javiersantoyo.leyoutjetpackcompose.layouts.SaludoRow
import dev.javiersantoyo.leyoutjetpackcompose.layouts.ScaffoldLayout
import dev.javiersantoyo.leyoutjetpackcompose.layouts.boxLayout

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // SaludoColumn()
            // SaludoRow()
            // boxLayout()
            ScaffoldLayout()
        }
    }
}

