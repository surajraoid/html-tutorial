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
fun ParagraphsTutorial(navController: NavHostController) {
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
            Paragraph(text = "A paragraph always starts on a new line, and is usually a block of text.");
            SubHeading(text = "HTML Paragraphs");
            Paragraph(text = "The HTML <p> element defines a paragraph.");
            Paragraph(text = "A paragraph always starts on a new line, and browsers automatically add some white space (a margin) before and after a paragraph.");
            CodeSnippet(text = """
                <p>This is a paragraph.</p>
                <p>This is another paragraph.</p>
            """.trimIndent(), navController);
            SubHeading(text = "HTML Display");
            Paragraph(text = "You cannot be sure how HTML will be displayed.");
            Paragraph(text = "Large or small screens, and resized windows will create different results.");
            Paragraph(text = "With HTML, you cannot change the display by adding extra spaces or extra lines in your HTML code.");
            Paragraph(text = "The browser will automatically remove any extra spaces and lines when the page is displayed:");
            CodeSnippet(text = """
                <p>
                This paragraph
                contains a lot of lines
                in the source code,
                but the browser
                ignores it.
                </p>

                <p>
                This paragraph
                contains         a lot of spaces
                in the source         code,
                but the        browser
                ignores it.
                </p>
            """.trimIndent(), navController);
            SubHeading(text = "HTML Horizontal Rules");
            Paragraph(text = "The <hr> tag defines a thematic break in an HTML page, and is most often displayed as a horizontal rule.");
            Paragraph(text = "The <hr> element is used to separate content (or define a change) in an HTML page:");
            CodeSnippet(text = """
                <h1>This is heading 1</h1>
                <p>This is some text.</p>
                <hr>
                <h2>This is heading 2</h2>
                <p>This is some other text.</p>
                <hr>
            """.trimIndent(), navController);
            Paragraph(text = "The <hr> tag is an empty tag, which means that it has no end tag.");
            SubHeading(text = "HTML Line Breaks");
            Paragraph(text = "The HTML <br> element defines a line break.");
            Paragraph(text = "Use <br> if you want a line break (a new line) without starting a new paragraph:");
            CodeSnippet(text = """
                <p>This is<br>a paragraph<br>with line breaks.</p>
            """.trimIndent(), navController);

            Paragraph(text = "The <br> tag is an empty tag, which means that it has no end tag.");
            SubHeading(text = "The Poem Problem");
            Paragraph(text = "This poem will display on a single line:");
            CodeSnippet(text = """
                <p>
                  My Bonnie lies over the ocean.
                
                  My Bonnie lies over the sea.
                
                  My Bonnie lies over the ocean.
                
                  Oh, bring back my Bonnie to me.
                </p>
            """.trimIndent(), navController);

            SubHeading(text = "Solution - The HTML <pre> Element");
            Paragraph(text = "The HTML <pre> element defines preformatted text.");
            Paragraph(text = "The text inside a <pre> element is displayed in a fixed-width font (usually Courier), and it preserves both spaces and line breaks:");
            CodeSnippet(text = """
                <pre>
                  My Bonnie lies over the ocean.
                
                  My Bonnie lies over the sea.
                
                  My Bonnie lies over the ocean.
                
                  Oh, bring back my Bonnie to me.
                </pre>
            """.trimIndent(), navController);


        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage5() {
    ParagraphsTutorial(rememberNavController());
}
