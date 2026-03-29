package com.boussalh.todolist.Activities.SignIn

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material3.TextButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.boussalh.todolist.Activities.SplashScreen.StartButton
import com.boussalh.todolist.R

enum class AuthMode { SignIn, SignUp }

@Composable
fun SignIn(
    mode: AuthMode = AuthMode.SignIn,
    sign: (String, String) -> Unit = { _, _ -> },
    onForgotPassword: () -> Unit = {},
    onSwitch: () -> Unit = {},
) {
    val isSignUp = mode == AuthMode.SignUp

    val mainTitle = if (isSignUp) "Create Account" else "Welcome back"
    val titleText = if (isSignUp) "Sign Up" else "Login"
    val primaryText = if (isSignUp) "Sign Up" else "Login"
    val bottomPrompt = if (isSignUp) "I already user" else "Don't have an account?"
    val bottomLink = if (isSignUp) "Sign up" else "Sign in"
    Column(
        modifier = Modifier
            .systemBarsPadding()
            .fillMaxSize()
            .background(colorResource(R.color.white))
            .padding(vertical = 10.dp, horizontal = 15.dp)
    ) {
        Spacer(Modifier.height(10.dp))
        Text(
            text = mainTitle,
            fontSize = 28.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .height(35.dp)
                .width(202.dp),
        )
        Spacer(Modifier.height(46.dp))
        Text(
            text = titleText,
            modifier = Modifier
                .height(30.dp)
                .padding(start = 19.dp)
                .width(94.dp),
            fontSize = 25.sp,
            color = colorResource(R.color.blue),
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(25.dp))

        if (isSignUp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(15.dp)
                    .padding(horizontal = 19.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.name_pic),
                    contentDescription = null,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    "Your Username",
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                )
            }
            Spacer(Modifier.height(7.dp))
            var username by rememberSaveable { mutableStateOf("") }
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 19.dp),
                value = username,
                onValueChange = { username = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            Spacer(Modifier.height(26.dp))
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(15.dp)
                .padding(horizontal = 19.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.email_pic),
                contentDescription = null,
                modifier = Modifier.size(15.dp)
            )
            Text(
                "Your email",
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
            )
        }
        Spacer(Modifier.height(7.dp))
        var email by rememberSaveable { mutableStateOf("") }
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 19.dp),
            value = email,
            onValueChange = { email = it },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(Modifier.height(26.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(15.dp)
                .padding(horizontal = 19.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.email_pic),
                contentDescription = null,
                modifier = Modifier.size(15.dp)
            )
            Text(
                "Your password",
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
            )
        }
        Spacer(Modifier.height(7.dp))
        var password by rememberSaveable { mutableStateOf("") }
        var passwordVisible by rememberSaveable { mutableStateOf(false) }
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 19.dp),
            value = password,
            onValueChange = { password = it },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                val desrp = if (passwordVisible) "Hide" else "Show"
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, desrp)
                }
            }
        )
        Spacer(Modifier.height(25.dp))

        if (!isSignUp) {
            TextButton(
                onClick = {
                    onForgotPassword
                },
                modifier = Modifier.align(Alignment.CenterHorizontally),

                ) {
                Text(
                    text = "Forgot Password?",
                    fontSize = 12.sp,
                    color = colorResource(R.color.blue),
                )
            }
        }
        Spacer(Modifier.height(20.dp))

        StartButton(onClick = { sign(email, password) }, primaryText, 2)
        Spacer(Modifier.height(0.dp))

        val annotated = buildAnnotatedString {
            withStyle(SpanStyle(color = colorResource(R.color.black))) {
                append(text = bottomPrompt)
            }
            withStyle(SpanStyle(color = colorResource(R.color.blue))) {
                append(bottomLink)
            }
        }

        Box(
            modifier = Modifier
                .navigationBarsPadding()
                .align(Alignment.End)
        ) {
            TextButton(
                onClick = onSwitch,
            ) {
                Text(text = annotated)
            }
        }
        Spacer(Modifier.height(85.dp))

        Text(
            "OR", fontSize = 20.sp, modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(8.dp))
        Divider()

        Spacer(Modifier.height(22.dp))

        Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
            IconButton(
                onClick = {}
            ) {
                Image(
                    painter = painterResource(R.drawable.fcb_ic),
                    contentDescription = null
                )
            }
            Spacer(Modifier.width(15.dp))
            IconButton(
                onClick = {}
            ) {
                Image(
                    painter = painterResource(R.drawable.ingrm_ic),
                    contentDescription = null
                )
            }
            Spacer(Modifier.width(15.dp))
            IconButton(
                onClick = {}
            ) {
                Image(
                    painter = painterResource(R.drawable.twttr_ic),
                    contentDescription = null
                )
            }

        }

    }
}

@Composable
@Preview
fun signInPreview() {
    SignIn(onSwitch = {})
}