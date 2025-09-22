package com.example.rowcolumnlist

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rowcolumnlist.ui.theme.RowColumnListTheme
import kotlin.math.roundToInt
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RowColumnListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Oszlop(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Oszlop(modifier: Modifier = Modifier) {
    var red by remember { mutableIntStateOf(0) };
    var green by remember { mutableIntStateOf(0) };
    var blue by remember { mutableIntStateOf(0) };
    var osszeg by remember { mutableIntStateOf(0) }
    Column(
        modifier = modifier.background(Color(red, green, blue)).fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(color =
            when{
                osszeg < 386 -> Color.White
                osszeg > 386 -> Color.Black
                else -> Color.Black
            },
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = modifier.padding(25.dp),
            text = "RGB \nslider \n + \ngenerátor!")
        Text(color =
            when{
                osszeg < 386 -> Color.White
                osszeg > 386 -> Color.Black
                else -> Color.Black
            },
            text = "Piros (Red)")
        Slider(
            value = red.toFloat(),
            onValueChange = { red = it.toInt() },
            valueRange = 0f..255f,
        )
        Text(color =
            when{
                osszeg < 382 -> Color.White
                osszeg > 382 -> Color.Black
                else -> Color.Black
            },
            text = "Zöld (Green)")
        Slider(
            value = green.toFloat(),
            onValueChange = { green = it.toInt() },
            valueRange = 0f..255f,

        )
        Text(color =
            when{
                osszeg < 386 -> Color.White
                osszeg > 386 -> Color.Black
                else -> Color.Black
            },
            text = "Kék (Blue)")
        Slider(
            value = blue.toFloat(),
            onValueChange = { blue = it.toInt() },
            valueRange = 0f..255f,
        )
        Text(
            color =
            when{
                osszeg < 386 -> Color.White
                osszeg > 386 -> Color.Black
                else -> Color.Black
            },
            fontSize = 25.sp,
            text = "($red, $green, $blue)",
        )
        Spacer(Modifier.height(height = 16.dp))
        Button(
            onClick = {
                red = Random.nextInt(255)
                green = Random.nextInt(255)
                blue = Random.nextInt(255)
            }
        ) {
            Text(text = "Random szín generálás")
            osszeg = red+green+blue

        }
    }
}
