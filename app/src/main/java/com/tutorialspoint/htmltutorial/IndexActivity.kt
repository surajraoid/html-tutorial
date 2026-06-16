package com.tutorialspoint.htmltutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.tutorialspoint.htmltutorial.ui.theme.HtmlTutorialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.Role.Companion.Checkbox
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tutorialspoint.htmltutorial.topic.Topic

class IndexActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HtmlTutorialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
//                    IndexPage()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IndexPage(navController: NavHostController) {
    Column (
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.largeTopAppBarColors(containerColor = colorResource(id = R.color.theme_color), titleContentColor = Color.White),
            title = {
                Row {
                    TextButton(onClick = { navController.navigate("A") }) {
                        Image(
                            painter = painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                            contentDescription = "Back Button"
                        )
                    }
                    val textColor = Color.Unspecified.takeOrElse {
                        LocalTextStyle.current.color.takeOrElse {
                            LocalContentColor.current
                        }
                    }
                    val mergedStyle = LocalTextStyle.current.merge(
                        TextStyle(
                            color = textColor
                        )
                    )
                    BasicText(
                        "Contents",
                        modifier = Modifier.padding(top = 10.dp),
                        style = mergedStyle,
                        onTextLayout = {},
                    )
                }
            }
        )
    }
    HTMLTutorialTopics(navController);
}

@Composable
fun HTMLTutorialTopics(navController: NavHostController,viewModel: HomeTopicViewModel = viewModel()
){
    val _topic by viewModel.todos.collectAsState()
    LazyColumn (
        modifier = Modifier
            .padding(top = 70.dp)
    ) {
//        itemsIndexed() {index, item ->
//            Text(
//                text = item.topicName+"dkdkdkd",
//                modifier = Modifier.fillMaxWidth(),
//                textAlign = TextAlign.Left,
//                color = colorResource(R.color.theme_color)
//            )
//        }
        itemsIndexed(_topic) { index, item ->

            if(index % 4 == 0 && index != 0){
                AdmobBanner(modifier = Modifier.fillMaxWidth())
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                TextButton(onClick = { navController.navigate("section/$index") },
                    modifier = Modifier.fillMaxWidth()
                        .wrapContentWidth()
                        .border(BorderStroke(0.2.dp, colorResource(R.color.theme_color)))
                    ) {
                    Checkbox(
                        checked = item.isChecked,
                        colors = CheckboxDefaults.colors(colorResource(R.color.theme_color)),
                        onCheckedChange = { isChecked ->
                            viewModel.updateTopic(item.uid, isChecked)
                        }
                    );

                    Text(
                        text = item.topicName,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Left,
                        color = colorResource(R.color.theme_color)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HtmlTutorialTheme {
        IndexPage(rememberNavController())
    }
}
