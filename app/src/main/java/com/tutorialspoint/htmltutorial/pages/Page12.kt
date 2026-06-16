package com.tutorialspoint.htmltutorial.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.tutorialspoint.htmltutorial.CodeSnippet
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun ClassTutorial(navController: NavHostController) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        color = Color.White,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Paragraph(text = "The HTML class attribute is used to specify a class for an HTML element.");
            Paragraph(text = "Multiple HTML elements can share the same class.");
            SubHeading(text = "Using The class Attribute");
            Paragraph(text = "The class attribute is often used to point to a class name in a style sheet. It can also be used by a JavaScript to access and manipulate elements with the specific class name.");
            Paragraph(text = "In the following example we have three <div> elements with a class attribute with the value of \"city\". All of the three <div> elements will be styled equally according to the .city style definition in the head section:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                <style>
                .city {
                  background-color: tomato;
                  color: white;
                  border: 2px solid black;
                  margin: 20px;
                  padding: 20px;
                }
                </style>
                </head>
                <body>

                <div class="city">
                  <h2>London</h2>
                  <p>London is the capital of England.</p>
                </div>

                <div class="city">
                  <h2>Paris</h2>
                  <p>Paris is the capital of France.</p>
                </div>

                <div class="city">
                  <h2>Tokyo</h2>
                  <p>Tokyo is the capital of Japan.</p>
                </div>

                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "In the following example we have two <span> elements with a class attribute with the value of \"note\". Both <span> elements will be styled equally according to the .note style definition in the head section:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                <style>
                .note {
                  font-size: 120%;
                  color: red;
                }
                </style>
                </head>
                <body>

                <h1>My <span class="note">Important</span> Heading</h1>
                <p>This is some <span class="note">important</span> text.</p>

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "Use of The class Attribute in JavaScript");
            Paragraph(text = "The class name can also be used by JavaScript to perform certain tasks for specific elements.");
            Paragraph(text = "JavaScript can access elements with a specific class name with the getElementsByClassName() method:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Use of The class Attribute in JavaScript</h2>
                <p>Click the button to hide all elements with class name "city":</p>

                <button onclick="myFunction()">Hide elements</button>

                <h2 class="city">London</h2>
                <p>London is the capital of England.</p>

                <h2 class="city">Paris</h2>
                <p>Paris is the capital of France.</p>

                <h2 class="city">Tokyo</h2>
                <p>Tokyo is the capital of Japan.</p>

                <script>
                function myFunction() {
                  var x = document.getElementsByClassName("city");
                  for (var i = 0; i < x.length; i++) {
                    x[i].style.display = "none";
                  }
                }
                </script>

                </body>
                </html>
            """.trimIndent(), navController)

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage13() {
    ClassTutorial(rememberNavController());
}
