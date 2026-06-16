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
fun ListTutorial(navController: NavHostController) {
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
            Paragraph(text = "HTML lists allow web developers to group a set of related items in lists.");
            CodeSnippet(text = """
                <h2>An Unordered HTML List</h2>

                <ul>
                  <li>Coffee</li>
                  <li>Tea</li>
                  <li>Milk</li>
                </ul>  

                <h2>An Ordered HTML List</h2>

                <ol>
                  <li>Coffee</li>
                  <li>Tea</li>
                  <li>Milk</li>
                </ol> 
            """.trimIndent(), navController);
            SubHeading(text = "Unordered HTML List");
            Paragraph(text = "An unordered list starts with the <ul> tag. Each list item starts with the <li> tag.");
            Paragraph(text = "The list items will be marked with bullets (small black circles) by default:");
            CodeSnippet(text = """
                <ul>
                  <li>Coffee</li>
                  <li>Tea</li>
                  <li>Milk</li>
                </ul>
            """.trimIndent(), navController);
            SubHeading(text = "Ordered HTML List");
            Paragraph(text = "An ordered list starts with the <ol> tag. Each list item starts with the <li> tag.");
            Paragraph(text = "The list items will be marked with numbers by default:");
            CodeSnippet(text = """
                <ol>
                  <li>Coffee</li>
                  <li>Tea</li>
                  <li>Milk</li>
                </ol>
            """.trimIndent(), navController );
            SubHeading(text = "HTML Description Lists")
            Paragraph(text = "HTML also supports description lists.");
            Paragraph(text = "A description list is a list of terms, with a description of each term.");
            Paragraph(text = "The <dl> tag defines the description list, the <dt> tag defines the term (name), and the <dd> tag describes each term:");
            CodeSnippet(text = """
                <dl>
                  <dt>Coffee</dt>
                  <dd>- black hot drink</dd>
                  <dt>Milk</dt>
                  <dd>- white cold drink</dd>
                </dl>
            """.trimIndent(), navController);


        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage9() {
    ListTutorial(rememberNavController());
}
