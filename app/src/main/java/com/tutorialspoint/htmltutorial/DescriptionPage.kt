package com.tutorialspoint.htmltutorial

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.tutorialspoint.htmltutorial.pages.DivTutorial
import com.tutorialspoint.htmltutorial.pages.FilePathsTutorial
import com.tutorialspoint.htmltutorial.pages.FormTutorial
import com.tutorialspoint.htmltutorial.pages.HTMLAttributes
import com.tutorialspoint.htmltutorial.pages.HTMLBlockIETutorial
import com.tutorialspoint.htmltutorial.pages.HTMLElements
import com.tutorialspoint.htmltutorial.pages.HeadElementTutorial
import com.tutorialspoint.htmltutorial.pages.HtmlHeadingsTutorial
import com.tutorialspoint.htmltutorial.pages.HtmlIntroductionDocument
import com.tutorialspoint.htmltutorial.pages.IdTutorial
import com.tutorialspoint.htmltutorial.pages.ClassTutorial
import com.tutorialspoint.htmltutorial.pages.LinkTutorial
import com.tutorialspoint.htmltutorial.pages.ListTutorial
import com.tutorialspoint.htmltutorial.pages.ParagraphsTutorial
import com.tutorialspoint.htmltutorial.pages.StyleHTMLTutorial
import com.tutorialspoint.htmltutorial.pages.TableTutorial

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DescriptionPage(sectionId: String, navController: NavHostController, viewModel: HomeTopicViewModel = viewModel()
){
   val _topic by viewModel.todos.collectAsState()
//   WebViewScreen();
   Column (
      modifier = Modifier.fillMaxSize(),
   ) {

      Scaffold(
         topBar = {
            TopAppBar(
               colors = TopAppBarDefaults.largeTopAppBarColors(containerColor = colorResource(id = R.color.theme_color), titleContentColor = Color.White),
               title = {

                     val textColor = Color.Unspecified.takeOrElse {
                         MaterialTheme.typography.headlineSmall
                            .color.takeOrElse {
                             LocalContentColor.current
                         }
                     }
                     val mergedStyle = MaterialTheme.typography.headlineSmall.merge(
                         TextStyle(
                             color = textColor
                         )
                     )
                  _topic.forEachIndexed { index, topic ->
                     if (sectionId == "$index") {
                        BasicText(
                           text = topic.topicName,
                           style = mergedStyle.merge(fontSize = 20.sp),
                           onTextLayout = {},
                        )
                     }
                  }
               },
               navigationIcon = {
                  TextButton(onClick = { navController.navigate("B") }) {
                     Image(painter = painterResource(id = R.drawable.baseline_arrow_back_ios_24), contentDescription = "Back Button")
                  }
               }
            )
         },
      ) { innerPadding ->
         TutorialContent(innerPadding, sectionId, navController)
      }
   }
}


@Composable
fun TutorialContent(innerPadding: PaddingValues, sectionId: String, navController: NavHostController) {
   Box(modifier = Modifier
      .fillMaxSize()
      .padding(innerPadding)
   ){
      if (sectionId == "0"){
         HtmlIntroductionDocument(navController);
      }
      if (sectionId == "1"){
         HTMLElements(navController);
      }
      if (sectionId == "2"){
         HTMLAttributes(navController);
      }
      if (sectionId == "3"){
         HtmlHeadingsTutorial(navController);
      }
      if (sectionId == "4"){
         ParagraphsTutorial(navController);
      }
      if (sectionId == "5"){
         StyleHTMLTutorial(navController);
      }

      if (sectionId == "6"){
         LinkTutorial(navController);
      }

      if (sectionId == "7"){
         TableTutorial(navController);
      }

      if (sectionId == "8"){
         ListTutorial(navController);
      }

      if (sectionId == "9"){
         HTMLBlockIETutorial(navController);
      }

      if (sectionId == "10"){
         DivTutorial(navController);
      }

      if (sectionId == "11"){
         ClassTutorial(navController);
      }

      if (sectionId == "12"){
         IdTutorial(navController);
      }

      if (sectionId == "13"){
         FilePathsTutorial(navController);
      }

      if (sectionId == "14"){
         HeadElementTutorial(navController);
      }

      if (sectionId == "15"){
         FormTutorial(navController);
      }

   }
}


