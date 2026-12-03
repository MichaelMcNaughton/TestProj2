package com.example.myapplication

import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.background

import androidx.compose.foundation.*
import androidx.compose.ui.*

//Allows MainActivity.java to display the ButtonMasher screen.
fun displayButtonMasher(activity: MainActivity){
    activity.setContent {
        ButtonMasher(activity)
    }
}

@Composable
fun DeltaruneButton(
    number: String,
    onClick: () -> Unit
){
    ElevatedButton(
        onClick = onClick,
        modifier = Modifier
            .width(110.dp)
            .height(55.dp),
        shape = RectangleShape,
        border = BorderStroke(3.dp, Color(0xFFFF9900)),
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = Color.Black,
            contentColor = Color(0xFFFF9900)
        ),
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ){
        Text(
            text = number,
            fontFamily = bigShotText,
            fontSize = 18.sp
        )
    }
}
@Composable
fun ButtonMasher(activity: MainActivity){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "Button Masher",
            fontFamily = bigShotText,
            fontSize = 32.sp,
            textAlign = TextAlign.Center,
            color = Color.White
        )

        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth()
                .padding(bottom = 60.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            DeltaruneButton("Back", onClick = {activity.showGreeting()})
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 60.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){
            DeltaruneButton("Sip", onClick = { })

            DeltaruneButton("Laugh", onClick = { })

            DeltaruneButton("Spin", onClick = { })
        }
    }
}