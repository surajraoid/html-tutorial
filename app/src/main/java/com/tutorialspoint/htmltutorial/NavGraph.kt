package com.tutorialspoint.htmltutorial

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Nav(){

    val navController = rememberNavController();
    NavHost(navController = navController, startDestination = "A"){

        composable(route = "A"){
            HomePage(navController)
        }

        composable(route = "B"){
            IndexPage(navController)
        }

        composable(route = "C/{codeSnnipet}"){backStackEntry ->
            val sectionId = backStackEntry.arguments?.getString("codeSnnipet")
            sectionId?.let { WebViewScreen(it, navController) }

        }

        composable("section/{sectionId}") { backStackEntry ->
            val sectionId = backStackEntry.arguments?.getString("sectionId")
            sectionId?.let { DescriptionPage(it, navController) }
        }
    }

}

