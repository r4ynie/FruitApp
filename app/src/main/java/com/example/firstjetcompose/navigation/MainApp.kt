package com.example.firstjetcompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.firstjetcompose.ui.screens.login.LoginScreen
import com.example.firstjetcompose.ui.fruitListScreen.FruitListScreen
import com.example.firstjetcompose.ui.fruitDetail.FruitDetailScreen

@Composable
fun MainApp(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {

        composable(route = "login") {

            LoginScreen(navController)
        }

        composable(route = "fruitList") {

            FruitListScreen(
                onFruitClick = { fruitName ->

                    navController.navigate("fruitDetail/$fruitName")
                }
            )
        }

        composable(route = "fruitDetail/{fruitName}") { backStackEntry ->

            val fruitName =
                backStackEntry.arguments?.getString("fruitName") ?: ""

            FruitDetailScreen(
                fruitName = fruitName
            )
        }
    }
}