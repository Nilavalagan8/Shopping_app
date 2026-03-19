package com.example.shoppingusingkmp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel

@Composable
fun BottomBar(bottomNavViewModel: BottomNavViewModel,
              navController: NavController
){
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Row(
        modifier = Modifier.fillMaxWidth(),
//            .background(MaterialTheme.colorScheme.),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        IconButton(
            onClick = {
                bottomNavViewModel.toHome()
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = null,
                tint = if(currentRoute== Screens.Home.screen) Color.Blue else Color.LightGray
            )
        }
        IconButton(
            onClick = {
                bottomNavViewModel.toCart()
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.ShoppingCart,
                contentDescription = null,
                tint = if(currentRoute== Screens.Cart.screen) Color.Blue else Color.LightGray
            )
        }
        IconButton(
            onClick = {
                bottomNavViewModel.toWishList()
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
//                modifier = Modifier.size(12.dp),
                tint = if(currentRoute== Screens.WishList.screen) Color.Blue else Color.LightGray
            )
        }
        IconButton(
            onClick = {
                bottomNavViewModel.toProfile()
            },
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
//                modifier = Modifier.size(12.dp),
                tint = if(currentRoute== Screens.Profile.screen) Color.Blue else Color.LightGray
            )
        }
    }
}