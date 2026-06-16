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
import com.tutorialspoint.htmltutorial.Notes
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun TableTutorial(navController: NavHostController) {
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
            Paragraph(text = "HTML tables allow web developers to arrange data into rows and columns.");
            CodeSnippet(text = """
            <!DOCTYPE html>
<html>
<head>
<style>
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}

td, th {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}

tr:nth-child(even) {
  background-color: #dddddd;
}
</style>
</head>
<body>

<h2>HTML Table</h2>

<table>
  <tr>
    <th>Company</th>
    <th>Contact</th>
    <th>Country</th>
  </tr>
  <tr>
    <td>Alfreds Futterkiste</td>
    <td>Maria Anders</td>
    <td>Germany</td>
  </tr>
  <tr>
    <td>Centro comercial Moctezuma</td>
    <td>Francisco Chang</td>
    <td>Mexico</td>
  </tr>
  <tr>
    <td>Ernst Handel</td>
    <td>Roland Mendel</td>
    <td>Austria</td>
  </tr>
  <tr>
    <td>Island Trading</td>
    <td>Helen Bennett</td>
    <td>UK</td>
  </tr>
  <tr>
    <td>Laughing Bacchus Winecellars</td>
    <td>Yoshi Tannamuri</td>
    <td>Canada</td>
  </tr>
  <tr>
    <td>Magazzini Alimentari Riuniti</td>
    <td>Giovanni Rovelli</td>
    <td>Italy</td>
  </tr>
</table>

</body>
</html>
            """.trimIndent(), navController);
            SubHeading(text = "Define an HTML Table");
            Paragraph(text = "A table in HTML consists of table cells inside rows and columns.");
            SubHeading(text = "Table Cells");
            Paragraph(text = "Each table cell is defined by a <td> and a </td> tag.");
            Notes(text = "td stands for table data.");
            Paragraph(text = "Everything between <td> and </td> are the content of the table cell.");
            CodeSnippet(text = """
                <table>
                  <tr>
                    <td>Emil</td>
                    <td>Tobias</td>
                    <td>Linus</td>
                  </tr>
                </table>
            """.trimIndent(), navController);
            SubHeading(text = "Table Rows");
            Paragraph(text = "Each table row starts with a <tr> and ends with a </tr> tag.");
            Notes(text = "tr stands for table row.");
            CodeSnippet(text = """
                <table>
                  <tr>
                    <td>Emil</td>
                    <td>Tobias</td>
                    <td>Linus</td>
                  </tr>
                  <tr>
                    <td>16</td>
                    <td>14</td>
                    <td>10</td>
                  </tr>
                </table>
            """.trimIndent(), navController );
            Paragraph(text = "You can have as many rows as you like in a table; just make sure that the number of cells are the same in each row.");
            Notes(text = "There are times when a row can have less or more cells than another. You will learn about that in a later chapter.");
            SubHeading(text = "Table Headers");
            Paragraph(text = "Sometimes you want your cells to be table header cells. In those cases use the <th> tag instead of the <td> tag:");
            Notes("th stands for table header.");
            CodeSnippet(text = """
                <table>
                  <tr>
                    <th>Person 1</th>
                    <th>Person 2</th>
                    <th>Person 3</th>
                  </tr>
                  <tr>
                    <td>Emil</td>
                    <td>Tobias</td>
                    <td>Linus</td>
                  </tr>
                  <tr>
                    <td>16</td>
                    <td>14</td>
                    <td>10</td>
                  </tr>
                </table>
            """.trimIndent(), navController );
            Paragraph(text = "By default, the text in <th> elements are bold and centered, but you can change that with CSS.");

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage8() {
    TableTutorial(rememberNavController());
}
