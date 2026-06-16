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
fun HtmlHeadingsTutorial(navController: NavHostController) {
   Surface(
      modifier = Modifier.fillMaxSize()
         .verticalScroll(rememberScrollState()),
      color = Color.White
   ) {
      Column(
         modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
         verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
         Paragraph(text = "HTML headings are essential for structuring your web pages and making them more accessible to both users and search engines.")
         SubHeading(text = "What are HTML Headings?")
         Paragraph(text = "HTML headings are used to define the structure and hierarchy of your web page content. They range from <h1> to <h6>, where <h1> represents the highest level of heading and <h6> represents the lowest level.")
         SubHeading(text = "Syntax:")
         CodeSnippet(text = """
                <h1>This is a Heading 1</h1>
                <h2>This is a Heading 2</h2>
                <h3>This is a Heading 3</h3>
                <h4>This is a Heading 4</h4>
                <h5>This is a Heading 5</h5>
                <h6>This is a Heading 6</h6>
            """.trimIndent(), navController)
         SubHeading(text = "Usage:")
         Paragraph(text = """
                - <h1> to <h6>: Use these tags to define different levels of headings.
                - Hierarchy: <h1> is the highest level and typically represents the main heading or title of the page. Subsequent headings should follow in descending order of importance.
                - Semantic Meaning: Choose the appropriate heading level based on the importance of the content. For example, <h1> should be used for the main title, while <h2> could be used for section titles, and so on.
            """.trimIndent())
         SubHeading(text = "Example:")
         CodeSnippet(text = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>HTML Headings Example</title>
                </head>
                <body>
                    <h1>Main Title</h1>
                    <h2>Subsection Title</h2>
                    <p>This is some content under the subsection title.</p>
                    <h2>Another Subsection Title</h2>
                    <p>This is some content under another subsection title.</p>
                    <h3>Sub-subsection Title</h3>
                    <p>This is some content under the sub-subsection title.</p>
                    <h1>Main Title</h1>
                    <h2>Subsection Title</h2>
                    <p>This is some content under the subsection title.</p>
                    <h2>Another Subsection Title</h2>
                    <p>This is some content under another subsection title.</p>
                    <h3>Sub-subsection Title</h3>
                    <p>This is some content under the sub-subsection title.</p>
               
                    <h1>Main Title</h1>
                    <h2>Subsection Title</h2>
                    <p>This is some content under the subsection title.</p>
                    <h2>Another Subsection Title</h2>
                    <p>This is some content under another subsection title.</p>
                    <h3>Sub-subsection Title</h3>
                    <p>This is some content under the sub-subsection title.</p>
               
                </body>
                </html>
            """.trimIndent(), navController)
         SubHeading(text = "Tips:")
         Paragraph(text = """
                1. Accessibility: Ensure headings are used in a logical order to assist screen readers and users navigating your page.
                2. SEO: Search engines use headings to understand the structure and relevance of your content, so use them wisely.
                3. Styling: You can style headings using CSS to match your design preferences while maintaining semantic meaning.
            """.trimIndent())
      }
   }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewHtmlHeadingsTutorial() {
    HtmlHeadingsTutorial(rememberNavController());
}
