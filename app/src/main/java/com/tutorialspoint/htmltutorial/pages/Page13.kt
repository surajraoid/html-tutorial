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
fun IdTutorial(navController: NavHostController) {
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
            Paragraph(text = "The HTML id attribute is used to specify a unique id for an HTML element.");
            Paragraph(text = "You cannot have more than one element with the same id in an HTML document.");
            SubHeading(text = "Using The id Attribute");
            Paragraph(text = "The id attribute specifies a unique id for an HTML element. The value of the id attribute must be unique within the HTML document.");
            Paragraph(text = "The id attribute is used to point to a specific style declaration in a style sheet. It is also used by JavaScript to access and manipulate the element with the specific id.");
            Paragraph(text = "The syntax for id is: write a hash character (#), followed by an id name. Then, define the CSS properties within curly braces {}.");
            Paragraph(text = "In the following example we have an <h1> element that points to the id name \"myHeader\". This <h1> element will be styled according to the #myHeader style definition in the head section:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                <style>
                #myHeader {
                  background-color: lightblue;
                  color: black;
                  padding: 40px;
                  text-align: center;
                }
                </style>
                </head>
                <body>

                <h1 id="myHeader">My Header</h1>

                </body>
                </html>
            """.trimIndent(), navController);
            Notes(text = "The id name is case sensitive! The id name must contain at least one character, cannot start with a number, and must not contain whitespaces (spaces, tabs, etc.).");
            SubHeading(text = "Difference Between Class and ID");
            Paragraph(text = "A class name can be used by multiple HTML elements, while an id name must only be used by one HTML element within the page:");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <head>
                <style>
                /* Style the element with the id "myHeader" */
                #myHeader {
                  background-color: lightblue;
                  color: black;
                  padding: 40px;
                  text-align: center;
                }

                /* Style all elements with the class name "city" */
                .city {
                  background-color: tomato;
                  color: white;
                  padding: 10px;
                } 
                </style>
                </head>
                <body>

                <h2>Difference Between Class and ID</h2>
                <p>A class name can be used by multiple HTML elements, while an id name must only be used by one HTML element within the page:</p>

                <!-- An element with a unique id -->
                <h1 id="myHeader">My Cities</h1>

                <!-- Multiple elements with same class -->
                <h2 class="city">London</h2>
                <p>London is the capital of England.</p>

                <h2 class="city">Paris</h2>
                <p>Paris is the capital of France.</p>

                <h2 class="city">Tokyo</h2>
                <p>Tokyo is the capital of Japan.</p>

                </body>
                </html>
            """.trimIndent(), navController);
            SubHeading(text = "HTML Bookmarks with ID and Links");
            Paragraph(text = "HTML bookmarks are used to allow readers to jump to specific parts of a webpage.");
            Paragraph(text = "Bookmarks can be useful if your page is very long.");
            Paragraph(text = "To use a bookmark, you must first create it, and then add a link to it.");
            Paragraph(text = "Then, when the link is clicked, the page will scroll to the location with the bookmark.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <p><a href="#C4">Jump to Chapter 4</a></p>
                <p><a href="#C10">Jump to Chapter 10</a></p>

                <h2>Chapter 1</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 2</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 3</h2>
                <p>This chapter explains ba bla bla</p>

                <h2 id="C4">Chapter 4</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 5</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 6</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 7</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 8</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 9</h2>
                <p>This chapter explains ba bla bla</p>

                <h2 id="C10">Chapter 10</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 11</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 12</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 13</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 14</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 15</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 16</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 17</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 18</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 19</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 20</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 21</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 22</h2>
                <p>This chapter explains ba bla bla</p>

                <h2>Chapter 23</h2>
                <p>This chapter explains ba bla bla</p>

                </body>
                </html>
            """.trimIndent(), navController)
            Paragraph(text = "Or, add a link to the bookmark (\"Jump to Chapter 4\"), from another page:");
            CodeExample(text = "<a href=\"html_demo.html#C4\">Jump to Chapter 4</a>");
            SubHeading(text = "Using The id Attribute in JavaScript");
            Paragraph(text = "The id attribute can also be used by JavaScript to perform some tasks for that specific element.");
            Paragraph(text = "The id attribute can also be used by JavaScript to perform some tasks for that specific element.");
            CodeSnippet(text = """
                <!DOCTYPE html>
                <html>
                <body>

                <h2>Using The id Attribute in JavaScript</h2>
                <p>JavaScript can access an element with a specified id by using the getElementById() method:</p>

                <h1 id="myHeader">Hello World!</h1>
                <button onclick="displayResult()">Change text</button>

                <script>
                function displayResult() {
                  document.getElementById("myHeader").innerHTML = "Have a nice day!";
                }
                </script>

                </body>
                </html>
            """.trimIndent(), navController)

        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun PreviewPage12() {
    IdTutorial(rememberNavController());
}
