package com.example.a32_rpmy

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier
){
    val sharedViewModel: SharedViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = SealedScreens.Main.route,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ){
        composable(SealedScreens.Main.route){
            MainScreen(navController,sharedViewModel)
        }

        composable(SealedScreens.DrinksMenu.route){
            DrinksScreen(navController,sharedViewModel)
        }
        composable(SealedScreens.DishMenu.route){
            DishScreen(navController,sharedViewModel)
        }
        composable(SealedScreens.EstablishmentMenu.route){
            EstablishmentScreen(navController,sharedViewModel)
        }

        composable(SealedScreens.DrinsDescription.route){
            DrinkDetails(navController, sharedViewModel)
        }
        composable(SealedScreens.DishDescription.route){
            DishDetails(navController,sharedViewModel)
        }
        composable(SealedScreens.EstablishmentDetails.route){
            EstablishmentDetailsScreen(navController,sharedViewModel)
        }
    }
}