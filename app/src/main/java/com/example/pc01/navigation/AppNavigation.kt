package com.example.pc01.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pc01.screens.CurrencyConverterScreen
import com.example.pc01.screens.DogAgeCalculatorScreen // Esta importación faltaba
import com.example.pc01.screens.MenuScreen
import com.example.pc01.screens.TechProductsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "menu") {
        composable("menu") {
            MenuScreen(navController = navController)
        }
        composable("dog_age") {
            DogAgeCalculatorScreen(navController = navController)
        }
        composable("currency_converter") {
            CurrencyConverterScreen(navController = navController)
        }
        composable("tech_products") {
            TechProductsScreen(navController = navController)
        }
    }
}

