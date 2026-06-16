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
fun HTMLBlockIETutorial(navController: NavHostController) {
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
            Paragraph(text = "Every HTML element has a default display value, depending on what type of element it is.");
            Paragraph(text = "The two most common display values are block and inline.");
            SubHeading(text = "Block-level Elements");
            Paragraph(text = "A block-level element always starts on a new line, and the browsers automatically add some space (a margin) before and after the element.");
            Paragraph(text = "A block-level element always takes up the full width available (stretches out to the left and right as far as it can).");
            Paragraph(text = "Two commonly used block elements are: <p> and <div>.");
            Paragraph(text = "The <p> element defines a paragraph in an HTML document.");
            Paragraph(text = "The <div> element defines a division or a section in an HTML document.");
            CodeSnippet(text = """
                <p>Hello World</p>
                <div>Hello World</div>
            """.trimIndent(), navController);
            SubHeading(text = "Inline Elements");
            Paragraph(text = "An inline element does not start on a new line.");
            Paragraph(text = "An inline element only takes up as much width as necessary.");
            Paragraph(text = "This is a <span> element inside a paragraph.");
            CodeSnippet(text = """
                <span>Hello World</span>
            """.trimIndent(), navController);



        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage10() {
    HTMLBlockIETutorial(rememberNavController());
}
