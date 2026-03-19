package com.example.shoppingusingkmp.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingusingkmp.data.model.AuthNavState
import com.example.shoppingusingkmp.data.model.Product
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.QuantityControl
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Home(shopViewModel: ShopViewModel,bottomNavViewModel: BottomNavViewModel,navController: NavController) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(175.dp),
        modifier = Modifier.padding(5.dp)
    ) {
        items(shopViewModel.product){product->
            if(product == shopViewModel.product.last()){
                shopViewModel.loadData()
            }
            Card(
                modifier = Modifier.padding(8.dp)
                    .fillMaxWidth()
                    .clickable(
                        onClick = {
                            navController.navigate("${Screens.ProuctDetail.screen}/${product.id}")
                        }
                    ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                    AsyncImage(
                        model = product.imageUrl?:"https://images.unsplash.com/photo-1495707902641-75cac588d2e9",
                        contentDescription = null,
                        modifier = Modifier.height(140.dp),
                        contentScale = ContentScale.FillBounds
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                Column(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Column(
                    ) {
                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = product.description.toString(),
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$ "+product.price.toString(),
                            style = MaterialTheme.typography.titleSmallEmphasized
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        if (shopViewModel.cart.containsKey(product.id)) {
                            QuantityControl(shopViewModel, product.id)
                        } else {
                            IconButton(
                                onClick = {
                                    shopViewModel.addToCart(product.id)
                                },
                                modifier = Modifier.size(20.dp),
                                enabled = (shopViewModel.product.find { it.id == product.id }?.stock
                                    ?: 0) > 0
                            ) {
                                Icon(Icons.Default.ShoppingCart, null)
                            }
                        }
                        IconButton(
                            onClick = {
                                if (!shopViewModel.wishList.containsKey(product.id)) {
                                    shopViewModel.addToWishList(product.id)
                                } else {
                                    shopViewModel.removeTOWishList(product.id)
                                }
                            }
                        ) {
                            Icon(
                                imageVector =
                                    if (shopViewModel.wishList.containsKey(product.id))
                                        Icons.Default.Favorite
                                    else
                                        Icons.Default.FavoriteBorder,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                                tint = if (shopViewModel.wishList.containsKey(product.id)) Color.Red
                                else Color.Gray

                            )
                        }
                    }
                }
            }
        }
    }
}