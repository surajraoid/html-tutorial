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
fun StyleHTMLTutorial(navController: NavHostController) {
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
            Paragraph(text = "The HTML style attribute is used to add styles to an element, such as color, font, size, and more.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>
                
                <p>I am normal</p>
                <p style="color:red;">I am red</p>
                <p style="color:blue;">I am blue</p>
                <p style="font-size:50px;">I am big</p>
                
                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "The HTML Style Attribute");
            Paragraph(text = "Setting the style of an HTML element, can be done with the style attribute.");
            Paragraph(text = "The HTML style attribute has the following syntax:");
            SubHeading(text = "Background Color");
            Paragraph(text = "The CSS background-color property defines the background color for an HTML element.");
            CodeSnippet(text = """
            <body style="background-color:powderblue;">

            <h1>This is a heading</h1>
            <p>This is a paragraph.</p>
            
            </body>
            """.trimIndent(), navController);
            SubHeading(text = "Text Color");
            Paragraph(text = "The CSS color property defines the text color for an HTML element:");
            CodeSnippet(text = """
            <h1 style="color:blue;">This is a heading</h1>
            <p style="color:red;">This is a paragraph.</p>
            """.trimIndent(), navController);
            SubHeading(text = "Fonts");
            Paragraph(text = "");
            CodeSnippet(text = """
            <h1 style="color:blue;">This is a heading</h1>
            <p style="color:red;">This is a paragraph.</p>
            """.trimIndent(), navController);
            SubHeading(text = "Text Size");
            Paragraph(text = "The CSS font-size property defines the text size for an HTML element:");
            CodeSnippet(text = """
            <h1 style="font-size:300%;">This is a heading</h1>
            <p style="font-size:160%;">This is a paragraph.</p>
            """.trimIndent(), navController);
            SubHeading(text = "Text Alignment");
            Paragraph(text = "The CSS text-align property defines the horizontal text alignment for an HTML element:");
            CodeSnippet(text = """
            <h1 style="text-align:center;">Centered Heading</h1>
            <p style="text-align:center;">Centered paragraph.</p>
            """.trimIndent(), navController);

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage6() {
    StyleHTMLTutorial(rememberNavController());
}
