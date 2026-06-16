package com.tutorialspoint.htmltutorial

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import java.util.Base64

@Composable
fun HomePage(navController: NavHostController,
             topicViewModel: HomeTopicViewModel = viewModel()
){
    val _topic by topicViewModel.todos.collectAsState()
    Surface (modifier = Modifier
        .fillMaxWidth()
        .fillMaxHeight()
        .background(Color.White)) {

        Box(modifier = Modifier.fillMaxSize()){
            Image(
                painter = painterResource(id = R.drawable.background),
                modifier =  Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop,
                contentDescription = "Background"
            )
            ElevatedCard(
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                modifier = Modifier
                    .padding(20.dp)
                    .padding(top = 120.dp)
                    .fillMaxWidth()
                    .height(300.dp)

            ) {
                Column (
                    modifier = Modifier.fillMaxSize()
                ){
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .padding(20.dp)
                    ) {
                        var completed by remember {
                            mutableStateOf(0)
                        }
                        Column (
                            modifier = Modifier.width(150.dp)
                        ){
                            val textColor = colorResource(R.color.theme_color)
                                .takeOrElse {
                                LocalTextStyle.current.color.takeOrElse {
                                    LocalContentColor.current
                                }
                            }
                            // NOTE(text-perf-review): It might be worthwhile writing a bespoke merge implementation that
                            // will avoid reallocating if all of the options here are the defaults
                            val mergedStyle = LocalTextStyle.current.merge(
                                TextStyle(
                                    color = textColor,
                                    fontSize = 27.sp
                                )
                            )
                            BasicText(
                                text = "Completed",
                                style = mergedStyle,
                                onTextLayout = {},
                            )
                            val totalCourse = 16;

                            completed = _topic.filter { d -> d.isChecked }.size;

                            val remaining = totalCourse - completed;
                            Text(
                                text = "$completed Sessions Completed",
                                fontSize = 10.sp,
                                color = colorResource(R.color.theme_color)
                            )
                            Text(
                                text = "Remaining",
                                fontSize = 27.sp,
                                modifier = Modifier.padding(top = 50.dp),
                                color = colorResource(R.color.theme_color)
                            )
                            Text(
                                text = "$remaining Sessions are remaining",
                                fontSize = 10.sp,
                                color = colorResource(R.color.theme_color)
                            )
                        }
                        Box (
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ){
                            var completePercent = (completed) / 16f;

                            CircleProgressBar(percentage = completePercent, number = 100)
                        }
                    }
                    Box (
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ){
                        Button(
                            onClick = {
                                navController.navigate("B");
                                      },
                            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.theme_color))
                        ) {
                            Text("Learn HTML !!!", modifier = Modifier.padding(start = 30.dp, end = 30.dp))
                        }
                    }
                }
            }


            Text(
                text = "Contents",
                color = colorResource(id = R.color.theme_color),
                modifier = Modifier
                    .padding(15.dp)
                    .padding(top = 460.dp, start = 10.dp),
                fontSize = 20.sp
            )
            Divider(
                color = colorResource(id = R.color.theme_color),
                thickness = 2.dp,
                modifier = Modifier
                    .padding(15.dp)
                    .padding(top = 474.dp, start = 94.dp, end = 20.dp)
            )
            Row (
                modifier = Modifier
                    .padding(15.dp)
                    .padding(top = 490.dp)
            ){
                Button(
                    modifier = Modifier.padding(start = 10.dp),
                    onClick = { navController.navigate("B") },
                    colors = ButtonDefaults.buttonColors(
                        colorResource(id = R.color.theme_color),
                    )
                ) {
                    Text("All Sessions")
                }
                var data = "<div></div>";
                Button(
                    modifier = Modifier
                        .width(140.dp)
                        .padding(start = 10.dp),
                    onClick = {
                        var data = Base64.getUrlEncoder().encodeToString(" ".toByteArray())
                        navController.navigate("c/$data") },
                    colors = ButtonDefaults.buttonColors(colorResource(id = R.color.theme_color))
                ) {
                    Text("Editer")
                }
            }
            Row (
                modifier = Modifier
                    .padding(15.dp)
                    .padding(top = 540.dp)
            ){
                AdmobBanner(modifier = Modifier.fillMaxWidth())
            }

        }
    }
}

@Composable
fun AdmobBanner(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            AdView(context).apply {
                setAdSize(AdSize.FULL_BANNER)
//                sample ... adUnitId = "ca-app-pub-3940256099942544/9214589741"
//                adUnitId = "ca-app-pub-5543018325396755/5971918267"
                adUnitId = "ca-app-pub-5543018325396755/2432197961"
                loadAd(AdRequest.Builder().build())
            }
        }
    )
}

@Composable
fun CircleProgressBar (
    percentage: Float,
    number: Int,
    fontSize: TextUnit = 28.sp,
    radius: Dp = 50.dp,
    color: Color = colorResource(id = R.color.theme_color),
    strokeWidth: Dp = 8.dp,
    animDuration: Int = 1000,
    animDelay: Int = 0
){

    var animationPlayed by remember {
        mutableStateOf(false)
    }
    var curPercentage  = animateFloatAsState(
        targetValue = if(animationPlayed) percentage else 0f,
        animationSpec = tween(
            durationMillis = animDuration,
            delayMillis = animDelay
        ),
        label = ""
    )
    LaunchedEffect(key1 = true){
        animationPlayed = true
    }
    Box(
        modifier = Modifier.size(radius * 2f),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(radius * 2f)) {
            drawArc(
                color = color,
                -90f,
                360 * curPercentage.value,
                useCenter = false,
                style = Stroke(strokeWidth.toPx(), cap = StrokeCap.Round)
            )
        }
        val textColor = colorResource(id = R.color.theme_color).takeOrElse {
            LocalTextStyle.current.color.takeOrElse {
                LocalContentColor.current
            }
        }
        // NOTE(text-perf-review): It might be worthwhile writing a bespoke merge implementation that
        // will avoid reallocating if all of the options here are the defaults
        val mergedStyle = LocalTextStyle.current.merge(
            TextStyle(
                color = textColor,
                fontSize = fontSize,
                fontWeight = FontWeight.Bold
            )
        )
        BasicText(
            text = (curPercentage.value * number).toInt().toString()+"%",
            style = mergedStyle,
            onTextLayout = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewHomePage() {
    HomePage(rememberNavController())
}