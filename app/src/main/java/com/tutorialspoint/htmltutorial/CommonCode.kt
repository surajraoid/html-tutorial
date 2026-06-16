package com.tutorialspoint.htmltutorial

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import java.util.Base64


//Common Code Start
@Composable
fun SubHeading(text: String) {
    BasicText(
        text = text,
        style = MaterialTheme.typography.headlineSmall
    )
}

@Composable
fun Paragraph(text: String) {
    BasicText(
        text = text,
        style = MaterialTheme.typography.bodyMedium
    )
}

@Composable
fun BoldParagraph(text: String) {
    BasicText(
        text = text,
        style = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color.Black
        ),
    )
}

@Composable
fun CodeSnippet(text: String, navController: NavHostController) {
    Card(
        modifier = Modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
        ) {
            BasicText(
                text = "Example",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 10.dp)
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                BasicText(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .background(Color.White)
                        .fillMaxWidth()
                        .padding(5.dp)
                )
            }

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                onClick = {
                    var data = Base64.getUrlEncoder().encodeToString(text.toByteArray())
                    navController.navigate("c/$data")
                }) {
                Text("Try It Out")
            }
        }
    }
}

@Composable
fun BulletPoints(messages: List<String>){
    val bullet = "\u2022"
    val paragraphStyle = ParagraphStyle(textIndent = TextIndent(restLine = 12.sp))
    Text(
        buildAnnotatedString {
            messages.forEach {
                withStyle(style = paragraphStyle) {
                    append(bullet)
                    append("\t\t")
                    append(it)
                }
            }
        }
    )
}

@Composable
fun CodeExample(text:String){
    BasicText(
        text = text.trimIndent(),
        style = TextStyle(
            fontSize = 12.sp,
            color = Color.Blue
        ),
    )
}

@Composable
fun Notes(text: String){
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        modifier = Modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "Notes: ",
            style = TextStyle(
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier
                .padding(top = 5.dp, start = 15.dp)
        )
        Text(
            text = text,
            modifier = Modifier
                .padding(top = 5.dp, start = 15.dp, bottom = 10.dp)
        )
    }
}

//Common Code End
