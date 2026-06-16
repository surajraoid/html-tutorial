package com.tutorialspoint.htmltutorial

import android.util.Log
import android.view.ViewGroup
import android.webkit.WebView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import java.util.Base64

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewScreen(codeSnnipet: String, navController: NavHostController) {
    var htmlContent by remember {
        mutableStateOf(
            try {
                String(Base64.getUrlDecoder().decode(codeSnnipet))
            } catch (e: Exception) {
                ""
            }
        )
    }
    val configuration = LocalConfiguration.current

    val screenHeight = configuration.screenHeightDp.dp
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(screenHeight / 2)
                .padding(3.dp)
        ) {

            var checked by remember { mutableStateOf(true) }

            AssistChip(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colorResource(id = R.color.theme_color)),
                onClick = { Log.d("Assist chip", "hello world") },
                label = {
                },
                leadingIcon = {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Image(
                            painter = painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                            contentDescription = "Back Button"
                        )
                    }
                    BasicText(
                        text = "Code",
                        style = TextStyle(
                            fontSize = 20.sp,
                            color = Color.White
                        ),
                    )
                }
            )
            if (checked) {
                TextField(
                    modifier = Modifier
                        .fillMaxSize(),
                    value = htmlContent,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Blue,
                        unfocusedTextColor = Color.Blue
                    ),
                    onValueChange = {
                        htmlContent = it
                    })
            } else {
                TextField(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    value = htmlContent,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Black,
                        unfocusedContainerColor = Color.Black,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    onValueChange = {
                        htmlContent = it
                    })
            }

        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(screenHeight / 2)
                .padding(3.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colorResource(id = R.color.theme_color))
            ) {
                Text(
                    modifier = Modifier
                        .padding(8.dp),
                    text = "Program Output",
                    style = TextStyle(
                        fontSize = 20.sp,
                        color = Color.White
                    ),
                )
            }


            AndroidView(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(screenHeight / 2),
                factory = {
                    WebView(it).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                    }
                }, update = {
                    it.loadDataWithBaseURL(null, htmlContent, "text/html", "utf-8", null)
                })
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewWebViewScreen() {
//   DescriptionPage("3", rememberNavController())
    WebViewScreen("", rememberNavController())
}
