package com.boussalh.todolist.Activities.SplashScreen

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.boussalh.todolist.R




@Composable
fun SplashScreen(onStartClick: () -> Unit = {}) {
    ConstraintLayout(modifier = Modifier.fillMaxSize().background(Color.White)) {
        val (pic, mainTxt, subTxt, btn) = createRefs()

        Image(
            painter = painterResource(R.drawable.onboarding),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(pic) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .padding(top = 114.dp)
        )

        val styledTxt = buildAnnotatedString {
            append("Simplify, Organize, and\n Conquer")
            withStyle(style = SpanStyle(color = colorResource(R.color.blue))) {
                append(" Your Day")
            }
        }

        Text(
            text = styledTxt,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .constrainAs(mainTxt) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(pic.bottom)
                }
                .padding(top = 83.dp)
        )
        Text(
            text = "Take control of your tasks and\n achieve your goals.",
            fontSize = 18.sp,
            modifier = Modifier
                .constrainAs(subTxt) {
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    top.linkTo(mainTxt.bottom)
                }
                .padding(top = 14.dp),
            textAlign = TextAlign.Center
        )

        Box(
            modifier = Modifier
                .padding(top = 69.dp)
                .constrainAs(btn) {
                    top.linkTo(subTxt.bottom)
                }) {
            StartButton(onClick = onStartClick,"Lets Start",32)
        }

    }
}

@Preview
@Composable
fun SplashScreenPreview() {
    SplashScreen()
}
