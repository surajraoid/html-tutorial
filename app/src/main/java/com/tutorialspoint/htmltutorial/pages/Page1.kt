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
import com.tutorialspoint.htmltutorial.CodeExample
import com.tutorialspoint.htmltutorial.CodeSnippet
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun HtmlIntroductionDocument(navController: NavHostController) {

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
         Paragraph(text = "HTML is the standard markup language for creating Web pages.")
         SubHeading(text = "What is HTML?");
          var messages = listOf(
              "HTML stands for Hyper Text Markup Language",
              "HTML is the standard markup language for creating Web pages",
              "HTML describes the structure of a Web page",
              "HTML consists of a series of elements",
              "HTML elements tell the browser how to display the content",
              "HTML elements label pieces of content such as \"this is a heading\", \"this is a paragraph\", \"this is a link\", etc."
          )
          BulletPoints(messages);
          SubHeading(text = "A Simple HTML Document");
          CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                <title>Page Title</title>
                </head>
                <body>
                
                <h1>My First Heading</h1>
                <p>My first paragraph.</p>
                
                </body>
                </html>
            """.trimIndent(), navController);
          SubHeading(text = "Example Explained");
          var exampleExplained = listOf(
              "The <!DOCTYPE html> declaration defines that this document is an HTML5 document",
              "The <html> element is the root element of an HTML page",
              "The <head> element contains meta information about the HTML page",
              "The <title> element specifies a title for the HTML page (which is shown in the browser's title bar or in the page's tab)",
              "The <body> element defines the document's body, and is a container for all the visible contents, such as headings, paragraphs, images, hyperlinks, tables, lists, etc.",
              "The <h1> element defines a large heading",
              "The <p> element defines a paragraph"
          );
          BulletPoints(messages = exampleExplained);
          SubHeading(text = "What is an HTML Element?");
          Paragraph(text = "An HTML element is defined by a start tag, some content, and an end tag:");
          Paragraph(text = "<tagname> Content goes here... </tagname>");
          Paragraph(text = "The HTML element is everything from the start tag to the end tag:");
          CodeExample(text = "<h1>My First Heading</h1>");
          CodeExample(text = "<p>My first paragraph.</p>");

      }
   }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage1() {
   HtmlIntroductionDocument(rememberNavController());
}
