package com.example.shoppingcart.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingcart.CartScreen
import com.example.shoppingcart.ShoppingCartScreen
import com.example.shoppingcart.ui.viewmodel.ShoppingCartViewModel
import com.example.shoppingcart.ui.screens.InfoScreen

@Composable
fun ShoppingCartApp(modifier: Modifier) {

    val cartViewModel: ShoppingCartViewModel = viewModel()

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            ShoppingCartScreen(
                navController = navController,
                modifier = modifier,
                cartViewModel = cartViewModel,
            )
        }

        composable(route="info"){
            InfoScreen(
                navController = navController,
                modifier = modifier
            )
        }

        composable(route = "cart") {

           // route = "cart/{coffeeCount}/{milkCount}/{totalPrice}",
           // arguments = listOf(
//
//               navArgument("coffeeCount") {
//                    type = NavType.IntType
//                },
//
            //          navArgument("milkCount") {
            //      type = NavType.IntType
            //  },
            //  navArgument("totalPrice") {
            //      type = NavType.IntType
            //    },


    // ))
            //{ backStackEntry: NavBackStackEntry ->
            //        val coffeeCount: Int =
            //backStackEntry.arguments?.getInt("coffeeCount") ?: 0

            //    val milkCount: Int =
            //  backStackEntry.arguments?.getInt("milkCount") ?: 0

            //val totalPrice: Float =
            //  backStackEntry.arguments?.geFloat("totalPrice") ?: 0f





            //val coffeeCount:String? =
            //  backStackEntry.arguments?.getString("coffeeCount")

            //val milkCount:String? =
            //backStackEntry.arguments?.getString("milkCount")

            //val totalPrice:String? =
            //  backStackEntry.arguments?.getString("totalPrice")

            CartScreen(
                navController = navController,
                modifier = modifier,
                cartViewModel = cartViewModel,
                //coffeeCount = coffeeCount,
                //milkCount = milkCount,
                // totalPrice = totalPrice
            )
        }
    }
}