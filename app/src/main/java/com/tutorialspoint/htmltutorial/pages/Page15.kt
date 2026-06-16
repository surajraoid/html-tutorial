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
import com.tutorialspoint.htmltutorial.BulletPoints
import com.tutorialspoint.htmltutorial.CodeSnippet
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun HeadElementTutorial(navController: NavHostController) {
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
            Paragraph(text = "The HTML <head> element is a container for the following elements: <title>, <style>, <meta>, <link>, <script>, and <base>.");
            SubHeading(text = "The HTML <head> Element");
            Paragraph(text = "The <head> element is a container for metadata (data about data) and is placed between the <html> tag and the <body> tag.");
            Paragraph(text = "HTML metadata is data about the HTML document. Metadata is not displayed.");
            Paragraph(text = "Metadata typically define the document title, character set, styles, scripts, and other meta information.");
            SubHeading(text = "The HTML <title> Element");
            Paragraph(text = "The <title> element defines the title of the document. The title must be text-only, and it is shown in the browser's title bar or in the page's tab.");
            Paragraph(text = "The <title> element is required in HTML documents!");
            Paragraph(text = "The content of a page title is very important for search engine optimization (SEO)! The page title is used by search engine algorithms to decide the order when listing pages in search results.");
            Paragraph(text = "The <title> element:");
            var messages = listOf(
                "defines a title in the browser toolbar",
                "provides a title for the page when it is added to favorites",
                "displays a title for the page in search engine-results"
            )
            BulletPoints(messages);
            Paragraph(text = "So, try to make the title as accurate and meaningful as possible!");
            Paragraph(text = "A simple HTML document:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                  <title>A Meaningful Page Title</title>
                </head>
                <body>

                <p>The content of the body element is displayed in the browser window.</p>
                <p>The content of the title element is displayed in the browser tab, in favorites and in search-engine results.</p>

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "The HTML <style> Element");
            Paragraph(text = "The <style> element is used to define style information for a single HTML page:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                  <title>Page Title</title>
                  <style>
                    body {background-color: powderblue;}
                    h1 {color: red;}
                    p {color: blue;}
                  </style>
                </head>  
                <body>

                <h1>This is a Heading</h1>
                <p>This is a paragraph.</p>
                  
                <p>The content of the body element is displayed in the browser window.</p>
                <p>The content of the title element is displayed in the browser tab, in favorites and in search-engine results.</p>

                </body>
                </html>
            """.trimIndent(), navController);


        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage15() {
    HeadElementTutorial(rememberNavController());
}
