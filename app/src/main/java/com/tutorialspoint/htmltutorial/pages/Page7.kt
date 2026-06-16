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
import com.tutorialspoint.htmltutorial.Notes
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun LinkTutorial(navController: NavHostController) {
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
            Paragraph(text = "Links are found in nearly all web pages. Links allow users to click their way from page to page.");
            SubHeading(text = "HTML Links - Hyperlinks");
            Paragraph(text = "HTML links are hyperlinks.");
            Paragraph(text = "You can click on a link and jump to another document.");
            Paragraph(text = "When you move the mouse over a link, the mouse arrow will turn into a little hand.");
            Notes(text = "A link does not have to be text. A link can be an image or any other HTML element!")
            SubHeading(text = "HTML Links - Syntax");
            Paragraph(text = "The HTML <a> tag defines a hyperlink. It has the following syntax:");
            CodeExample(text = "<a href=\"url\">link text</a>");
            Paragraph(text = "The most important attribute of the <a> element is the href attribute, which indicates the link's destination.");
            Paragraph(text = "The link text is the part that will be visible to the reader.");
            Paragraph(text = "Clicking on the link text, will send the reader to the specified URL address.");
            CodeSnippet(text = """
            <a href="https://www.google.com/">Visit Google.com!</a>
            """.trimIndent(), navController);
            Paragraph(text = "By default, links will appear as follows in all browsers:");
            var messages = listOf(
                "An unvisited link is underlined and blue",
                "A visited link is underlined and purple",
                "An active link is underlined and red"
            )
            BulletPoints(messages);
            Notes(text = "Links can of course be styled with CSS, to get another look!");
            SubHeading(text = "HTML Links - The target Attribute");
            Paragraph(text = "By default, the linked page will be displayed in the current browser window. To change this, you must specify another target for the link.");
            Paragraph(text = "The target attribute specifies where to open the linked document.");
            Paragraph(text = "The target attribute can have one of the following values:");
            var message1 = listOf(
                "_self - Default. Opens the document in the same window/tab as it was clicked",
                "_blank - Opens the document in a new window or tab",
                "_parent - Opens the document in the parent frame",
                "_top - Opens the document in the full body of the window"
            )
            BulletPoints(message1);
            CodeSnippet(text = """
            <a href="https://www.google.com/" target="_blank">Visit Google!</a>
            """.trimIndent(), navController);
            SubHeading(text = "Absolute URLs vs. Relative URLs");
            Paragraph(text = "Both examples above are using an absolute URL (a full web address) in the href attribute.");
            Paragraph(text = "A local link (a link to a page within the same website) is specified with a relative URL (without the \"https://www\" part):");
            CodeSnippet(text = """
            <h2>Absolute URLs</h2>
            <p><a href="https://www.w3.org/">W3C</a></p>
            <p><a href="https://www.google.com/">Google</a></p>
            
            <h2>Relative URLs</h2>
            <p><a href="html_images.asp">HTML Images</a></p>
            <p><a href="/css/default.asp">CSS Tutorial</a></p>
            """.trimIndent(), navController);
            SubHeading(text = "Link to an Email Address");
            Paragraph(text = "Use mailto: inside the href attribute to create a link that opens the user's email program (to let them send a new email):");
            CodeSnippet(text = """
            <a href="mailto:someone@example.com">Send email</a>
            """.trimIndent(), navController);
            
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage7() {
    LinkTutorial(rememberNavController());
}
