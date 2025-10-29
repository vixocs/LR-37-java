package com.example.a32_rpmy

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel(){

    var selectedDrink by mutableStateOf<Drink?>(null)
    fun setDrink(drink: Drink){
        selectedDrink = drink
    }
    fun clearDrink(){
        selectedDrink = null
    }

    var selectedDish by mutableStateOf<Dish?>(null)
    fun setDish(dish: Dish){
        selectedDish = dish
    }
    fun clearDish(){
        selectedDish = null
    }

    var selectedEstablishment by mutableStateOf<Establishment?>(null)
    fun setEstablishment(establishment: Establishment){
        selectedEstablishment = establishment
    }
    fun clearEstablishment(){
        selectedEstablishment = null
    }
}