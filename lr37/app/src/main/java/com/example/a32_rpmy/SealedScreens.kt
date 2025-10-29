package com.example.a32_rpmy

sealed class SealedScreens(val route: String){
    object Main: SealedScreens(route = "main")
    object DrinksMenu: SealedScreens(route = "drinks-menu")
    object DrinsDescription: SealedScreens(route = "drinks-description")
    object DishMenu: SealedScreens(route = "dish-menu")
    object DishDescription: SealedScreens(route = "dish-description")
    object EstablishmentMenu: SealedScreens(route = "establishment-menu")
    object EstablishmentDetails: SealedScreens(route = "establishment-details")
}