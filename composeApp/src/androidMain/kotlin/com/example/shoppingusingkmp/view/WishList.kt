package com.example.shoppingusingkmp.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.QuantityControl
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@Composable
fun WishList(shopViewModel: ShopViewModel,bottomNavViewModel: BottomNavViewModel,navController: NavController){
    if(shopViewModel.wishList.entries.size>0) {
        LazyColumn {

            items(shopViewModel.wishList.entries.toList()) { entry ->

                val product = entry.value
                val id = entry.key

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable(
                            onClick = {
//                                bottomNavViewModel.toProductPage(id)
                                navController.navigate("${Screens.ProuctDetail.screen}/${product?.id}")

                            }
                        ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = product?.name.toString(),
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = product?.description.toString(),
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            IconButton(
                                onClick = {
                                    if(!shopViewModel.wishList.containsKey(id))
                                        shopViewModel.addToWishList(id)
                                    else
                                        shopViewModel.removeTOWishList(id)
                                }
                            ) {
                                Icon(
                                    imageVector =
                                        if (shopViewModel.wishList.containsKey(id))
                                            Icons.Default.Favorite
                                        else
                                            Icons.Default.FavoriteBorder
                                    ,
                                    contentDescription = null,
                                    tint = if(shopViewModel.wishList.containsKey(id)) Color.Red
                                    else Color.Gray
                                )
                            }
                                if(!shopViewModel.cart.containsKey(id)) {
                                    Button(
                                        onClick = {
                                            shopViewModel.addToCart(id)
                                        },
                                        enabled = product?.stock?.toInt()!! > 0
                                    ) {
                                        Text(
                                            if (product.stock.toInt() == 0) "Out of Stock"
                                            else "Cart"
                                        )
                                    }
                                }
                                else{

                                    QuantityControl(shopViewModel,id)
                                }
                        }
                    }
                }
            }
        }
    }
    else{
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null
            )
            Text(
                text = "No Items ",
                fontSize = 30.sp
            )
        }
    }
}