package com.example.shoppingusingkmp.functions

import android.util.Log
import androidx.compose.material3.Scaffold
import androidx.navigation.NavController
import com.example.shoppingusingkmp.data.model.BottomNavState
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel

fun BottomNavFunc(
    state: BottomNavState,
    navigationController: NavController
){
    when(state){
        is BottomNavState.toHome -> {
            navigationController.navigate(Screens.Home.screen){
                popUpTo(Screens.Home.screen){inclusive = true}
                launchSingleTop = true
            }
        }

        is BottomNavState.toCart -> {
            navigationController.navigate(Screens.Cart.screen){
                popUpTo(Screens.Home.screen)
                launchSingleTop = true
            }
        }

        is BottomNavState.toWishList -> {
            navigationController.navigate(Screens.WishList.screen){
                popUpTo(Screens.Home.screen)
                launchSingleTop = true
            }
        }

        is BottomNavState.toProfile -> {
            navigationController.navigate(Screens.Profile.screen){
                popUpTo(Screens.Home.screen)
                launchSingleTop = true
            }
        }

        else -> {}
    }
}

fun changeSelectedScreen(
    bottomNavViewModel: BottomNavViewModel,
    coroutine: String?
){

    when{
        coroutine == Screens.Home.screen->{
            bottomNavViewModel.selected = Screens.Home
        }
        coroutine == Screens.Cart.screen->{
            bottomNavViewModel.selected = Screens.Cart
        }
        coroutine == Screens.WishList.screen->{
            bottomNavViewModel.selected = Screens.WishList
        }
        coroutine == Screens.Orders.screen->{
            bottomNavViewModel.selected = Screens.Orders
        }
    }
}