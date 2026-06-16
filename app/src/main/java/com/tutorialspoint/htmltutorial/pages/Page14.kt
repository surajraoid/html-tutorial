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
fun FilePathsTutorial(navController: NavHostController) {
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
            Paragraph(text = "A file path describes the location of a file in a web site's folder structure.");
            SubHeading(text = "HTML File Paths");
            Paragraph(text = "A file path describes the location of a file in a web site's folder structure.");
            Paragraph(text = "File paths are used when linking to external files, like:");
            var messages = listOf(
                "Web pages",
                "Images",
                "Style sheets",
                "JavaScripts"
            )
            BulletPoints(messages);
            SubHeading(text = "Absolute File Paths");
            Paragraph(text = "An absolute file path is the full URL to a file:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using a Full URL File Path</h2>
                <img src="https://www.w3schools.com/images/picture.jpg" alt="Mountain" style="width:300px">

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "Relative File Paths");
            Paragraph(text = "A relative file path points to a file relative to the current page.");
            Paragraph(text = "In the following example, the file path points to a file in the images folder located at the root of the current web:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using a Relative File Path</h2>
                <img src="/images/picture.jpg" alt="Mountain" style="width:300px">

                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "In the following example, the file path points to a file in the images folder located in the current folder:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using a Relative File Path</h2>
                <img src="images/picture.jpg" alt="Mountain" style="width:300px">

                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "In the following example, the file path points to a file in the images folder located in the folder one level up from the current folder:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using a Relative File Path</h2>
                <img src="../images/picture.jpg" alt="Mountain" style="width:300px">

                </body>
                </html>
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using a Relative File Path</h2>
                <img src="images/picture.jpg" alt="Mountain" style="width:300px">

                </body>
                </html>
            """.trimIndent(), navController);


        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage14() {
    FilePathsTutorial(rememberNavController());
}
