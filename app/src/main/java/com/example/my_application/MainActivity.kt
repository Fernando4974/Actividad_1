package com.example.my_application

import android.R
import android.R.color.black
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.my_application.ui.theme.My_ApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            My_ApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )

                }
                Home()

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    My_ApplicationTheme {
//        Greeting("Android")
//    }
//}

@Composable
fun Home(){
    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly
        )
         {
             Row( modifier = Modifier.fillMaxWidth().height(20.dp).background(Color.Green) ){}
             Row( modifier = Modifier.fillMaxWidth().height(50.dp).background(Color.Gray),
                 horizontalArrangement = Arrangement.SpaceEvenly,
                 ){

                 Column() {
                     Text(text = "1",modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                     Text(text = "4", modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                 }
                 Column() {
                     Text(text = "2", modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                     Text(text = "5", modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                 }
                 Column() {
                     Text(text = "3", modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                     Text(text = "6", modifier = Modifier.border(2.dp, Color.Black).padding(4.dp))
                 }
             }
             Row( modifier = Modifier.fillMaxWidth().height(20.dp).background(Color.Red)){}
         }

    }

}

@Preview(showBackground=true, showSystemUi = true)
@Composable
fun preview(){
    Home()
}