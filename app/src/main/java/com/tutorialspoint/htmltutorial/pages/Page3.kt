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
fun HTMLAttributes(navController: NavHostController) {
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
            Paragraph(text = "HTML attributes provide additional information about HTML elements.")
            SubHeading(text = "HTML Attributes");
            var messages = listOf(
                "All HTML elements can have attributes",
                "Attributes provide additional information about elements",
                "Attributes are always specified in the start tag",
                "Attributes usually come in name/value pairs like: name=\"value\"",
            )
            BulletPoints(messages);
            SubHeading(text = "The href Attribute");
            Paragraph(text = "The <a> tag defines a hyperlink. The href attribute specifies the URL of the page the link goes to:");
            CodeSnippet(text = """
              <a href="https://www.google.com">Visit Google</a>
            """.trimIndent(), navController);
            Paragraph(text = "You will learn more about links in our HTML Links chapter.");
            SubHeading(text = "The src Attribute");
            Paragraph(text = "The <img> tag is used to embed an image in an HTML page. The src attribute specifies the path to the image to be displayed:");
            CodeSnippet(text = """
             <img src="img_girl.jpg">
            """.trimIndent(), navController);
            Paragraph(text = "There are two ways to specify the URL in the src attribute:");
            Paragraph(text = "1. Absolute URL - Links to an external image that is hosted on another website. Example: src=\"https://www.w3schools.com/images/img_girl.jpg\".");
            Paragraph(text = "Notes: External images might be under copyright. If you do not get permission to use it, you may be in violation of copyright laws. In addition, you cannot control external images; it can suddenly be removed or changed.");
            Paragraph(text = "2. Relative URL - Links to an image that is hosted within the website. Here, the URL does not include the domain name. If the URL begins without a slash, it will be relative to the current page. Example: src=\"img_girl.jpg\". If the URL begins with a slash, it will be relative to the domain. Example: src=\"/images/img_girl.jpg\".");
            Paragraph(text = "Tip: It is almost always best to use relative URLs. They will not break if you change domain.");
            SubHeading(text = "The width and height Attributes");
            Paragraph(text = "The <img> tag should also contain the width and height attributes, which specify the width and height of the image (in pixels):");
            CodeSnippet(text = """
              <img src="img_girl.jpg" width="500" height="600">
            """.trimIndent(), navController);
            SubHeading(text = "The alt Attribute");
            Paragraph(text = "The required alt attribute for the <img> tag specifies an alternate text for an image, if the image for some reason cannot be displayed. This can be due to a slow connection, or an error in the src attribute, or if the user uses a screen reader.");
            CodeSnippet(text = """
             <img src="img_girl.jpg" alt="Girl with a jacket">
            """.trimIndent(), navController);
            SubHeading(text = "The style Attribute");
            Paragraph(text = "The style attribute is used to add styles to an element, such as color, font, size, and more.");
            CodeSnippet(text = """
             <p style="color:red;">This is a red paragraph.</p>
            """.trimIndent(), navController);
            Paragraph(text = "You will learn more about styles in our HTML Styles chapter.");
            SubHeading(text = "The lang Attribute");
            Paragraph(text = "You should always include the lang attribute inside the <html> tag, to declare the language of the Web page. This is meant to assist search engines and browsers.");
            Paragraph(text = "The following example specifies English as the language:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html lang="en">
                <body>
                ...
                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "Country codes can also be added to the language code in the lang attribute. So, the first two characters define the language of the HTML page, and the last two characters define the country.");
            Paragraph(text = "The following example specifies English as the language and United States as the country:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html lang="en-US">
                <body>
                ...
                </body>
                </html>
            """.trimIndent(), navController);
            Paragraph(text = "You can see all the language codes in our HTML Language Code Reference.");
            SubHeading(text = "The title Attribute");
            Paragraph(text = "The title attribute defines some extra information about an element.");
            Paragraph(text = "The value of the title attribute will be displayed as a tooltip when you mouse over the element:");
            CodeSnippet(text = """
             <p title="I'm a tooltip">This is a paragraph.</p>
            """.trimIndent(), navController);




        }
    }
}
@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage3() {
    HTMLAttributes(rememberNavController());
}

