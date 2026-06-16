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
fun DivTutorial(navController: NavHostController) {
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
            Paragraph(text = "The <div> element is used as a container for other HTML elements.");
            SubHeading(text = "The <div> Element");
            Paragraph(text = "The <div> element is by default a block element, meaning that it takes all available width, and comes with line breaks before and after.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <style>
                div {
                  background-color: #FFF4A3;
                }
                </style>
                <body>

                <h1>HTML DIV Example</h1>

                Lorem Ipsum <div>I am a div</div> dolor sit amet.

                <p>The yellow background is added to demonstrate the footprint of the DIV element.</p>

                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "The <div> element has no required attributes, but style, class and id are common.");
            SubHeading(text = "<div> as a container");
            Paragraph(text = "The <div> element is often used to group sections of a web page together.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <style>
                div {
                  background-color: #FFF4A3;
                }
                </style>
                <body>

                <h1>HTML DIV Example</h1>

                <div>
                  <h2>London</h2>
                  <p>London is the capital city of England.</p>
                  <p>London has over 13 million inhabitants.</p>
                </div>

                <p>The yellow background is added to demonstrate the footprint of the DIV element.</p>

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "Center align a <div> element");
            Paragraph(text = "If you have a <div> element that is not 100% wide, and you want to center-align it, set the CSS margin property to auto.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <style>
                div {
                  width: 300px;
                  margin: auto;
                  background-color: #FFF4A3;
                }
                </style>
                <body>

                <h1>Center align a DIV element</h1>

                <div>
                  <h2>London</h2>
                  <p>London is the capital city of England.</p>
                  <p>London has over 13 million inhabitants.</p>
                </div>

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "Aligning <div> elements side by side");
            Paragraph(text = "When building web pages, you often want to have two or more <div> elements side by side");
            Paragraph(text = "There are different methods for aligning elements side by side, all include some CSS styling. We will look at the most common methods:");
            SubHeading(text = "Float");
            Paragraph(text = "The CSS float property was not originally meant to align <div> elements side-by-side, but has been used for this purpose for many years.");
            Paragraph(text = "The CSS float property is used for positioning and formatting content and allow elements float next to each other instead of on top of each other.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <style>
                div.mycontainer {
                  width:100%;
                  overflow:auto;
                }
                div.mycontainer div {
                  width:33%;  
                  float:left;
                }
                </style>
                <body>

                <div class="mycontainer">

                  <div style="background-color:#FFF4A3;">
                    <h2>London</h2>
                    <p>London is the capital city of England.</p>
                    <p>London has over 13 million inhabitants.</p>
                  </div>
                  
                  <div style="background-color:#FFC0C7;">
                    <h2>Oslo</h2>
                    <p>Oslo is the capital city of Norway.</p>
                    <p>Oslo has over 600.000 inhabitants.</p>
                  </div>
                  
                  <div style="background-color:#D9EEE1;">
                    <h2>Rome</h2>
                    <p>Rome is the capital city of Italy.</p>
                    <p>Rome has almost 3 million inhabitants.</p>
                  </div>

                </div>

                </body>
                </html>
            """.trimIndent(), navController);

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage11() {
    DivTutorial(rememberNavController());
}
