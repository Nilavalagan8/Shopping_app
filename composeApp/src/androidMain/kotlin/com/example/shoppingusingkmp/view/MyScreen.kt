package com.example.shoppingusingkmp.view

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppingusingkmp.data.model.BottomNavState
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.AlertDialog
import com.example.shoppingusingkmp.functions.BottomNavFunc
import com.example.shoppingusingkmp.functions.changeSelectedScreen
import com.example.shoppingusingkmp.viewModel.AuthViewModel
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel
import java.net.URLDecoder

@SuppressLint("SuspiciousIndentation")
@Composable
fun MyScreen(
    viewModel: AuthViewModel,
    bottomNavViewModel: BottomNavViewModel,
    shopViewModel: ShopViewModel
){
    val navigationController = rememberNavController()
    LaunchedEffect(Unit) {
        bottomNavViewModel.navigationEvent.collect { state ->
            BottomNavFunc( state,navigationController)
        }
    }
    val navBackStackEntry = navigationController.currentBackStackEntryAsState()
    val currentRout = navBackStackEntry.value?.destination?.route
    val showBar = currentRout?.startsWith(Screens.Home.screen) == true ||
            currentRout?.startsWith(Screens.Cart.screen) == true ||
            currentRout?.startsWith(Screens.Profile.screen) == true ||
            currentRout?.startsWith(Screens.WishList.screen) == true

        Scaffold(

            topBar = {
                if (currentRout?.startsWith(Screens.Profile.screen) == true ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .statusBarsPadding(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                    }
                } else {
                    if(currentRout?.startsWith(Screens.ProuctDetail.screen) !=true && showBar) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .height(70.dp)
                                .background(Color(0xFF2563EB))
                                .statusBarsPadding(),
                        ) {
                        }
                    }
                }
            },

            bottomBar = {
                if (showBar) {
                    BottomAppBar() {
                        BottomBar(bottomNavViewModel,navigationController)
                    }
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues)
            ) {
                NavHost(
                    navigationController,
                    startDestination = Screens.Home.screen,
                ) {
                    composable(Screens.Home.screen) {
                        Home(shopViewModel,bottomNavViewModel,navigationController)
                    }
                    composable(Screens.Cart.screen) {
                        Cart(shopViewModel,bottomNavViewModel,navigationController)
                    }
                    composable(Screens.Orders.screen) {
                        Orders(shopViewModel,bottomNavViewModel,navigationController)
                    }
                    composable(Screens.Profile.screen) {
                        Profile(shopViewModel,viewModel,bottomNavViewModel,navigationController)
                    }
                    composable(Screens.WishList.screen) {
                        WishList(shopViewModel,bottomNavViewModel,navigationController)
                    }
                    composable(Screens.ProuctDetail.screen+"/{id}"){backStackEntry->
                        val Id = backStackEntry.arguments?.getString("id")
                        ProductDetailScreen(Id,shopViewModel,navigationController,bottomNavViewModel)
                    }

                    composable(Screens.OrderDetail.screen+"/{id}"){backStackEntry->
                        val Id = backStackEntry.arguments?.getString("id")
                        OrderDetails(shopViewModel,bottomNavViewModel,navigationController,Id.toString())
                    }

                    composable(Screens.Payments.screen){
                        PaymentPage(shopViewModel,bottomNavViewModel,navigationController)
                    }

                    composable(
                        route = "webview/{url}",
                        arguments = listOf(
                            navArgument("url") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->

                        val encodedUrl = backStackEntry.arguments?.getString("url") ?: ""
                        val url = URLDecoder.decode(encodedUrl, "UTF-8")

                        ProductWebPage(url = url)
                    }

                }

            }

        }
}

