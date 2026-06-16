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
import com.tutorialspoint.htmltutorial.CodeExample
import com.tutorialspoint.htmltutorial.CodeSnippet
import com.tutorialspoint.htmltutorial.Notes
import com.tutorialspoint.htmltutorial.Paragraph
import com.tutorialspoint.htmltutorial.SubHeading

@Composable
fun FormTutorial(navController: NavHostController) {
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
            Paragraph(text = "An HTML form is used to collect user input. The user input is most often sent to a server for processing.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>HTML Forms</h2>

                <form action="/action_page.php">
                  <label for="fname">First name:</label><br>
                  <input type="text" id="fname" name="fname" value="John"><br>
                  <label for="lname">Last name:</label><br>
                  <input type="text" id="lname" name="lname" value="Doe"><br><br>
                  <input type="submit" value="Submit">
                </form> 

                <p>If you click the "Submit" button, the form-data will be sent to a page called "/action_page.php".</p>

                </body>
                </html>
            """.trimIndent(), navController );

            SubHeading(text = "The <form> Element");
            Paragraph(text = "The HTML <form> element is used to create an HTML form for user input:");
            CodeExample(text = "<form>\n" +
                    ".\n" +
                    "form elements\n" +
                    ".\n" +
                    "</form>");
            Paragraph(text = "The <form> element is a container for different types of input elements, such as: text fields, checkboxes, radio buttons, submit buttons, etc.");
            SubHeading(text = "The <input> Element");
            Paragraph(text = "The HTML <input> element is the most used form element.");
            Paragraph(text = "An <input> element can be displayed in many ways, depending on the type attribute.");
            Paragraph(text = "Here are some examples:");
            CodeExample(text = "<input type=\"text\">\tDisplays a single-line text input field");
            CodeExample(text = "<input type=\"radio\">\tDisplays a radio button (for selecting one of many choices)");
            CodeExample(text = "<input type=\"checkbox\">\tDisplays a checkbox (for selecting zero or more of many choices)");
            CodeExample(text = "<input type=\"submit\">\tDisplays a submit button (for submitting the form)");
            CodeExample(text = "<input type=\"button\">\tDisplays a clickable button");
            SubHeading(text = "Text Fields");
            Paragraph(text = "The <input type=\"text\"> defines a single-line input field for text input.");
            CodeSnippet(text = """
                <form>
                  <label for="fname">First name:</label><br>
                  <input type="text" id="fname" name="fname"><br>
                  <label for="lname">Last name:</label><br>
                  <input type="text" id="lname" name="lname">
                </form>
            """.trimIndent(), navController );
            Notes(text = "The form itself is not visible. Also note that the default width of an input field is 20 characters.");
            SubHeading(text = "The <label> Element");
            Paragraph(text = "Notice the use of the <label> element in the example above.")
            Paragraph(text = "The <label> tag defines a label for many form elements.")
            Paragraph(text = "The <label> element is useful for screen-reader users, because the screen-reader will read out loud the label when the user focuses on the input element.")
            Paragraph(text = "The <label> element also helps users who have difficulty clicking on very small regions (such as radio buttons or checkboxes) - because when the user clicks the text within the <label> element, it toggles the radio button/checkbox.")
            Paragraph(text = "The for attribute of the <label> tag should be equal to the id attribute of the <input> element to bind them together.");
            SubHeading(text = "Radio Buttons");
            Paragraph(text = "The <input type=\"radio\"> defines a radio button.");
            Paragraph(text = "Radio buttons let a user select ONE of a limited number of choices.");
            CodeSnippet(text = """
                <h2>Radio Buttons</h2>

                <p>Choose your favorite Web language:</p>

                <form>
                  <input type="radio" id="html" name="fav_language" value="HTML">
                  <label for="html">HTML</label><br>
                  <input type="radio" id="css" name="fav_language" value="CSS">
                  <label for="css">CSS</label><br>
                  <input type="radio" id="javascript" name="fav_language" value="JavaScript">
                  <label for="javascript">JavaScript</label>
                </form> 
            """.trimIndent(), navController);
            SubHeading(text = "Checkboxes");
            Paragraph(text = "The <input type=\"checkbox\"> defines a checkbox.");
            Paragraph(text = "Checkboxes let a user select ZERO or MORE options of a limited number of choices.");
            CodeSnippet(text = """
                <form>
                  <input type="checkbox" id="vehicle1" name="vehicle1" value="Bike">
                  <label for="vehicle1"> I have a bike</label><br>
                  <input type="checkbox" id="vehicle2" name="vehicle2" value="Car">
                  <label for="vehicle2"> I have a car</label><br>
                  <input type="checkbox" id="vehicle3" name="vehicle3" value="Boat">
                  <label for="vehicle3"> I have a boat</label>
                </form>
            """.trimIndent(), navController);
            SubHeading(text = "The Submit Button");
            Paragraph(text = "The <input type=\"submit\"> defines a button for submitting the form data to a form-handler.");
            Paragraph(text = "The form-handler is typically a file on the server with a script for processing input data.");
            Paragraph(text = "The form-handler is specified in the form's action attribute.");
            CodeSnippet(text = """
                <form action="/action_page.php">
                  <label for="fname">First name:</label><br>
                  <input type="text" id="fname" name="fname" value="John"><br>
                  <label for="lname">Last name:</label><br>
                  <input type="text" id="lname" name="lname" value="Doe"><br><br>
                  <input type="submit" value="Submit">
                </form>
            """.trimIndent(), navController)

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage19() {
    FormTutorial(rememberNavController());
}
