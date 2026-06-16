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
import com.tutorialspoint.htmltutorial.BoldParagraph
import com.tutorialspoint.htmltutorial.CodeExample
import com.tutorialspoint.htmltutorial.CodeSnippet
import com.tutorialspoint.htmltutorial.Notes
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading


@Composable
fun HTMLElements(navController: NavHostController) {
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
            Paragraph(text = "An HTML element is defined by a start tag, some content, and an end tag.");
            SubHeading(text = "HTML Elements");
            Paragraph(text = "The HTML element is everything from the start tag to the end tag:");
            CodeExample(text = "<tagname>Content goes here...</tagname>");
            Paragraph(text = "Examples of some HTML elements:");
            CodeExample(text = "<h1>My First Heading</h1>");
            CodeExample(text = "<p>My first paragraph.</p>");
            Notes(text = "Some HTML elements have no content (like the <br> element). These elements are called empty elements. Empty elements do not have an end tag!");
            SubHeading(text = "Nested HTML Elements");
            Paragraph(text = "HTML elements can be nested (this means that elements can contain other elements).");
            Paragraph(text = "All HTML documents consist of nested HTML elements.");
            Paragraph(text = "The following example contains four HTML elements (<html>, <body>, <h1> and <p>):");
            CodeSnippet(text = """
               <!DOCTYPE html>
               <html>
               <body>
               
               <h1>My First Heading</h1>
               <p>My first paragraph.</p>
               
               </body>
               </html>
            """.trimIndent(), navController);
            SubHeading(text = "Example Explained");
            Paragraph(text = "The <html> element is the root element and it defines the whole HTML document.");
            Paragraph(text = "It has a start tag <html> and an end tag </html>.");
            Paragraph(text = "Then, inside the <html> element there is a <body> element:");
            CodeSnippet(text = """
               <body>
               
               <h1>My First Heading</h1>
               <p>My first paragraph.</p>
               
               </body>
            """.trimIndent(), navController);
            Paragraph(text = "The <body> element defines the document's body.");
            Paragraph(text = "It has a start tag <body> and an end tag </body>.");
            Paragraph(text = "Then, inside the <body> element there are two other elements: <h1> and <p>:");
            CodeSnippet(text = """
               <h1>My First Heading</h1>
               <p>My first paragraph.</p>
            """.trimIndent(), navController);
            Paragraph(text = "The <h1> element defines a heading.");
            Paragraph(text = "It has a start tag <h1> and an end tag </h1>:");
            CodeSnippet(text = """
                  <h1>My First Heading</h1>
            """.trimIndent(), navController);
            Paragraph(text = "The <p> element defines a paragraph.");
            Paragraph(text = "It has a start tag <p> and an end tag </p>:");
            CodeSnippet(text = """
                  <p>My first paragraph.</p>
            """.trimIndent(), navController);
            SubHeading(text = "Never Skip the End Tag");
            Paragraph(text = "Some HTML elements will display correctly, even if you forget the end tag:");
            CodeSnippet(text = """
               <html>
               <body>
               
               <p>This is a paragraph
               <p>This is a paragraph
               
               </body>
               </html>
            """.trimIndent(), navController);
            BoldParagraph(text = "However, never rely on this! Unexpected results and errors may occur if you forget the end tag!");
            SubHeading(text = "Empty HTML Elements");
            Paragraph(text = "HTML elements with no content are called empty elements.");
            Paragraph(text = "The <br> tag defines a line break, and is an empty element without a closing tag:");
            CodeSnippet(text = """
                  <p>This is a <br> paragraph with a line break.</p>
            """.trimIndent(), navController);
            SubHeading(text = "HTML is Not Case Sensitive");
            Paragraph(text = "HTML tags are not case sensitive: <P> means the same as <p>.");
            Paragraph(text = "The HTML standard does not require lowercase tags, but W3C recommends lowercase in HTML, and demands lowercase for stricter document types like XHTML.");


        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage2() {
   HTMLElements(rememberNavController());
}


