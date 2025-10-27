package com.example.my_application

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource


@Composable
fun my_main(){
    Box(){
        Column {
            Text(
                text = "My name is Fernando"
            )
            Image(
                painter = painterResource(id= R.drawable.ic_launcher_background),
                contentDescription = "image person"
            )
            Text(
                text = "I am PRofessional in android"
            )
        }
        Box(){
            footerbar()
        }
    }
}
@Composable
fun footerbar(){
    Row(){
        items()
        items()
        items()

    }
}
@Composable
fun items(){
    Box(){

    }
}

